package io.github.aedev.flow.data.local

import android.content.Context
import android.net.Uri
import androidx.room.withTransaction
import dagger.hilt.android.EntryPointAccessors
import dagger.hilt.android.qualifiers.ApplicationContext
import io.github.aedev.flow.data.folders.musicFolderData
import io.github.aedev.flow.player.audio.AudioEffectsEntryPoint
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

internal class TransferPersistence
    @Inject
    constructor(
        @ApplicationContext private val context: Context,
        private val repository: BackupRepository,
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

        suspend fun guardedImport(
            app: ReviewedAppData,
            extras: suspend () -> Unit,
        ) {
            val stores =
                with(context) {
                    listOf(dataStore, searchDataStore, subscriptionsDataStore, likedVideosDataStore, visualizerDataStore, musicFolderData)
                }
            val previous = stores.associateWith { it.data.first() }
            val player = PlayerPreferences(context)
            val preferences = player.getExportData()
            val equalizer = EntryPointAccessors.fromApplication(context, AudioEffectsEntryPoint::class.java).equalizerRepository()
            val eq = equalizer.exportJson()
            try {
                staging { file ->
                    file.writeText(app.json)
                    AppDatabase.getDatabase(context).withTransaction {
                        repository.importData(Uri.fromFile(file)).getOrThrow()
                        extras()
                    }
                }
            } catch (failure: Throwable) {
                withContext(NonCancellable) {
                    previous.forEach { (store, snapshot) ->
                        runCatching { store.updateData { snapshot } }.onFailure(failure::addSuppressed)
                    }
                    runCatching { player.restoreData(preferences) }.onFailure(failure::addSuppressed)
                    runCatching { equalizer.importJson(eq) }.onFailure(failure::addSuppressed)
                }
                throw failure
            }
        }
    }
