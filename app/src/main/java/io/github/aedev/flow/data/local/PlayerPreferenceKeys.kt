package io.github.aedev.flow.data.local

import androidx.datastore.preferences.core.*

internal object PlayerPreferenceKeys {
    val BACKGROUND_PLAY_ENABLED = booleanPreferencesKey("background_play_enabled")
    val AUTOPLAY_ENABLED = booleanPreferencesKey("autoplay_enabled")
    val QUEUE_AUTOPLAY_ENABLED = booleanPreferencesKey("queue_autoplay_enabled")
    val MUSIC_ENDLESS_RADIO_ENABLED = booleanPreferencesKey("music_endless_radio_enabled")
    val AUTOPLAY_COUNTDOWN_SECONDS = intPreferencesKey("autoplay_countdown_seconds")
    val SHOW_CONTROLS_WHILE_LOADING = booleanPreferencesKey("show_controls_while_loading")
    val VIDEO_LOOP_ENABLED = booleanPreferencesKey("video_loop_enabled")
    val VIDEO_AMBIENT_MODE_ENABLED = booleanPreferencesKey("video_ambient_mode_enabled")
    val SUBTITLES_ENABLED = booleanPreferencesKey("subtitles_enabled")
    val PREFERRED_SUBTITLE_LANGUAGE = stringPreferencesKey("preferred_subtitle_language")
    val SUBTITLE_FONT_SIZE = floatPreferencesKey("subtitle_font_size")
    val SUBTITLE_TEXT_COLOR = intPreferencesKey("subtitle_text_color")
    val SUBTITLE_BACKGROUND_COLOR = intPreferencesKey("subtitle_background_color")
    val SUBTITLE_BOLD = booleanPreferencesKey("subtitle_bold")
    val SUBTITLE_BOTTOM_PADDING = floatPreferencesKey("subtitle_bottom_padding")
    val PLAYBACK_SPEED = floatPreferencesKey("playback_speed")
    val SLEEP_TIMER_CLOSE_APP_ON_EXPIRY = booleanPreferencesKey("sleep_timer_close_app_on_expiry")
    val TRENDING_REGION = stringPreferencesKey("trending_region")
    val APP_LANGUAGE = stringPreferencesKey("app_language")
    val CONTENT_LANGUAGE = stringPreferencesKey("content_language")
    val MUSIC_LOUDNESS_NORMALIZATION_ENABLED = booleanPreferencesKey("music_loudness_normalization_enabled")
    val SKIP_SILENCE_ENABLED = booleanPreferencesKey("skip_silence_enabled")
    val AUTO_PIP_ENABLED = booleanPreferencesKey("auto_pip_enabled")
    val MANUAL_PIP_BUTTON_ENABLED = booleanPreferencesKey("manual_pip_button_enabled")
    val STABLE_VOLUME_ENABLED = booleanPreferencesKey("stable_volume_enabled")

    // Buffer settings
    val MIN_BUFFER_MS = intPreferencesKey("min_buffer_ms")
    val MAX_BUFFER_MS = intPreferencesKey("max_buffer_ms")
    val BUFFER_FOR_PLAYBACK_MS = intPreferencesKey("buffer_for_playback_ms")
    val BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS = intPreferencesKey("buffer_for_playback_after_rebuffer_ms")

    // Buffer profiles
    val BUFFER_PROFILE = stringPreferencesKey("buffer_profile")

    // Download settings
    val DOWNLOAD_THREADS = intPreferencesKey("download_threads")
    val DOWNLOAD_OVER_WIFI_ONLY = booleanPreferencesKey("download_over_wifi_only")
    val DEFAULT_DOWNLOAD_QUALITY = stringPreferencesKey("default_download_quality")
    val DEFAULT_DOWNLOAD_CODEC = stringPreferencesKey("default_download_codec")
    val DOWNLOAD_LOCATION = stringPreferencesKey("download_location")
    val MUSIC_DOWNLOAD_LOCATION = stringPreferencesKey("music_download_location")

    // Download dialog style + remembered last-used download options (compact dialog)
    val DOWNLOAD_DIALOG_STYLE = stringPreferencesKey("download_dialog_style")
    val LAST_DOWNLOAD_TYPE = stringPreferencesKey("last_download_type")
    val LAST_DOWNLOAD_HEIGHT = intPreferencesKey("last_download_height")
    val LAST_DOWNLOAD_CODEC = stringPreferencesKey("last_download_codec")
    val LAST_DOWNLOAD_AUDIO_LABEL = stringPreferencesKey("last_download_audio_label")
    val PROXY_ENABLED = booleanPreferencesKey("proxy_enabled")
    val PROXY_TYPE = stringPreferencesKey("proxy_type")
    val PROXY_HOST = stringPreferencesKey("proxy_host")
    val PROXY_PORT = intPreferencesKey("proxy_port")
    val PROXY_USERNAME = stringPreferencesKey("proxy_username")
    val PROXY_PASSWORD = stringPreferencesKey("proxy_password")
    val SURFACE_READY_TIMEOUT_MS = longPreferencesKey("surface_ready_timeout_ms")

    // Audio track preference
    val PREFERRED_AUDIO_LANGUAGE = stringPreferencesKey("preferred_audio_language")
    val MUSIC_AUDIO_QUALITY = stringPreferencesKey("music_audio_quality")

    // Subtitle preferences
    val AUTO_ENABLE_SUBTITLES = booleanPreferencesKey("auto_enable_subtitles")

    // Shorts quality preferences
    val SHORTS_QUALITY_WIFI = stringPreferencesKey("shorts_quality_wifi")
    val SHORTS_QUALITY_CELLULAR = stringPreferencesKey("shorts_quality_cellular")

    // UI preferences
    val GRID_ITEM_SIZE = stringPreferencesKey("grid_item_size")
    val SLIDER_STYLE = stringPreferencesKey("slider_style")
    val MUSIC_PLAYER_BACKGROUND_STYLE = stringPreferencesKey("music_player_background_style")
    val HIDE_MUSIC_PLAYER_ARTWORK = booleanPreferencesKey("hide_music_player_artwork")
    val MUSIC_ARTWORK_CONTROL_COLORS = booleanPreferencesKey("music_artwork_control_colors")
    val MUSIC_PLAIN_CONTROL_COLORS = stringPreferencesKey("music_plain_control_colors")
    val SHORTS_PLAYER_UI_MODE = stringPreferencesKey("shorts_player_ui_mode")
    val GESTURE_OVERLAY_STYLE = stringPreferencesKey("gesture_overlay_style")
    val PLAYER_HAPTICS_ENABLED = booleanPreferencesKey("player_haptics_enabled")
    val GROUPED_QUALITY_SELECTOR_ENABLED = booleanPreferencesKey("grouped_quality_selector_enabled")
    val SHORTS_CONTENT_ENABLED = booleanPreferencesKey("shorts_content_enabled")
    val NOTES_ENABLED = booleanPreferencesKey("notes_enabled")
    val CHANNEL_NOTES_ENABLED = booleanPreferencesKey("channel_notes_enabled")
    val VIDEO_NOTES_ENABLED = booleanPreferencesKey("video_notes_enabled")
    val SHORTS_SHELF_ENABLED = booleanPreferencesKey("shorts_shelf_enabled")
    val LIBRARY_SHELF_PREVIEWS_ENABLED = booleanPreferencesKey("library_shelf_previews_enabled")
    val HOME_SHORTS_SHELF_ENABLED = booleanPreferencesKey("home_shorts_shelf_enabled")
    val HOME_NAVIGATION_ENABLED = booleanPreferencesKey("home_navigation_enabled")
    val SHORTS_NAVIGATION_ENABLED = booleanPreferencesKey("shorts_navigation_enabled")
    val BOTTOM_NAV_HIDE_ON_SCROLL = booleanPreferencesKey("bottom_nav_hide_on_scroll")
    val MUSIC_NAVIGATION_ENABLED = booleanPreferencesKey("music_navigation_enabled")
    val SEARCH_NAV_TAB_ENABLED = booleanPreferencesKey("search_nav_tab_enabled")
    val CATEGORIES_NAV_TAB_ENABLED = booleanPreferencesKey("categories_nav_tab_enabled")
    val PREFERRED_LYRICS_PROVIDER = stringPreferencesKey("preferred_lyrics_provider")
    val LYRICS_PROVIDER_ORDER = stringPreferencesKey("lyrics_provider_order")
    val LYRICS_TEXT_ALIGN = stringPreferencesKey("lyrics_text_align")
    val LYRICS_SHOW_TRANSLATION = booleanPreferencesKey("lyrics_show_translation")
    val LYRICS_SHOW_ROMANIZATION = booleanPreferencesKey("lyrics_show_romanization")
    val LYRICS_AUTO_ROMANIZE = booleanPreferencesKey("lyrics_auto_romanize")
    val LYRICS_PROVIDER_ENABLED_BETTERLYRICS = booleanPreferencesKey("lyrics_provider_enabled_betterlyrics")
    val LYRICS_PROVIDER_ENABLED_SIMPMUSIC = booleanPreferencesKey("lyrics_provider_enabled_simpmusic")
    val LYRICS_PROVIDER_ENABLED_LYRICSPLUS = booleanPreferencesKey("lyrics_provider_enabled_lyricsplus")
    val LYRICS_PROVIDER_ENABLED_LRCLIB = booleanPreferencesKey("lyrics_provider_enabled_lrclib")
    val LYRICS_PROVIDER_ENABLED_YOUTUBE = booleanPreferencesKey("lyrics_provider_enabled_youtube")
    val LYRICS_PROVIDER_ENABLED_KUGOU = booleanPreferencesKey("lyrics_provider_enabled_kugou")
    val LYRICS_PROVIDER_ENABLED_PAXSENIX = booleanPreferencesKey("lyrics_provider_enabled_paxsenix")
    val LYRICS_PROVIDER_ENABLED_YOUTUBESUBTITLE = booleanPreferencesKey("lyrics_provider_enabled_youtubesubtitle")
    val SWIPE_GESTURES_ENABLED = booleanPreferencesKey("swipe_gestures_enabled")
    val BRIGHTNESS_SWIPE_GESTURES_ENABLED = booleanPreferencesKey("brightness_swipe_gestures_enabled")
    val REMEMBER_BRIGHTNESS_ENABLED = booleanPreferencesKey("remember_brightness_enabled")
    val REMEMBERED_BRIGHTNESS_LEVEL = floatPreferencesKey("remembered_brightness_level")
    val VOLUME_SWIPE_GESTURES_ENABLED = booleanPreferencesKey("volume_swipe_gestures_enabled")
    val SEEK_SWIPE_GESTURES_ENABLED = booleanPreferencesKey("seek_swipe_gestures_enabled")
    val CONTINUE_WATCHING_ENABLED = booleanPreferencesKey("continue_watching_enabled")
    val SHOW_RELATED_VIDEOS = booleanPreferencesKey("show_related_videos")
    val DOUBLE_TAP_SEEK_SECONDS = intPreferencesKey("double_tap_seek_seconds")
    val HOME_VIEW_MODE = stringPreferencesKey("home_view_mode")
    val HOME_FEED_COLUMNS = stringPreferencesKey("home_feed_columns")
    val HOME_FEED_ENABLED = booleanPreferencesKey("home_feed_enabled")
    val REFRESH_HOME_ON_RESELECT = booleanPreferencesKey("refresh_home_on_reselect")
    val RELATED_CARD_STYLE = stringPreferencesKey("related_card_style")

    // SponsorBlock per-category action keys
    val SB_ACTION_SPONSOR = stringPreferencesKey("sb_action_sponsor")
    val SB_ACTION_INTRO = stringPreferencesKey("sb_action_intro")
    val SB_ACTION_OUTRO = stringPreferencesKey("sb_action_outro")
    val SB_ACTION_SELFPROMO = stringPreferencesKey("sb_action_selfpromo")
    val SB_ACTION_INTERACTION = stringPreferencesKey("sb_action_interaction")
    val SB_ACTION_MUSIC_OFFTOPIC = stringPreferencesKey("sb_action_music_offtopic")
    val SB_ACTION_FILLER = stringPreferencesKey("sb_action_filler")
    val SB_ACTION_PREVIEW = stringPreferencesKey("sb_action_preview")
    val SB_ACTION_EXCLUSIVE_ACCESS = stringPreferencesKey("sb_action_exclusive_access")

    // SponsorBlock per-category color keys
    val SB_COLOR_SPONSOR = intPreferencesKey("sb_color_sponsor")
    val SB_COLOR_INTRO = intPreferencesKey("sb_color_intro")
    val SB_COLOR_OUTRO = intPreferencesKey("sb_color_outro")
    val SB_COLOR_SELFPROMO = intPreferencesKey("sb_color_selfpromo")
    val SB_COLOR_INTERACTION = intPreferencesKey("sb_color_interaction")
    val SB_COLOR_MUSIC_OFFTOPIC = intPreferencesKey("sb_color_music_offtopic")
    val SB_COLOR_FILLER = intPreferencesKey("sb_color_filler")
    val SB_COLOR_PREVIEW = intPreferencesKey("sb_color_preview")
    val SB_COLOR_EXCLUSIVE_ACCESS = intPreferencesKey("sb_color_exclusive_access")

    // SponsorBlock submit
    val SB_SUBMIT_ENABLED = booleanPreferencesKey("sb_submit_enabled")
    val SB_USER_ID = stringPreferencesKey("sb_user_id")

    // DeArrow
    val DEARROW_BADGE_ENABLED = booleanPreferencesKey("dearrow_badge_enabled")

    // Notification preferences
    val NOTIFICATIONS_ENABLED = booleanPreferencesKey("notifications_enabled")
    val NOTIF_NEW_VIDEOS_ENABLED = booleanPreferencesKey("notif_new_videos_enabled")
    val NOTIF_DOWNLOADS_ENABLED = booleanPreferencesKey("notif_downloads_enabled")
    val NOTIF_REMINDERS_ENABLED = booleanPreferencesKey("notif_reminders_enabled")
    val NOTIF_UPDATES_ENABLED = booleanPreferencesKey("notif_updates_enabled")
    val NOTIF_GENERAL_ENABLED = booleanPreferencesKey("notif_general_enabled")

    // Overlay Controls preferences
    val OVERLAY_CAST_ENABLED = booleanPreferencesKey("overlay_cast_enabled")
    val OVERLAY_CC_ENABLED = booleanPreferencesKey("overlay_cc_enabled")
    val OVERLAY_PIP_ENABLED = booleanPreferencesKey("overlay_pip_enabled")
    val OVERLAY_AUTOPLAY_ENABLED = booleanPreferencesKey("overlay_autoplay_enabled")
    val OVERLAY_SLEEPTIMER_ENABLED = booleanPreferencesKey("overlay_sleeptimer_enabled")
    val OVERLAY_LOCK_MODE_ENABLED = booleanPreferencesKey("overlay_lock_mode_enabled")
    val OVERLAY_SPEED_INDICATOR_ENABLED = booleanPreferencesKey("overlay_speed_indicator_enabled")
    val OVERLAY_COMMENTS_ENABLED = booleanPreferencesKey("overlay_comments_enabled")

    // Fullscreen Player
    val ADAPTIVE_PLAYER_SIZE_ENABLED = booleanPreferencesKey("adaptive_player_size_enabled")
    val PORTRAIT_SEEKBAR_PADDING_MODE = stringPreferencesKey("portrait_seekbar_padding_mode")
    val PORTRAIT_SEEKBAR_CUSTOM_PADDING_DP = intPreferencesKey("portrait_seekbar_custom_padding_dp")
    val FULLSCREEN_SEEKBAR_PADDING_MODE = stringPreferencesKey("fullscreen_seekbar_padding_mode")
    val FULLSCREEN_SEEKBAR_CUSTOM_PADDING_DP = intPreferencesKey("fullscreen_seekbar_custom_padding_dp")
    val SCRUB_PREVIEW_STYLE = stringPreferencesKey("scrub_preview_style")
    val FRAME_STEP_BUTTONS_ENABLED = booleanPreferencesKey("frame_step_buttons_enabled")

    // Mini Player Customizations
    val MINI_PLAYER_SCALE = floatPreferencesKey("mini_player_scale")
    val MINI_PLAYER_SHOW_SKIP_CONTROLS = booleanPreferencesKey("mini_player_show_skip_controls")
    val MINI_PLAYER_SHOW_NEXT_PREV_CONTROLS = booleanPreferencesKey("mini_player_show_next_prev_controls")
    val MINI_PLAYER_CONTINUE_WATCHING_ENABLED = booleanPreferencesKey("mini_player_continue_watching_enabled")
    val SHOW_RESTORED_MUSIC_MINI_PLAYER = booleanPreferencesKey("show_restored_music_mini_player")
    val OPEN_MUSIC_PLAYER_ON_PLAY = booleanPreferencesKey("open_music_player_on_play")

    // Audio focus during calls
    val PLAY_DURING_CALLS = booleanPreferencesKey("play_during_calls")

    // Subscriptions feed view mode
    val SUBS_FULL_WIDTH_VIEW = booleanPreferencesKey("subs_full_width_view")
    val SUBS_SORT_MODE = stringPreferencesKey("subs_sort_mode")
    val SUBS_SELECTED_GROUP = stringPreferencesKey("subs_selected_group")
    val SUBS_REFRESH_ON_STARTUP = booleanPreferencesKey("subs_refresh_on_startup")
    val SUBS_LAST_REFRESH_TIME = longPreferencesKey("subs_last_refresh_time")
    val SUBS_LAST_REFRESHED_COUNT = intPreferencesKey("subs_last_refreshed_count")
    val SUBS_SHOW_CHECKED_VIDEO_COUNT = booleanPreferencesKey("subs_show_checked_video_count")
    val SHOW_CHANNEL_GROUP_BADGES = booleanPreferencesKey("show_channel_group_badges")

    // Navigation tab preferences
    val NAV_TAB_ORDER = stringPreferencesKey("nav_tab_order")
    val DEFAULT_NAV_TAB_INDEX = intPreferencesKey("default_nav_tab_index")

    // Remember playback speed
    val REMEMBER_PLAYBACK_SPEED = booleanPreferencesKey("remember_playback_speed")

    // Subscription check interval
    val SUBSCRIPTION_CHECK_INTERVAL_MINUTES = intPreferencesKey("subscription_check_interval_minutes")

    // Custom playback speeds
    val CUSTOM_SPEEDS_ENABLED = booleanPreferencesKey("custom_speeds_enabled")
    val CUSTOM_SPEED_PRESETS = stringPreferencesKey("custom_speed_presets")
    val SPEED_SLIDER_ENABLED = booleanPreferencesKey("speed_slider_enabled")
    val LONG_PRESS_PLAYBACK_SPEED = floatPreferencesKey("long_press_playback_speed")

    // Content filtering
    val HIDE_WATCHED_VIDEOS = booleanPreferencesKey("hide_watched_videos")
    val HIDE_WATCHED_HOME_FEED = booleanPreferencesKey("hide_watched_home_feed")
    val HIDE_WATCHED_SUBSCRIPTIONS = booleanPreferencesKey("hide_watched_subscriptions")
    val WATCHED_THRESHOLD = stringPreferencesKey("watched_threshold")
    val DISABLE_SHORTS_PLAYER = booleanPreferencesKey("disable_shorts_player")
    val SHOW_SHORTS_PLAYER_PROMPT = booleanPreferencesKey("show_shorts_player_prompt")
    val SHARE_WITHOUT_TEXT = booleanPreferencesKey("share_without_text")
    val REMOVE_WATCHED_FROM_WATCH_LATER = booleanPreferencesKey("remove_watched_from_watch_later")

    val SHORTS_PIP_ENABLED = booleanPreferencesKey("shorts_pip_enabled")

    // Shorts background playback
    val SHORTS_BACKGROUND_PLAY = booleanPreferencesKey("shorts_background_play")

    // Shorts playback mode: "loop" (default), "auto_next", or "auto_interval"
    val SHORTS_PLAYBACK_MODE = stringPreferencesKey("shorts_playback_mode")
    val SHORTS_AUTO_SCROLL_SECONDS = intPreferencesKey("shorts_auto_scroll_seconds")
    val SHORTS_QUEUE_CONTINUE_INTO_FEED = booleanPreferencesKey("shorts_queue_continue_into_feed")

    // Cache size
    val MEDIA_CACHE_SIZE_MB = intPreferencesKey("media_cache_size_mb")

    // Explore screen quick region picker

    // App icon — stores the component suffix of the currently selected launcher icon
    val PLAYLIST_SORT_ORDER = stringPreferencesKey("playlist_sort_order")
    val PLAYLIST_SORT_ORDERS = stringSetPreferencesKey("playlist_sort_orders")

    // Video title display — max lines in the player info section (0 = no limit)
    val VIDEO_TITLE_MAX_LINES = intPreferencesKey("video_title_max_lines")

    // Screen-level view mode toggles
    val SEARCH_IS_GRID_MODE = booleanPreferencesKey("search_is_grid_mode")
    val CHANNEL_IS_GRID_VIEW = booleanPreferencesKey("channel_is_grid_view")
    val CATEGORIES_IS_LIST_VIEW = booleanPreferencesKey("categories_is_list_view")

    // Video card inline like/dislike action buttons
    val VIDEO_CARD_ACTIONS_ENABLED = booleanPreferencesKey("video_card_actions_enabled")

    // Video card mark-as-watched quick actions
    val VIDEO_CARD_MARK_WATCHED_ENABLED = booleanPreferencesKey("video_card_mark_watched_enabled")

    // Show app logo icon in home screen top bar
    val SHOW_APP_LOGO_ICON = booleanPreferencesKey("show_app_logo_icon")

    // Player comments preview
    val COMMENTS_ENABLED = booleanPreferencesKey("comments_enabled")
    val COMMENTS_PREVIEW_ENABLED = booleanPreferencesKey("comments_preview_enabled")

    val SUBSCRIPTION_SHOW_VIDEOS = booleanPreferencesKey("subscription_show_videos")
    val SUBSCRIPTION_SHOW_SHORTS = booleanPreferencesKey("subscription_show_shorts")
    val SUBSCRIPTION_SHOW_LIVE = booleanPreferencesKey("subscription_show_live")
    val SUBSCRIPTION_SHORTS_EXCLUDED_CHANNELS = stringSetPreferencesKey("subscription_shorts_excluded_channels")
    val UPCOMING_VIDEO_REMINDER_IDS = stringSetPreferencesKey("upcoming_video_reminder_ids")

    // Newest-first, newline-delimited so the list can be trimmed to a bounded size.
    val UNPLAYABLE_VIDEO_IDS = stringPreferencesKey("unplayable_video_ids")
    val HIDE_UNPLAYABLE_SUBSCRIPTIONS = booleanPreferencesKey("hide_unplayable_subscriptions")

    // Home subscription feed rotation cursor
    val HOME_SUBS_ROTATION_CURSOR = intPreferencesKey("home_subs_rotation_cursor")

    // Auto-backup settings
    val AUTO_BACKUP_FREQUENCY = stringPreferencesKey("auto_backup_frequency")
    val AUTO_BACKUP_FOLDER_URI = stringPreferencesKey("auto_backup_folder_uri")
    val AUTO_BACKUP_TYPE = stringPreferencesKey("auto_backup_type")

    // Return YouTube Dislikes
    val RYTD_ENABLED = booleanPreferencesKey("rytd_enabled")

    // Volume boost: opt-in, default off
    val ALLOW_VOLUME_BOOST = booleanPreferencesKey("allow_volume_boost")

    // Shorts playback speed: remembered across sessions
    val SHORTS_PLAYBACK_SPEED = floatPreferencesKey("shorts_playback_speed")

    // Date & time display
    val DATE_DISPLAY_MODE = stringPreferencesKey("date_display_mode")
    val DATE_FORMAT_STYLE = stringPreferencesKey("date_format_style")
    val DATE_MODE_LISTS = stringPreferencesKey("date_mode_lists")
    val DATE_MODE_WATCH = stringPreferencesKey("date_mode_watch")
    val DATE_MODE_DESCRIPTION = stringPreferencesKey("date_mode_description")
}
