package io.github.aedev.flow.ui.tv.screens.library

import androidx.paging.PagingSource
import androidx.paging.PagingState
import io.github.aedev.flow.data.music.model.MusicTrack
import kotlinx.coroutines.CancellationException

internal class FolderSongsPagingSource(
    private val loadTracks: suspend (Int, Int) -> List<MusicTrack>,
) : PagingSource<Int, MusicTrack>() {
    override fun getRefreshKey(state: PagingState<Int, MusicTrack>): Int? = null

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, MusicTrack> {
        val offset = params.key ?: 0
        return try {
            val tracks = loadTracks(offset, params.loadSize)
            val next = if (tracks.size == params.loadSize) offset + tracks.size else null
            LoadResult.Page(tracks, null, next)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }
}
