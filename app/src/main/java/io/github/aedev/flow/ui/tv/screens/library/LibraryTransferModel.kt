package io.github.aedev.flow.ui.tv.screens.library

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import io.github.aedev.flow.R
import io.github.aedev.flow.data.backup.BackupCoordinator
import io.github.aedev.flow.data.backup.PortableArchive
import io.github.aedev.flow.data.backup.PortableSong
import io.github.aedev.flow.data.backup.sourcesFor
import io.github.aedev.flow.data.folders.*
import io.github.aedev.flow.data.library.index.LibraryScanJobs
import io.github.aedev.flow.data.local.ReviewedAppData
import io.github.aedev.flow.data.local.TransferPersistence
import io.github.aedev.flow.data.local.VisualizerPreferences
import io.github.aedev.flow.data.stats.RecapBackup
import io.github.aedev.flow.plugin.catalog.PluginAccounts
import io.github.aedev.flow.plugin.install.BrowserVerification
import io.github.aedev.flow.plugin.install.BrowserVerificationRequiredException
import io.github.aedev.flow.plugin.install.PendingInstall
import io.github.aedev.flow.plugin.install.PluginDownloadCodes
import io.github.aedev.flow.plugin.install.PluginInstaller
import io.github.aedev.flow.plugin.registry.PluginRegistry
import io.github.aedev.flow.plugin.registry.ProviderSelection
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.io.ByteArrayOutputStream
import java.io.InputStream
import java.util.zip.ZipEntry
import java.util.zip.ZipInputStream
import java.util.zip.ZipOutputStream
import javax.inject.Inject

@Serializable
internal data class PluginRecord(
    val id: String,
    val version: Int,
    val signer: String,
    val enabled: Boolean,
)

@Serializable
internal data class TransferSettings(
    val folders: List<MusicFolder>,
    val passwords: Map<String, String>,
    val visualizer: Map<String, String>,
    val selection: ProviderSelection,
    val plugins: List<PluginRecord>,
    val favorites: List<PortableSong> = emptyList(),
    val history: List<PortableSong> = emptyList(),
)

internal data class Review(
    val app: ReviewedAppData,
    val settings: TransferSettings?,
    val missing: List<String>,
    val brain: ByteArray?,
    val recap: ByteArray?,
)

private const val LIMIT = 48 * 1024 * 1024

internal fun exportSecret(
    encrypted: Boolean?,
    password: String,
): CharArray? =
    when (encrypted) {
        false -> charArrayOf()
        true -> password.takeIf { it.length >= 12 }?.toCharArray()
        null -> null
    }

private fun InputStream.bounded(limit: Int): ByteArray {
    val out = ByteArrayOutputStream()
    val buffer = ByteArray(8192)
    while (true) {
        val count = read(buffer)
        if (count < 0) return out.toByteArray()
        require(out.size() + count <= limit)
        out.write(buffer, 0, count)
    }
}

@HiltViewModel
internal class LibraryTransferModel
    @Inject
    constructor(
        @ApplicationContext context: Context,
        private val backup: TransferPersistence,
        private val music: io.github.aedev.flow.data.music.PlaylistRepository,
        private val scans: LibraryScanJobs,
        private val coordinator: BackupCoordinator,
        private val store: MusicFolderStore,
        private val visualizer: VisualizerPreferences,
        private val codes: PluginDownloadCodes,
        private val installer: PluginInstaller,
        val accounts: PluginAccounts,
        val registry: PluginRegistry,
    ) : ViewModel() {
        val consent = MutableStateFlow<PendingInstall?>(null)
        val unavailable = MutableStateFlow<Set<String>>(emptySet())
        val checking = MutableStateFlow(false)

        val verification = MutableStateFlow<Pair<String, BrowserVerification>?>(null)

        fun fetchPlugin(id: String) = fetch(id) { installer.fetch(requireNotNull(codes.trustedCode(id))) }

        fun verified(url: String) {
            val (id, challenge) = verification.value ?: return
            verification.value = null
            fetch(id) { installer.fetch(challenge, url) }
        }

        private fun fetch(
            id: String,
            load: suspend () -> PendingInstall,
        ) {
            val record =
                review.value
                    ?.settings
                    ?.plugins
                    ?.singleOrNull { it.id == id } ?: return
            if (!checking.compareAndSet(false, true)) return
            viewModelScope.launch(Dispatchers.IO) {
                try {
                    val pending = load()
                    require(
                        pending.pack.manifest.id == id && pending.pack.signerFingerprint == record.signer &&
                            pending.pack.manifest.versionCode >= record.version,
                    )
                    consent.value = pending
                } catch (e: BrowserVerificationRequiredException) {
                    verification.value = id to e.verification
                } catch (e: CancellationException) {
                    throw e
                } catch (_: Exception) {
                    unavailable.value += id
                } finally {
                    checking.value = false
                }
            }
        }

        fun install() {
            val pending = consent.value ?: return
            if (!checking.compareAndSet(false, true)) return
            viewModelScope.launch {
                try {
                    val installed = installer.install(pending)
                    accounts.replaced(installed.id)
                    review.value = review.value?.let { it.copy(missing = it.missing - installed.id) }
                    accounts.refresh(installed.id)
                } catch (e: CancellationException) {
                    throw e
                } catch (_: Exception) {
                    unavailable.value += pending.pack.manifest.id
                } finally {
                    consent.value = null
                    checking.value = false
                }
            }
        }

        private val resolver = context.contentResolver
        val status = MutableStateFlow(0)
        val review = MutableStateFlow<Review?>(null)

        private fun runTransfer(
            password: CharArray = charArrayOf(),
            action: suspend () -> Unit,
        ) {
            if (status.value == R.string.library_backup_busy) return
            status.value = R.string.library_backup_busy
            review.value = null
            viewModelScope.launch(Dispatchers.IO) {
                try {
                    check(!coordinator.isRunning)
                    action()
                    status.value = if (review.value == null) R.string.library_backup_done else 0
                } catch (e: CancellationException) {
                    throw e
                } catch (_: Exception) {
                    status.value = R.string.library_backup_invalid
                } finally {
                    password.fill('\u0000')
                }
            }
        }

        val folders = store.folders

        fun export(
            uri: Uri,
            password: CharArray,
            selected: Set<String>,
        ) = runTransfer(password) {
            val folders = store.folders.first()
            val credentials =
                if (password.isEmpty()) {
                    emptyMap()
                } else {
                    folders
                        .filter { it.kind == MusicFolderKind.SMB && !it.guest && it.id in selected }
                        .associate { it.id to store.access(it.id, it.revision).secrets.password }
                }
            val plugins = registry.state.value
            val app = ReviewedAppData(backup.snapshotJson())
            val settings =
                TransferSettings(
                    folders,
                    credentials,
                    visualizer.snapshot(),
                    plugins.selection,
                    plugins.plugins.map { PluginRecord(it.id, it.manifest.versionCode, it.signerFingerprint, it.enabled) },
                    app.likedVideos.sourcesFor(music.favorites.first()),
                    app.viewHistory.sourcesFor(music.history.first()),
                )
            val (brain, recap) = coordinator.snapshotExtras()
            val entries =
                mapOf(
                    "app_data.json" to app.json.encodeToByteArray(),
                    "music_brain.json" to brain,
                    "recap_stats.json" to recap,
                    "library.json" to Json.encodeToString(settings).encodeToByteArray(),
                )
            require(entries.values.sumOf { it?.size?.toLong() ?: 0L } <= LIMIT)
            val stream = ByteArrayOutputStream()
            ZipOutputStream(stream).use { zip ->
                entries.forEach { (name, bytes) ->
                    if (bytes != null) {
                        zip.putNextEntry(ZipEntry(name))
                        zip.write(bytes)
                        zip.closeEntry()
                    }
                }
            }
            val raw = stream.toByteArray()
            val output = if (password.isEmpty()) raw else PortableArchive.seal(raw, password)
            require(output.size <= LIMIT)
            requireNotNull(resolver.openOutputStream(uri, "wt")).use { it.write(output) }
        }

        fun inspect(
            uri: Uri,
            password: CharArray,
        ) = runTransfer(password) {
            unavailable.value = emptySet()
            val bytes = requireNotNull(resolver.openInputStream(uri)).use { it.bounded(LIMIT) }
            val encrypted = PortableArchive.encrypted(bytes)
            val raw = if (encrypted) PortableArchive.open(bytes, password) else bytes
            val entries = mutableMapOf<String, ByteArray>()
            if (raw.first() == 'P'.code.toByte()) {
                ZipInputStream(raw.inputStream()).use { zip ->
                    var remaining = LIMIT
                    while (true) {
                        val entry = zip.nextEntry ?: break
                        require(entries.size < 16 && entry.name !in entries)
                        val payload = zip.bounded(remaining)
                        remaining -= payload.size
                        entries[entry.name] = payload
                    }
                }
            } else {
                entries["app_data.json"] = raw
            }
            val app = ReviewedAppData(entries.getValue("app_data.json").decodeToString())
            val settings = entries["library.json"]?.let { Json.decodeFromString<TransferSettings>(it.decodeToString()) }
            settings?.let {
                require(it.history.size <= 100)
                require(app.likedVideos.sourcesFor(it.favorites.map(PortableSong::track)) == it.favorites)
                require(app.viewHistory.sourcesFor(it.history.map(PortableSong::track)) == it.history)
                require(it.plugins.distinctBy { p -> p.id }.size == it.plugins.size)
                require(it.folders.all { f -> f.isValid() } && it.folders.distinctBy { f -> f.id }.size == it.folders.size)
                require(it.passwords.keys.all { id -> encrypted && it.folders.any { f -> f.id == id && f.kind == MusicFolderKind.SMB } })
            }
            val missing =
                settings
                    ?.plugins
                    .orEmpty()
                    .filterNot { record ->
                        registry.state.value.plugins.any {
                            it.id == record.id && it.signerFingerprint == record.signer &&
                                it.manifest.versionCode >= record.version
                        }
                    }.map { it.id }
            entries["recap_stats.json"]?.let { requireNotNull(RecapBackup.decode(it)) }
            review.value = Review(app, settings, missing, entries["music_brain.json"], entries["recap_stats.json"])
        }

        fun restore(snapshot: Review) =
            runTransfer {
                val original = registry.state.value
                val (brain, recap) = coordinator.snapshotExtras()
                try {
                    backup.guardedImport(snapshot.app) {
                        snapshot.settings?.let {
                            backup.restoreSources(it.favorites.map(PortableSong::track), it.history.map(PortableSong::track))
                            visualizer.restore(it.visualizer)
                            store.importMissing(it.folders, it.passwords)
                            if (snapshot.missing.isEmpty() && it.plugins.isNotEmpty()) {
                                val ids = it.plugins.filter { p -> p.enabled }.map { p -> p.id }
                                if (it.selection.audio.all(ids::contains) && (it.selection.video == null || it.selection.video in ids)) {
                                    registry.restoreSelection(it.selection, it.plugins.associate { p -> p.id to (p.signer to p.enabled) })
                                }
                            }
                        }
                        coordinator.restoreExtras(snapshot.brain, snapshot.recap)
                    }
                } catch (failure: Throwable) {
                    withContext(NonCancellable) {
                        runCatching {
                            registry.restoreSelection(
                                original.selection,
                                original.plugins.associate { p ->
                                    p.id to
                                        (p.signerFingerprint to p.enabled)
                                },
                            )
                        }
                        runCatching { coordinator.restoreExtras(brain, recap) }
                    }
                    throw failure
                }
                if (!snapshot.settings?.folders.isNullOrEmpty()) scans.scanIfStale()
            }
    }
