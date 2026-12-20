package io.github.aedev.flow.ui.screens.music

import com.google.common.truth.Truth.assertThat
import io.github.aedev.flow.plugin.catalog.ProviderEntityReference
import io.github.aedev.flow.plugin.catalog.toMusicTrack
import nl.neerdael.milkbeat.catalog.EntityKind
import nl.neerdael.milkbeat.catalog.EntityRef
import nl.neerdael.milkbeat.catalog.TrackDescriptor
import org.junit.Test

class MusicLikeIdentityTest {
    @Test fun scopedPlaybackUsesOriginalLikeWithoutTakingAnotherServicesId() {
        val descriptor = TrackDescriptor(EntityRef(EntityKind.TRACK, "same"), "song")
        val raw = descriptor.toMusicTrack("one")
        val scoped = raw.copy(videoId = ProviderEntityReference.encode("one", descriptor.ref))
        assertThat(scoped.likeId(listOf(raw))).isEqualTo(raw.videoId)
        assertThat(raw.likeId(listOf(scoped))).isEqualTo(scoped.videoId)
        assertThat(scoped.likeId(listOf(descriptor.toMusicTrack("two")))).isEqualTo(scoped.videoId)
    }
}
