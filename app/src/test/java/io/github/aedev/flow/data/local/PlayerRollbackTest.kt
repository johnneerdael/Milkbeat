package io.github.aedev.flow.data.local

import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

class PlayerRollbackTest {
    @get:Rule val temp = TemporaryFolder()

    @Test fun rollbackRemovesNewKeysAndRetainsDeviceSecrets() =
        runBlocking {
            val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
            val data = PreferenceDataStoreFactory.create(scope = scope) { temp.newFile("player.preferences_pb") }
            try {
                val original = data.edit { it[stringPreferencesKey("proxy_password")] = "fixture" }
                val rollback = data.rollbackPoint()
                val imported = SettingsBackup(booleans = mapOf("background_play_enabled" to false))
                data.edit { it.applyPlayerBackup(imported) }
                assertThat(data.data.first().toPlayerBackup()).isEqualTo(imported)
                rollback()
                assertThat(data.data.first()).isEqualTo(original)
            } finally {
                scope.cancel()
            }
        }
}
