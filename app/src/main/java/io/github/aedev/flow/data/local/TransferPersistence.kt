package io.github.aedev.flow.data.local

import android.content.Context
import android.net.Uri
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.room.withTransaction
import dagger.hilt.android.qualifiers.ApplicationContext
import io.github.aedev.flow.data.audio.eq.EqualizerRepository
import io.github.aedev.flow.data.folders.musicFolderData
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import java.io.File
import javax.inject.Inject

internal class ReviewedAppData(
    val json: String,
) {
    private val root = Json.parseToJsonElement(json).jsonObject

    init {
        val version =
            root
                .getValue("version")
                .jsonPrimitive.content
                .toInt()
        require(version in 1..2)
        require(listOf("playlists", "viewHistory", "likedVideos", "settings").any(root::containsKey))
    }

    val playlists = root["playlists"]?.jsonArray
    val likedVideos = root["likedVideos"]?.jsonArray
    val viewHistory = root["viewHistory"]?.jsonArray
}

internal suspend fun DataStore<Preferences>.rollbackPoint(): suspend () -> Unit {
    val original = data.first()
    return { updateData { original } }
}

internal class TransferPersistence
    @Inject
    constructor(
        @ApplicationContext private val context: Context,
        private val repository: BackupRepository,
        private val player: PlayerPreferences,
        private val music: io.github.aedev.flow.data.music.PlaylistRepository,
        private val database: AppDatabase,
        private val equalizer: EqualizerRepository,
    ) {
        // The existing import and export API takes a Uri. Never grant this private file to another process.
        private suspend fun <T> staging(action: suspend (File) -> T): T {
            val file = File.createTempFile("transfer-", ".json", context.cacheDir)
            try {
                return action(file)
            } finally {
                file.delete()
            }
        }

        suspend fun snapshotJson(): String =
            staging { file ->
                repository.exportData(Uri.fromFile(file)).getOrThrow()
                file.readText()
            }

        suspend fun restoreSources(
            favorites: List<io.github.aedev.flow.data.music.model.MusicTrack>,
            history: List<io.github.aedev.flow.data.music.model.MusicTrack>,
        ) {
            val order = if (history.isEmpty()) emptyList() else database.watchHistoryDao().musicIdsByRecency()
            music.restoreSources(favorites, history, order)
        }

        suspend fun guardedImport(
            app: ReviewedAppData,
            extras: suspend () -> Unit,
        ) {
            val stores =
                with(context) {
                    listOf(
                        dataStore,
                        searchDataStore,
                        subscriptionsDataStore,
                        likedVideosDataStore,
                        visualizerDataStore,
                        musicFolderData,
                        player.restoreStore,
                        music.restoreStore,
                    )
                }
            val previous = stores.map { it.rollbackPoint() }
            val eq = equalizer.exportJson()
            try {
                staging { file ->
                    file.writeText(app.json)
                    database.withTransaction {
                        repository.importData(Uri.fromFile(file)).getOrThrow()
                        extras()
                    }
                }
            } catch (failure: Throwable) {
                withContext(NonCancellable) {
                    previous.forEach { rollback ->
                        runCatching { rollback() }.onFailure(failure::addSuppressed)
                    }
                    runCatching { equalizer.importJson(eq) }.onFailure(failure::addSuppressed)
                }
                throw failure
            }
        }
    }
