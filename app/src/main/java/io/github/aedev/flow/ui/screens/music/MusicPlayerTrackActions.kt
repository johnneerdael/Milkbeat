package io.github.aedev.flow.ui.screens.music

import android.content.Context
import android.widget.Toast
import io.github.aedev.flow.R
import io.github.aedev.flow.data.local.LikedVideoInfo
import io.github.aedev.flow.data.local.LikedVideosRepository
import io.github.aedev.flow.data.localmedia.LocalMediaIds
import io.github.aedev.flow.data.music.DownloadManager
import io.github.aedev.flow.data.music.PlaylistRepository
import io.github.aedev.flow.data.music.model.MusicTrack
import io.github.aedev.flow.data.recommendation.music.MusicBrainEngine
import io.github.aedev.flow.player.EnhancedMusicPlayerManager
import io.github.aedev.flow.utils.PerformanceDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/** What the player can do to a track besides playing it: like, hide its artist, queue and download. */
internal class MusicPlayerTrackActions(
    private val context: Context,
    private val scope: CoroutineScope,
    private val uiState: MutableStateFlow<MusicPlayerUiState>,
    private val playlistRepository: PlaylistRepository,
    private val likedVideosRepository: LikedVideosRepository,
    private val downloadManager: DownloadManager,
    private val musicBrain: MusicBrainEngine,
) {
    fun toggleLike() {
        val currentTrack = uiState.value.currentTrack ?: return
        if (LocalMediaIds.isLocal(currentTrack.videoId)) return

        // The like state decides, not the favorites list: a song liked on another device or from
        // the video player is liked without being a favorite, and flipping the list missed it.
        val like = !uiState.value.isLiked
        uiState.update { it.copy(isLiked = like) }
        scope.launch(PerformanceDispatcher.diskIO) {
            val likeId = currentTrack.likeIds(playlistRepository).first()
            if (like) {
                playlistRepository.addToFavorites(currentTrack.copy(videoId = likeId))
                likedVideosRepository.likeVideo(
                    LikedVideoInfo(
                        videoId = likeId,
                        title = currentTrack.title,
                        thumbnail = currentTrack.thumbnailUrl,
                        channelName = currentTrack.artist,
                        isMusic = true,
                        channelId = currentTrack.channelId.takeIf(String::isNotBlank),
                        durationSeconds = currentTrack.duration,
                    ),
                )
                musicBrain.onExplicitLike(currentTrack)
            } else {
                playlistRepository.removeFromFavorites(likeId)
                likedVideosRepository.removeLikeState(likeId)
            }
        }
    }

    /**
     * "Not interested": soft-suppresses the track's artist for two weeks. A
     * second one while still suppressed escalates to a permanent block —
     * mirrored from the desktop two-layer feedback system.
     */
    fun notInterested(track: MusicTrack) {
        val primary = track.artists.firstOrNull()
        scope.launch(PerformanceDispatcher.diskIO) {
            musicBrain.dislikeArtist(
                primary?.id ?: track.channelId.takeIf { it.isNotBlank() },
                primary?.name ?: track.artist,
            )
        }
    }

    /** "Don't recommend {artist}": an immediate permanent hard block, reversible in settings. */
    fun dontRecommendArtist(track: MusicTrack) {
        val primary = track.artists.firstOrNull()
        scope.launch(PerformanceDispatcher.diskIO) {
            musicBrain.blockArtist(
                primary?.id ?: track.channelId.takeIf { it.isNotBlank() },
                primary?.name ?: track.artist,
            )
        }
    }

    fun playNext(track: MusicTrack) {
        EnhancedMusicPlayerManager.playNext(track)
        EnhancedMusicPlayerManager.removeAutomixItem(track.videoId)
        Toast.makeText(context, context.getString(R.string.play_next_toast), Toast.LENGTH_SHORT).show()
    }

    fun addToQueue(track: MusicTrack) {
        EnhancedMusicPlayerManager.addToQueue(track)
        EnhancedMusicPlayerManager.removeAutomixItem(track.videoId)
        Toast.makeText(context, context.getString(R.string.added_to_queue_toast), Toast.LENGTH_SHORT).show()
    }

    /** Queues [tracks] right after the current song, in the order given, with one confirmation. */
    fun playNext(tracks: List<MusicTrack>) {
        if (tracks.isEmpty()) return
        tracks.asReversed().forEach { track ->
            EnhancedMusicPlayerManager.playNext(track)
            EnhancedMusicPlayerManager.removeAutomixItem(track.videoId)
        }
        Toast.makeText(context, context.getString(R.string.play_next_toast), Toast.LENGTH_SHORT).show()
    }

    fun addToQueue(tracks: List<MusicTrack>) {
        if (tracks.isEmpty()) return
        tracks.forEach { track ->
            EnhancedMusicPlayerManager.addToQueue(track)
            EnhancedMusicPlayerManager.removeAutomixItem(track.videoId)
        }
        Toast.makeText(context, context.getString(R.string.added_to_queue_toast), Toast.LENGTH_SHORT).show()
    }
}
