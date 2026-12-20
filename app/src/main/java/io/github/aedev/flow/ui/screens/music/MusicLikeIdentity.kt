package io.github.aedev.flow.ui.screens.music

import io.github.aedev.flow.data.music.PlaylistRepository
import io.github.aedev.flow.data.music.model.MusicTrack
import io.github.aedev.flow.plugin.catalog.ProviderEntityReference
import io.github.aedev.flow.plugin.catalog.trackDescriptor
import io.github.aedev.flow.utils.PerformanceDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map

/** Playback may scope a provider ID even though the original like used the raw catalog ID. */
internal fun MusicTrack.likeId(favorites: List<MusicTrack>): String {
    val owner = provider ?: return videoId
    val ref = trackDescriptor()?.ref ?: return videoId
    val scoped = ProviderEntityReference.encode(owner, ref)
    if (favorites.any { it.videoId == scoped }) return scoped
    val raw = favorites.firstOrNull { it.videoId == ref.providerId } ?: return videoId
    if (raw.provider != null && raw.provider != owner) return scoped
    if (raw.trackDescriptor()?.ref?.let { it != ref } == true) return scoped
    return raw.videoId
}

internal fun MusicTrack.likeIds(repository: PlaylistRepository): Flow<String> =
    if (provider == null || descriptor == null) {
        flowOf(videoId)
    } else {
        repository.favorites
            .map { likeId(it) }
            .distinctUntilChanged()
            .flowOn(PerformanceDispatcher.diskIO)
    }
