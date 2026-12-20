package io.github.aedev.flow.ui.components.music

import androidx.activity.ComponentActivity
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
import io.github.aedev.flow.data.catalog.MusicSource

/** Keep the Music tab's selected filter separate from Library's unfiltered suggestions. */
@Composable
internal fun sharedHomeFeed(
    source: MusicSource?,
    key: String,
): MusicHomeFeedViewModel {
    val owner = LocalContext.current as? ComponentActivity ?: checkNotNull(LocalViewModelStoreOwner.current)
    return hiltViewModel<MusicHomeFeedViewModel, MusicHomeFeedViewModel.Factory>(
        viewModelStoreOwner = owner,
        key = key,
        creationCallback = { it.create(source) },
    )
}
