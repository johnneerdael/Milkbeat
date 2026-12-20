package io.github.aedev.flow.ui.tv.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import io.github.aedev.flow.R
import io.github.aedev.flow.plugin.install.PendingInstall
import nl.neerdael.milkbeat.plugin.PluginManifest

internal fun LazyListScope.consentItems(
    pending: PendingInstall,
    onInstall: () -> Unit,
    onCancel: () -> Unit,
) {
    val manifest = pending.pack.manifest
    item(key = "consent-title") {
        TvSectionHeader(
            stringResource(
                when {
                    pending.isReinstall -> R.string.tv_plugins_reinstall_title
                    pending.isUpdate -> R.string.tv_plugins_update_title
                    else -> R.string.tv_plugins_install_title
                },
                manifest.name,
                manifest.version,
            ),
        )
    }
    manifest.author?.let { item(key = "consent-author") { PluginStatusText(stringResource(R.string.tv_plugins_by, it.name)) } }
    manifest.description?.let { item(key = "consent-description") { PluginStatusText(it) } }
    item(key = "consent-roles") { PluginStatusText(stringResource(R.string.tv_plugins_provides, rolesLabel(manifest))) }
    val network = if (pending.isUpdate) pending.newNetwork else manifest.permissions.network
    if (network.isNotEmpty()) {
        item(key = "consent-network") {
            PluginStatusText(stringResource(R.string.tv_plugins_network, network.joinToString(", ")))
        }
    }
    val browser = if (pending.isUpdate) pending.newBrowser else manifest.permissions.browser
    if (browser.isNotEmpty()) {
        item(key = "consent-browser") {
            PluginStatusText(stringResource(R.string.tv_plugins_browser, browser.joinToString(", ")))
        }
    }
    item(key = "consent-actions") {
        // A plugin link opens this from outside the app, with focus nowhere near it.
        val installFocus = remember { FocusRequester() }
        LaunchedEffect(pending) {
            withFrameNanos { }
            runCatching { installFocus.requestFocus() }
        }
        Row(modifier = Modifier.padding(top = 12.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            TvButton(
                text =
                    stringResource(
                        when {
                            pending.isReinstall -> R.string.tv_plugins_reinstall
                            pending.isUpdate -> R.string.tv_plugins_update
                            else -> R.string.tv_plugins_install
                        },
                    ),
                onClick = onInstall,
                modifier = Modifier.focusRequester(installFocus),
            )
            TvButton(text = stringResource(R.string.cancel), onClick = onCancel)
        }
    }
}

@Composable
internal fun PluginStatusText(
    text: String,
    error: Boolean = false,
) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyMedium,
        color = if (error) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant,
    )
}

@Composable
internal fun rolesLabel(manifest: PluginManifest): String =
    listOfNotNull(
        manifest.roles.metadata?.let { stringResource(R.string.tv_plugins_role_metadata) },
        manifest.roles.audio?.let { stringResource(R.string.tv_plugins_role_audio) },
        manifest.roles.video?.let { stringResource(R.string.tv_plugins_role_video) },
    ).joinToString(", ")
