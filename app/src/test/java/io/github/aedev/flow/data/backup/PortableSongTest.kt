package io.github.aedev.flow.data.backup

import com.google.common.truth.Truth.assertThat
import io.github.aedev.flow.data.music.retainedHistory
import io.github.aedev.flow.plugin.catalog.ProviderEntityReference
import io.github.aedev.flow.plugin.catalog.toMusicTrack
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonArray
import nl.neerdael.milkbeat.catalog.EntityKind
import nl.neerdael.milkbeat.catalog.EntityRef
import nl.neerdael.milkbeat.catalog.TrackDescriptor
import org.junit.Test

class PortableSongTest {
    @Test fun newerDestinationHistorySurvivesAFullOlderImport() {
        val descriptor = TrackDescriptor(EntityRef(EntityKind.TRACK, "id"), "song")
        val newer = descriptor.toMusicTrack("new")
        val older = List(100) { newer.copy(videoId = "old$it") }
        val ordered = listOf(newer.videoId) + older.map { it.videoId }
        val result = retainedHistory(listOf(newer), older, ordered)
        assertThat(result).containsExactlyElementsIn(listOf(newer) + older.take(99)).inOrder()
    }

    @Test fun scopedPlaybackIdSurvivesAlongsideRawProviderReference() {
        val descriptor = TrackDescriptor(EntityRef(EntityKind.TRACK, "same"), "song")
        val id = ProviderEntityReference.encode("service", descriptor.ref)
        val song = descriptor.toMusicTrack("service").copy(videoId = id)
        val entries = Json.parseToJsonElement("""[{"videoId":"$id"}]""").jsonArray
        val encoded = Json.encodeToString(entries.sourcesFor(listOf(song)))
        assertThat(Json.decodeFromString<List<PortableSong>>(encoded).single().track()).isEqualTo(song)
    }

    @Test fun onlyRetainedSongsRoundTripWithTheirPlaybackSource() {
        val descriptor = TrackDescriptor(EntityRef(EntityKind.TRACK, "id"), "song", ids = mapOf("service" to "id"))
        val song = descriptor.toMusicTrack("service")
        val entries = Json.parseToJsonElement("""[{"videoId":"id"}]""").jsonArray
        val metadata = entries.sourcesFor(listOf(song, song.copy(videoId = "deleted")))
        val decoded = Json.decodeFromString<List<PortableSong>>(Json.encodeToString(metadata))
        assertThat(decoded.map(PortableSong::track)).containsExactly(song)
    }
}
