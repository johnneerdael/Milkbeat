package io.github.aedev.flow.ui.tv.screens.library

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey
import io.github.aedev.flow.R
import io.github.aedev.flow.data.catalog.MusicSource
import io.github.aedev.flow.data.library.catalog.LocalRef
import io.github.aedev.flow.data.library.catalog.LocalSection
import io.github.aedev.flow.data.music.model.MusicTrack
import io.github.aedev.flow.data.paging.pagedItems
import io.github.aedev.flow.plugin.catalog.toMusicTrack
import io.github.aedev.flow.plugin.catalog.trackDescriptor
import io.github.aedev.flow.ui.screens.music.MusicHomeFeedState
import io.github.aedev.flow.ui.screens.music.MusicHomeFeedViewModel
import io.github.aedev.flow.ui.tv.components.*
import io.github.aedev.flow.ui.tv.focus.ProvideTvColumnPivot
import io.github.aedev.flow.ui.tv.focus.tvInitialFocus
import io.github.aedev.flow.ui.tv.focus.tvRowFocus
import io.github.aedev.flow.ui.tv.theme.LocalTvDimens
import nl.neerdael.milkbeat.catalog.EntityKind
import nl.neerdael.milkbeat.catalog.EntityRef
import nl.neerdael.milkbeat.catalog.MetadataPage
import nl.neerdael.milkbeat.catalog.TrackDescriptor
import nl.neerdael.milkbeat.plugin.PluginJson

internal fun combineRecordings(tracks: List<MusicTrack>): List<MusicTrack> {
    val seen = mutableMapOf<List<Any>, Int>()
    val result = mutableListOf<MusicTrack>()
    for (track in tracks) {
        val descriptor = track.trackDescriptor()
        val isrc = descriptor?.ids?.get("isrc")?.uppercase()
        if (descriptor == null || isrc.isNullOrBlank() || descriptor.durationMs == null || track.artist.isBlank()) {
            result += track
            continue
        }
        val key = listOf(isrc, track.title.lowercase(), track.artist.lowercase(), track.duration, descriptor.explicit, descriptor.hasVideo)
        val index = seen.getOrPut(key) { result.size }
        if (index == result.size) {
            result += track
        } else {
            val prior = result[index]
            val first = requireNotNull(prior.trackDescriptor())
            if (descriptor.ids.any { (id, value) -> id in first.ids && first.ids[id] != value }) {
                result += track
            } else {
                val merged = first.copy(ids = first.ids + descriptor.ids)
                result[index] = prior.copy(descriptor = PluginJson.encodeToString(TrackDescriptor.serializer(), merged))
            }
        }
    }
    return result
}

private fun <T> alternate(groups: List<List<T>>): List<T> =
    buildList {
        repeat(groups.maxOfOrNull { it.size } ?: 0) { index ->
            groups.forEach { group -> group.getOrNull(index)?.let { add(it) } }
        }
    }

private data class HomeShelf(
    val id: String,
    val label: String?,
    val page: MusicHomeFeedState,
)

private fun MusicHomeFeedState.items() = MetadataPage("home", blocks).pagedItems()

@Composable
private fun homeShelf(shelf: TvMergedLibraryViewModel.Shelf): HomeShelf {
    val source = if (shelf.id == MusicSource.Local.providerId) MusicSource.Local else MusicSource.Plugin(shelf.id)
    val owner =
        hiltViewModel<MusicHomeFeedViewModel, MusicHomeFeedViewModel.Factory>(
            key = "library-home:${source.key}",
            creationCallback = { it.create(source) },
        )
    val state by owner.state.collectAsStateWithLifecycle()
    LaunchedEffect(owner) { owner.load() }
    return HomeShelf(shelf.id, shelf.label, state)
}

@Composable
internal fun AllSources(
    recent: List<MusicTrack>,
    play: (MusicTrack, List<MusicTrack>, String) -> Unit,
    openLocal: (String) -> Unit,
    openRemote: (String, EntityRef) -> Unit,
    browse: () -> Unit,
    vm: TvMergedLibraryViewModel = hiltViewModel(),
) {
    var opened by rememberSaveable { mutableStateOf<String?>(null) }
    val returning = remember { opened }
    LaunchedEffect(Unit) { opened = null }
    val allFilter = stringResource(R.string.library_filter_all)
    val installed by vm.installedIdentity.collectAsStateWithLifecycle()
    LaunchedEffect(installed) { vm.open() }
    val shelves by vm.homes.collectAsStateWithLifecycle()
    val homes = shelves.map { shelf -> key(shelf.id) { homeShelf(shelf) } }
    val folders by vm.folders.folders.collectAsStateWithLifecycle(emptyList())
    val local by vm.localLikedSongs.collectAsStateWithLifecycle(emptyList())
    val lists by vm.localMusicPlaylists.collectAsStateWithLifecycle(emptyList())
    val liked = vm.providerLikedSongs.collectAsLazyPagingItems()
    val playlists = vm.providerPlaylists.collectAsLazyPagingItems()
    val albums = vm.albums.collectAsLazyPagingItems()
    val artists = vm.artists.collectAsLazyPagingItems()
    val errors by vm.errors.collectAsStateWithLifecycle()
    val padding = PaddingValues(horizontal = LocalTvDimens.current.overscanHorizontal)
    val title = stringResource(R.string.library_all_sources)
    val history = stringResource(R.string.tv_library_history)
    val pages = listOf(liked, playlists, albums, artists)
    val providers = pages.flatMap { it.itemSnapshotList.items }.map { it.provider }.distinctBy { it.id }
    var filter by rememberSaveable { mutableStateOf<String?>(null) }
    val sources = homes.filter { filter == null || it.id == filter }
    val genres =
        sources
            .firstOrNull { it.id == vm.indexed.id }
            ?.page
            ?.filters
            .orEmpty()
    val discovery =
        alternate(
            sources
                .filter { it.id != vm.indexed.id }
                .map { source ->
                    source.page
                        .items()
                        .take(24)
                        .map { source to it }
                },
        ).distinctBy { it.first.id to it.second.entity }
    val suggested = mergedLikedQueue(discovery.mapNotNull { (source, item) -> item.track?.toMusicTrack(source.id) }, emptyList())
    val suggestions = stringResource(R.string.library_discovery)
    val indexedItems =
        sources
            .firstOrNull { it.id == vm.indexed.id }
            ?.page
            ?.items()
            .orEmpty()
            .distinctBy { it.entity }
    val saved =
        alternate(
            liked.itemSnapshotList.items
                .filter { filter == null || it.provider.id == filter }
                .groupBy { it.provider.id }
                .values
                .toList(),
        )
    val tracks =
        remember(local, saved, filter) {
            combineRecordings(mergedLikedQueue(local.filter { filter == null || it.provider == filter }, saved))
        }
    val played = recent.filter { filter == null || it.provider == filter }.distinctBy { it.provider to it.videoId }
    ProvideTvColumnPivot {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item("filters") {
                LazyRow(Modifier.tvRowFocus(), contentPadding = padding, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    item { TvFilterChip(allFilter, filter == null, { filter = null }) }
                    items(providers, key = { it.id }) { p -> TvFilterChip(p.name, filter == p.id, { filter = p.id }) }
                    items(
                        homes.filter { home -> home.label != null && providers.none { it.id == home.id } },
                        key = { it.id },
                    ) { home ->
                        TvFilterChip(home.label.orEmpty(), filter == home.id, { filter = home.id })
                    }
                    items(folders, key = { "folder:" + it.id }) { folder ->
                        TvFilterChip(folder.name, filter == folder.id, { filter = folder.id })
                    }
                }
            }
            if (played.isNotEmpty()) {
                item("recent") {
                    TvMediaRow(played, { "${it.provider}:${it.videoId}" }, title = history) { song ->
                        TvMusicCard(song, { play(song, played, history) })
                    }
                }
            }
            if (tracks.isNotEmpty()) {
                item("songs") {
                    TvSectionHeader(stringResource(R.string.library_liked_songs), Modifier.padding(padding))
                    LazyRow(Modifier.tvRowFocus(), contentPadding = padding, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        itemsIndexed(tracks, key = { _, song -> "${song.provider}:${song.videoId}" }) { index, song ->
                            if (index >= tracks.size - 3 && liked.itemCount > 0) liked[liked.itemCount - 1]
                            val subtitle = listOfNotNull(song.artist, song.provider).joinToString(" · ")
                            TvMusicCollectionCard(song.title, subtitle, song.thumbnailUrl, {
                                play(song, tracks, title)
                            })
                        }
                    }
                }
            }
            items(folders.filter { filter == null || it.id == filter }, key = { "root:" + it.id }) { folder ->
                val revision = homes.firstOrNull { it.id == vm.indexed.id }?.page
                val songs =
                    remember(folder, revision) {
                        Pager(PagingConfig(pageSize = 50, enablePlaceholders = false)) {
                            FolderSongsPagingSource { start, count -> vm.indexed.folderSongs(folder, start, count) }
                        }.flow
                    }.collectAsLazyPagingItems()
                if (songs.itemCount == 0) {
                    if (filter == folder.id) {
                        TvButton(stringResource(R.string.library_browse_folder, folder.name), browse, Modifier.padding(padding))
                    }
                } else {
                    TvSectionHeader(folder.name, Modifier.padding(padding))
                    LazyRow(Modifier.tvRowFocus(), contentPadding = padding, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        items(songs.itemCount, key = songs.itemKey { it.videoId }) { index ->
                            songs[index]?.let { song ->
                                TvMusicCard(song, { play(song, songs.itemSnapshotList.items, folder.name) })
                            }
                        }
                    }
                }
            }
            listOf(
                R.string.tv_library_playlists to playlists,
                R.string.library_saved_albums to albums,
                R.string.library_saved_artists to artists,
            ).forEach { (label, page) ->
                val localLists = lists.filter { filter == null && page === playlists }
                val visible =
                    alternate(
                        page.itemSnapshotList.items
                            .withIndex()
                            .filter { filter == null || it.value.provider.id == filter }
                            .groupBy { it.value.provider.id }
                            .values
                            .toList(),
                    )
                val kind =
                    when (page) {
                        playlists -> EntityKind.PLAYLIST
                        albums -> EntityKind.ALBUM
                        else -> EntityKind.ARTIST
                    }
                val files = indexedItems.filter { it.entity.kind == kind }
                if (visible.isNotEmpty() || localLists.isNotEmpty() || files.isNotEmpty()) {
                    item(label) {
                        TvSectionHeader(stringResource(label), Modifier.padding(padding))
                        LazyRow(Modifier.tvRowFocus(), contentPadding = padding, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            items(localLists, key = { "local:" + it.id }) { info ->
                                val target = "playlist:" + info.id
                                TvMusicCollectionCard(info.name, null, info.thumbnailUrl.orEmpty(), {
                                    opened = target
                                    openLocal(info.id)
                                }, if (target == returning) Modifier.tvInitialFocus(target) else Modifier)
                            }
                            items(files, key = { "file:" + it.entity.providerId }) { entry ->
                                val target = "file:" + entry.entity
                                TvMusicCollectionCard(
                                    entry.title,
                                    stringResource(R.string.music_folders_library),
                                    entry.artwork?.url.orEmpty(),
                                    {
                                        opened = target
                                        openRemote(vm.indexed.id, entry.entity)
                                    },
                                    if (target == returning) Modifier.tvInitialFocus(target) else Modifier,
                                )
                            }
                            itemsIndexed(visible, key = { _, entry -> entry.value.key }) { index, entry ->
                                if (index >= visible.size - 3 && page.itemCount > 0) page[page.itemCount - 1]
                                page[entry.index]?.let { scoped ->
                                    val art =
                                        scoped.item.artwork
                                            ?.url
                                            .orEmpty()
                                    TvMusicCollectionCard(scoped.item.title, scoped.provider.name, art, {
                                        opened = scoped.key
                                        openRemote(scoped.provider.id, scoped.item.entity)
                                    }, if (scoped.key == returning) Modifier.tvInitialFocus(scoped.key) else Modifier)
                                }
                            }
                        }
                    }
                }
            }
            if (genres.isNotEmpty()) {
                item("genres") {
                    TvSectionHeader(stringResource(R.string.library_moods), Modifier.padding(padding))
                    LazyRow(Modifier.tvRowFocus(), contentPadding = padding, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(genres, key = { it.id }) { genre ->
                            val releases = LocalRef.All(LocalSection.RELEASES, genre.id).entity
                            val target = "genre:" + genre.id
                            TvButton(genre.label, {
                                opened = target
                                openRemote(vm.indexed.id, releases)
                            }, if (target == returning) Modifier.tvInitialFocus(target) else Modifier)
                        }
                    }
                }
            }
            if (discovery.isNotEmpty()) {
                item("discovery") {
                    TvMediaRow(discovery, { "${it.first.id}:${it.second.entity}" }, title = suggestions) { (source, entry) ->
                        TvMusicCollectionCard(entry.title, source.label, entry.artwork?.url.orEmpty(), {
                            val song = entry.track?.toMusicTrack(source.id)
                            if (song != null) {
                                play(selectedLikedTrack(song, suggested), suggested, suggestions)
                            } else {
                                openRemote(source.id, entry.entity)
                            }
                        })
                    }
                }
            }
            items(errors.keys.toList(), key = { "error:" + it }) { name ->
                TvButton(stringResource(R.string.library_provider_unavailable, name), { vm.open(true) })
            }
            val noSavedItems = tracks.isEmpty() && played.isEmpty() && folders.isEmpty() && lists.isEmpty()
            if (noSavedItems && providers.isEmpty() && discovery.isEmpty()) {
                item { TvMessageState(stringResource(R.string.tv_library_empty)) }
            }
        }
    }
}
