package io.github.aedev.flow.ui.tv.screens.library

import androidx.paging.PagingSource
import com.google.common.truth.Truth.assertThat
import io.github.aedev.flow.data.music.model.MusicTrack
import kotlinx.coroutines.test.runTest
import org.junit.Test

class FolderSongsPagingSourceTest {
    @Test fun appendReadsOnlyTheNextWindow() =
        runTest {
            val requests = mutableListOf<Pair<Int, Int>>()
            val paging =
                FolderSongsPagingSource { offset, limit ->
                    requests += offset to limit
                    List(minOf(limit, 167 - offset)) {
                        MusicTrack(videoId = (offset + it).toString(), title = "Test", artist = "Artist", thumbnailUrl = "", duration = 10)
                    }
                }
            val first = paging.load(PagingSource.LoadParams.Refresh(null, 150, false)) as PagingSource.LoadResult.Page
            val last = paging.load(PagingSource.LoadParams.Append(requireNotNull(first.nextKey), 50, false)) as PagingSource.LoadResult.Page
            assertThat(requests).containsExactly(0 to 150, 150 to 50).inOrder()
            assertThat(last.data).hasSize(17)
            assertThat(last.nextKey).isNull()
        }
}
