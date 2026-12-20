package io.github.aedev.flow.ui.tv.screens.library

import com.google.common.truth.Truth.assertThat
import io.github.aedev.flow.data.music.model.MusicTrack
import org.junit.Test

class LibraryRecoveryTest {
    @Test fun lostPassphraseOrMissingModeCannotRequestPlaintext() {
        assertThat(exportSecret(true, "")).isNull()
        assertThat(exportSecret(null, "")).isNull()
        assertThat(exportSecret(true, "example passphrase")?.size).isEqualTo(18)
        assertThat(exportSecret(false, "")?.size).isEqualTo(0)
    }

    @Test fun historyRecoversProviderWithoutResurrectingRemovedTracksOrMatchingAnIdCollision() {
        val row = MusicTrack("id", "song", "artist", "", 90)
        val saved = row.copy(provider = "music", descriptor = "fixture")
        val playback = listOf(saved, saved.copy(videoId = "removed"))
        assertThat(recentSongs(listOf(row), playback, emptyList(), "music")).containsExactly(saved)
        assertThat(recentSongs(listOf(row.copy(title = "other")), playback, emptyList(), "music")).isEmpty()
        assertThat(recentSongs(listOf(row), playback, emptyList(), "other")).isEmpty()
    }
}
