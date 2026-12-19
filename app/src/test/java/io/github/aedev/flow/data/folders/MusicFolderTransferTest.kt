package io.github.aedev.flow.data.folders

import androidx.datastore.preferences.core.PreferenceDataStoreFactory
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

class MusicFolderTransferTest {
    @get:Rule val temp = TemporaryFolder()

    @Test fun restoreAddsFoldersOnceWithoutOverwritingExistingCredentials() =
        runBlocking {
            val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
            val data = PreferenceDataStoreFactory.create(scope = scope) { temp.newFile("transfer.preferences_pb") }
            val store = MusicFolderStore(data, { it.reversed() }, { it.orEmpty().reversed() })
            try {
                val folder = MusicFolder(name = "Music", kind = MusicFolderKind.SMB, host = "nas", share = "Music")
                val generated =
                    java.util.UUID
                        .randomUUID()
                        .toString()
                store.importMissing(listOf(folder), mapOf(folder.id to generated))
                store.importMissing(listOf(folder.copy(host = "other")), mapOf(folder.id to ""))
                assertThat(store.folders.first()).containsExactly(folder)
                assertThat(store.password(folder.id)).isEqualTo(generated)
            } finally {
                scope.cancel()
            }
        }
}
