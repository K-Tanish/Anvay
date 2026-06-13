package com.example.anvay.data.prefs

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

// ─────────────────────────────────────────────────────────────
//  UserPreferences — DataStore-backed user profile & settings
// ─────────────────────────────────────────────────────────────

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "anvay_prefs")

@Singleton
class UserPreferences @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val dataStore = context.dataStore

    companion object {
        val KEY_HAS_ONBOARDED  = booleanPreferencesKey("has_onboarded")
        val KEY_USER_NAME      = stringPreferencesKey("user_name")
        val KEY_MEMBER_SINCE   = longPreferencesKey("member_since")   // epoch ms
    }

    // ── Reads ──────────────────────────────────────────────────

    val hasOnboarded: Flow<Boolean> = dataStore.data
        .catch { e -> if (e is IOException) emit(emptyPreferences()) else throw e }
        .map { prefs -> prefs[KEY_HAS_ONBOARDED] ?: false }

    val userName: Flow<String> = dataStore.data
        .catch { e -> if (e is IOException) emit(emptyPreferences()) else throw e }
        .map { prefs -> prefs[KEY_USER_NAME] ?: "" }

    val memberSince: Flow<Long> = dataStore.data
        .catch { e -> if (e is IOException) emit(emptyPreferences()) else throw e }
        .map { prefs -> prefs[KEY_MEMBER_SINCE] ?: System.currentTimeMillis() }

    // ── Writes ─────────────────────────────────────────────────

    suspend fun completeOnboarding(name: String) {
        dataStore.edit { prefs ->
            prefs[KEY_HAS_ONBOARDED] = true
            prefs[KEY_USER_NAME]     = name
            if (prefs[KEY_MEMBER_SINCE] == null) {
                prefs[KEY_MEMBER_SINCE] = System.currentTimeMillis()
            }
        }
    }

    suspend fun updateUserName(name: String) {
        dataStore.edit { prefs ->
            prefs[KEY_USER_NAME] = name
        }
    }

    /** Called from Privacy & data → Delete all — resets onboarding flag */
    suspend fun clearAll() {
        dataStore.edit { it.clear() }
    }
}
