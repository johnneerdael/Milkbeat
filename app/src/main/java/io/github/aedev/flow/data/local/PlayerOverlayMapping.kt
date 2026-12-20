package io.github.aedev.flow.data.local

import androidx.datastore.preferences.core.*
import io.github.aedev.flow.data.local.PlayerPreferenceKeys as Keys

// SponsorBlock per-category color preferences (stored as ARGB Int)
private val sbColorKeys: Map<String, Preferences.Key<Int>> =
    mapOf(
        "sponsor" to Keys.SB_COLOR_SPONSOR,
        "intro" to Keys.SB_COLOR_INTRO,
        "outro" to Keys.SB_COLOR_OUTRO,
        "selfpromo" to Keys.SB_COLOR_SELFPROMO,
        "interaction" to Keys.SB_COLOR_INTERACTION,
        "music_offtopic" to Keys.SB_COLOR_MUSIC_OFFTOPIC,
        "filler" to Keys.SB_COLOR_FILLER,
        "preview" to Keys.SB_COLOR_PREVIEW,
        "exclusive_access" to Keys.SB_COLOR_EXCLUSIVE_ACCESS,
    )

/**
 * Every user-chosen category colour in a single read. The seek bar paints all categories at
 * once, so collecting [sbColorForCategory] per category there would mean nine separate
 * collectors over the same DataStore.
 */
private fun Preferences.readSponsorCategoryColors(): Map<String, Int> {
    val colors = mutableMapOf<String, Int>()
    sbColorKeys.forEach { (category, key) -> this[key]?.let { colors[category] = it } }
    return colors
}

private val overlayDefaults = PlayerOverlayPreferences()

internal fun Preferences.toOverlayPreferences(): PlayerOverlayPreferences {
    val fullscreenPaddingMode =
        this[Keys.FULLSCREEN_SEEKBAR_PADDING_MODE]
            ?.let { storedMode -> runCatching { SeekbarPaddingMode.valueOf(storedMode) }.getOrNull() }
            ?: SeekbarPaddingMode.DEFAULT

    return PlayerOverlayPreferences(
        castEnabled = this[Keys.OVERLAY_CAST_ENABLED] ?: overlayDefaults.castEnabled,
        captionsEnabled = this[Keys.OVERLAY_CC_ENABLED] ?: overlayDefaults.captionsEnabled,
        pipEnabled = this[Keys.OVERLAY_PIP_ENABLED] ?: overlayDefaults.pipEnabled,
        autoplayEnabled = this[Keys.OVERLAY_AUTOPLAY_ENABLED] ?: overlayDefaults.autoplayEnabled,
        sleepTimerEnabled = this[Keys.OVERLAY_SLEEPTIMER_ENABLED] ?: overlayDefaults.sleepTimerEnabled,
        speedIndicatorEnabled =
            this[Keys.OVERLAY_SPEED_INDICATOR_ENABLED] ?: overlayDefaults.speedIndicatorEnabled,
        commentsEnabled = this[Keys.OVERLAY_COMMENTS_ENABLED] ?: overlayDefaults.commentsEnabled,
        showControlsWhileLoading =
            this[Keys.SHOW_CONTROLS_WHILE_LOADING] ?: overlayDefaults.showControlsWhileLoading,
        fullscreenSeekbarHorizontalPaddingDp =
            resolveSeekbarHorizontalPaddingDp(
                mode = fullscreenPaddingMode,
                customPaddingDp =
                    (this[Keys.FULLSCREEN_SEEKBAR_CUSTOM_PADDING_DP] ?: DEFAULT_FULLSCREEN_SEEKBAR_PADDING_DP)
                        .coerceIn(0, MAX_FULLSCREEN_SEEKBAR_PADDING_DP),
                defaultPaddingDp = DEFAULT_FULLSCREEN_SEEKBAR_PADDING_DP,
                maxPaddingDp = MAX_FULLSCREEN_SEEKBAR_PADDING_DP,
            ),
        portraitSeekbarHorizontalPaddingDp =
            resolveSeekbarHorizontalPaddingDp(
                mode = resolvePortraitSeekbarPaddingMode(this[Keys.PORTRAIT_SEEKBAR_PADDING_MODE]),
                customPaddingDp =
                    (this[Keys.PORTRAIT_SEEKBAR_CUSTOM_PADDING_DP] ?: DEFAULT_PORTRAIT_SEEKBAR_PADDING_DP)
                        .coerceIn(0, MAX_PORTRAIT_SEEKBAR_PADDING_DP),
                defaultPaddingDp = DEFAULT_PORTRAIT_SEEKBAR_PADDING_DP,
                maxPaddingDp = MAX_PORTRAIT_SEEKBAR_PADDING_DP,
            ),
        scrubPreviewStyle = resolveScrubPreviewStyle(this[Keys.SCRUB_PREVIEW_STYLE]),
        frameStepButtonsEnabled =
            this[Keys.FRAME_STEP_BUTTONS_ENABLED] ?: overlayDefaults.frameStepButtonsEnabled,
        sponsorCategoryColors = readSponsorCategoryColors(),
    )
}
