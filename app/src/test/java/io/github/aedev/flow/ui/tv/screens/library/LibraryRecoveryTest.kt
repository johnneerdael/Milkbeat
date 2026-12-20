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

    @Test fun localLikeUsesFavoriteDescriptorUnderServiceFilter() {
        val like = MusicTrack("id", "song", "artist", "", 0)
        val favorite = like.copy(provider = "service", duration = 180, descriptor = "fixture")
        assertThat(sourceSongs(listOf(like), listOf(favorite), emptyList(), "service")).containsExactly(favorite)
        assertThat(sourceSongs(emptyList(), listOf(favorite), emptyList(), "service")).isEmpty()
    }

    @Test fun historyRecoversProviderWithoutResurrectingRemovedTracksOrMatchingAnIdCollision() {
        val row = MusicTrack("id", "song", "artist", "", 90)
        val saved = row.copy(provider = "music", descriptor = "fixture")
        val playback = listOf(saved, saved.copy(videoId = "removed"))
        assertThat(sourceSongs(listOf(row), playback, emptyList(), "music")).containsExactly(saved)
        assertThat(sourceSongs(listOf(row.copy(title = "other")), playback, emptyList(), "music")).isEmpty()
        assertThat(sourceSongs(listOf(row), playback, emptyList(), "other")).isEmpty()
    }
}
