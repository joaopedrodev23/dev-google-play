package com.joaop.renda.mei.financeiro.data.preferences

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.preferencesDataStore
import java.io.IOException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

private val Context.userPreferencesDataStore by preferencesDataStore(
    name = "user_preferences"
)

class UserPreferencesDataStore(context: Context) {
    private val dataStore = context.userPreferencesDataStore

    private object Keys {
        val ONBOARDING_COMPLETED = booleanPreferencesKey("onboarding_completed")
        val PRO_UNLOCKED = booleanPreferencesKey("pro_unlocked")
    }

    private val preferencesFlow: Flow<Preferences> = dataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }

    val onboardingCompleted: Flow<Boolean> = preferencesFlow
        .map { prefs -> prefs[Keys.ONBOARDING_COMPLETED] ?: false }

    val proUnlocked: Flow<Boolean> = preferencesFlow
        .map { prefs -> prefs[Keys.PRO_UNLOCKED] ?: false }

    suspend fun setOnboardingCompleted(value: Boolean) {
        dataStore.edit { prefs ->
            prefs[Keys.ONBOARDING_COMPLETED] = value
        }
    }

    suspend fun setProUnlocked(value: Boolean) {
        dataStore.edit { prefs ->
            prefs[Keys.PRO_UNLOCKED] = value
        }
    }
}

