package com.joaop.renda.mei.financeiro

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.joaop.renda.mei.financeiro.ui.viewmodel.AddEditTransactionViewModel
import com.joaop.renda.mei.financeiro.ui.viewmodel.HomeViewModel
import com.joaop.renda.mei.financeiro.ui.viewmodel.MonthlySummaryViewModel
import com.joaop.renda.mei.financeiro.ui.viewmodel.OnboardingViewModel
import com.joaop.renda.mei.financeiro.ui.viewmodel.SettingsViewModel
import com.joaop.renda.mei.financeiro.ui.viewmodel.TransactionListViewModel

class AppViewModelFactory(
    private val container: AppContainer
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(OnboardingViewModel::class.java) -> {
                OnboardingViewModel(container.settingsRepository)
            }
            modelClass.isAssignableFrom(HomeViewModel::class.java) -> {
                HomeViewModel(container.getMonthlySummaryUseCase)
            }
            modelClass.isAssignableFrom(TransactionListViewModel::class.java) -> {
                TransactionListViewModel(container.getTransactionsByMonthUseCase)
            }
            modelClass.isAssignableFrom(AddEditTransactionViewModel::class.java) -> {
                AddEditTransactionViewModel(
                    container.addTransactionUseCase,
                    container.transactionRepository,
                    container.categoryRepository
                )
            }
            modelClass.isAssignableFrom(MonthlySummaryViewModel::class.java) -> {
                MonthlySummaryViewModel(container.getMonthlySummaryUseCase)
            }
            modelClass.isAssignableFrom(SettingsViewModel::class.java) -> {
                SettingsViewModel(container.settingsRepository)
            }
            else -> throw IllegalArgumentException("Unknown ViewModel: ${modelClass.name}")
        } as T
    }
}

