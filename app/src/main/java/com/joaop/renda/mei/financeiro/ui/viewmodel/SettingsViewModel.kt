package com.joaop.renda.mei.financeiro.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.joaop.renda.mei.financeiro.data.repository.SettingsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(
    private val settingsRepository: SettingsRepository
) : ViewModel() {
    val proUnlocked: StateFlow<Boolean> = settingsRepository.proUnlocked
        .stateIn(viewModelScope, SharingStarted.Eagerly, false)

    fun restorePurchase() {
        viewModelScope.launch {
            settingsRepository.setProUnlocked(false)
        }
    }
}

