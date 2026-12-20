package io.github.aedev.flow.data.local

import androidx.datastore.preferences.core.*

/**
 * Preferences that never leave the device in a backup: the proxy password, and SponsorBlock's
 * submission id, which is a private identity for the user's votes and segments.
 */
private val BackupExcludedKeys = setOf("proxy_password", "sb_user_id")

internal fun Preferences.toPlayerBackup(): SettingsBackup {
    val strings = mutableMapOf<String, String>()
    val booleans = mutableMapOf<String, Boolean>()
    val ints = mutableMapOf<String, Int>()
    val floats = mutableMapOf<String, Float>()
    val longs = mutableMapOf<String, Long>()

    asMap().forEach { (key, value) ->
        if (key.name in BackupExcludedKeys) return@forEach
        when (value) {
            is String -> strings[key.name] = value
            is Boolean -> booleans[key.name] = value
            is Int -> ints[key.name] = value
            is Float -> floats[key.name] = value
            is Long -> longs[key.name] = value
        }
    }
    return SettingsBackup(strings, booleans, ints, floats, longs)
}

internal fun MutablePreferences.applyPlayerBackup(backup: SettingsBackup) {
    backup.strings.forEach { (k, v) ->
        if (k !in BackupExcludedKeys) {
            this[stringPreferencesKey(k)] = v
        }
    }
    backup.booleans.forEach { (k, v) -> this[booleanPreferencesKey(k)] = v }
    backup.ints.forEach { (k, v) -> this[intPreferencesKey(k)] = v }
    backup.floats.forEach { (k, v) -> this[floatPreferencesKey(k)] = v }
    backup.longs.forEach { (k, v) -> this[longPreferencesKey(k)] = v }
}
