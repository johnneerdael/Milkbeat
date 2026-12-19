package io.github.aedev.flow.ui.tv.screens.library

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import io.github.aedev.flow.R
import io.github.aedev.flow.data.backup.LibraryTransferModel
import io.github.aedev.flow.ui.tv.components.TvButton
import io.github.aedev.flow.ui.tv.components.TvFilterChip
import io.github.aedev.flow.ui.tv.screens.settings.consentItems
import nl.neerdael.milkbeat.catalog.ProviderAccount
import io.github.aedev.flow.ui.tv.theme.LocalTvDimens

@Composable
internal fun LibraryTransfer(signIn: (String, String) -> Unit, vm: LibraryTransferModel = hiltViewModel()) {
    val consent by vm.consent.collectAsStateWithLifecycle()
    val checking by vm.checking.collectAsStateWithLifecycle()
    val unavailable by vm.unavailable.collectAsStateWithLifecycle()
    val installed by vm.registry.state.collectAsStateWithLifecycle()
    val accounts by vm.accounts.accounts.collectAsStateWithLifecycle()
    val status by vm.status.collectAsStateWithLifecycle()
    val preview by vm.review.collectAsStateWithLifecycle()
    var password by remember { mutableStateOf("") }
    var encrypted by remember { mutableStateOf(false) }
    val save = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/octet-stream")) { uri ->
        if (uri != null && (!encrypted || password.length >= 12)) {
            vm.export(uri, if (encrypted) password.toCharArray() else charArrayOf())
        }
        password = ""
    }
    val load = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) vm.inspect(uri, password.toCharArray())
        password = ""
    }
    LazyColumn(contentPadding = PaddingValues(horizontal = LocalTvDimens.current.overscanHorizontal),
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        if (checking) {
            item { Text(stringResource(R.string.library_backup_busy)) }
            return@LazyColumn
        }
        consent?.let {
            consentItems(it, vm::install) { vm.consent.value = null }
            return@LazyColumn
        }
        if (status != 0) item { Text(stringResource(status)) }
        if (status != R.string.library_backup_busy && preview == null) {
            item { TvFilterChip(stringResource(R.string.library_portable), encrypted, { encrypted = !encrypted }) }
            item {
                OutlinedTextField(password, { password = it }, singleLine = true,
                    visualTransformation = PasswordVisualTransformation(),
                    label = { Text(stringResource(R.string.library_passphrase)) })
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    TvButton(stringResource(R.string.library_export_file), {
                        save.launch(if (encrypted) "Milkbeat.mbk" else "Milkbeat.zip")
                    }, enabled = if (encrypted) password.length >= 12 else password.isEmpty())
                    TvButton(stringResource(R.string.library_import_file), { load.launch(arrayOf("*/*")) })
                }
            }
        }
        preview?.let { data ->
            item {
                Text(stringResource(R.string.library_backup_summary, data.app.playlists.orEmpty().size,
                    data.app.likedVideos.orEmpty().size, data.app.viewHistory.orEmpty().size))
            }
            item { Text(stringResource(R.string.library_plugins_review, data.settings?.folders.orEmpty().size,
                data.settings?.plugins.orEmpty().size)) }
            items(data.missing) { id ->
                if (id in unavailable) Text(stringResource(R.string.library_provider_unavailable, id))
                TvButton(stringResource(R.string.library_missing_plugin, id), { vm.fetchPlugin(id) })
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    TvButton(stringResource(R.string.cancel), { vm.review.value = null })
                    TvButton(stringResource(R.string.library_restore_file), { vm.restore(data) })
                }
            }
        }
        installed.plugins.filter { it.enabled && it.manifest.signIn.isNotEmpty() }.forEach { plugin ->
            item("account:" + plugin.id) {
                val signed = accounts[plugin.id] is ProviderAccount.SignedIn
                Text(plugin.manifest.name + " · " + stringResource(
                    if (signed) R.string.tv_plugins_signed_in else R.string.tv_plugins_not_signed_in))
                if (!signed) plugin.manifest.signIn.forEach { method ->
                    TvButton(method.label, { signIn(plugin.id, method.id) })
                }
            }
        }
    }
}
