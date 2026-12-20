package io.github.aedev.flow.data.backup

import io.github.aedev.flow.data.music.model.MusicTrack
import io.github.aedev.flow.plugin.catalog.ProviderEntityReference
import io.github.aedev.flow.plugin.catalog.toMusicTrack
import io.github.aedev.flow.plugin.catalog.trackDescriptor
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import nl.neerdael.milkbeat.catalog.TrackDescriptor

@Serializable
internal data class PortableSong(
    val provider: String,
    val descriptor: TrackDescriptor,
    val playbackId: String = descriptor.ref.providerId,
) {
    fun track(): MusicTrack = descriptor.toMusicTrack(provider).copy(videoId = playbackId)
}

/** Only retain provider metadata for songs actually present in the corresponding backup section. */
internal fun JsonArray?.sourcesFor(tracks: List<MusicTrack>): List<PortableSong> {
    val ids = orEmpty().mapNotNull { it.jsonObject["videoId"]?.jsonPrimitive?.content }.toSet()
    return tracks.mapNotNull { track ->
        val provider = track.provider?.takeIf { it.isNotBlank() } ?: return@mapNotNull null
        if (track.videoId !in ids) return@mapNotNull null
        val descriptor = track.trackDescriptor() ?: return@mapNotNull null
        if (descriptor.ref.providerId != track.videoId &&
            ProviderEntityReference.encode(provider, descriptor.ref) != track.videoId
        ) {
            return@mapNotNull null
        }
        PortableSong(provider, descriptor, track.videoId)
    }
}
