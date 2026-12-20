package io.github.aedev.flow.ui.tv.screens.library

import io.github.aedev.flow.data.folders.MusicFolder
import io.github.aedev.flow.data.folders.MusicFolderKind
import io.github.aedev.flow.data.localmedia.LocalMediaIds
import io.github.aedev.flow.data.music.model.MusicTrack

/** Watch history owns ordering and deletions. Music history retains the playback descriptor. */
internal fun recentSongs(
    recent: List<MusicTrack>,
    playback: List<MusicTrack>,
    folders: List<MusicFolder>,
    filter: String?,
): List<MusicTrack> {
    val byId = playback.associateBy { it.videoId }
    val folder = folders.firstOrNull { it.id == filter }
    return recent
        .map { track ->
            val saved = byId[track.videoId]
            if (track.provider == null && saved != null && saved.title == track.title && saved.artist == track.artist) saved else track
        }.filter { song ->
            when {
                filter == null -> {
                    true
                }

                folder == null -> {
                    song.provider == filter
                }

                !LocalMediaIds.isLocal(song.videoId) -> {
                    false
                }

                else -> {
                    val uri = LocalMediaIds.audioUri(song.videoId)
                    if (folder.kind == MusicFolderKind.LOCAL) {
                        folder.treeUri.isNotBlank() && uri.toString().startsWith(folder.treeUri.trimEnd('/') + "/")
                    } else {
                        uri?.scheme == folder.kind.scheme && uri?.authority == folder.id
                    }
                }
            }
        }.distinctBy { it.provider to it.videoId }
}
