package io.github.aedev.flow.data.backup

import com.google.common.truth.Truth.assertThat
import io.github.aedev.flow.plugin.catalog.toMusicTrack
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonArray
import nl.neerdael.milkbeat.catalog.EntityKind
import nl.neerdael.milkbeat.catalog.EntityRef
import nl.neerdael.milkbeat.catalog.TrackDescriptor
import org.junit.Test

class PortableSongTest {
    @Test fun onlyRetainedSongsRoundTripWithTheirPlaybackSource() {
        val descriptor = TrackDescriptor(EntityRef(EntityKind.TRACK, "id"), "song", ids = mapOf("service" to "id"))
        val song = descriptor.toMusicTrack("service")
        val entries = Json.parseToJsonElement("""[{"videoId":"id"}]""").jsonArray
        val metadata = entries.sourcesFor(listOf(song, song.copy(videoId = "deleted")))
        val decoded = Json.decodeFromString<List<PortableSong>>(Json.encodeToString(metadata))
        assertThat(decoded.map(PortableSong::track)).containsExactly(song)
    }
}
