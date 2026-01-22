package com.joaop.renda.mei.financeiro.data.repository

import com.joaop.renda.mei.financeiro.data.preferences.UserPreferencesDataStore
import kotlinx.coroutines.flow.Flow

class SettingsRepository(
    private val preferences: UserPreferencesDataStore
) {
    val onboardingCompleted: Flow<Boolean> = preferences.onboardingCompleted
    val proUnlocked: Flow<Boolean> = preferences.proUnlocked

    suspend fun setOnboardingCompleted(value: Boolean) {
        preferences.setOnboardingCompleted(value)
    }

    suspend fun setProUnlocked(value: Boolean) {
        preferences.setProUnlocked(value)
    }
}

