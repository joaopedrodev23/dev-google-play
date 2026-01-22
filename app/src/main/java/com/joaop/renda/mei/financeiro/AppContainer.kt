package com.joaop.renda.mei.financeiro

import android.content.Context
import com.joaop.renda.mei.financeiro.data.db.AppDatabase
import com.joaop.renda.mei.financeiro.data.preferences.UserPreferencesDataStore
import com.joaop.renda.mei.financeiro.data.repository.CategoryRepository
import com.joaop.renda.mei.financeiro.data.repository.SettingsRepository
import com.joaop.renda.mei.financeiro.data.repository.TransactionRepository
import com.joaop.renda.mei.financeiro.domain.usecase.AddTransactionUseCase
import com.joaop.renda.mei.financeiro.domain.usecase.GetMonthlySummaryUseCase
import com.joaop.renda.mei.financeiro.domain.usecase.GetTransactionsByMonthUseCase

class AppContainer(context: Context) {
    private val database = AppDatabase.getInstance(context)

    val transactionRepository = TransactionRepository(database.transactionDao())
    val categoryRepository = CategoryRepository(database.categoryDao())
    val settingsRepository = SettingsRepository(UserPreferencesDataStore(context))

    val addTransactionUseCase = AddTransactionUseCase(transactionRepository)
    val getTransactionsByMonthUseCase = GetTransactionsByMonthUseCase(transactionRepository)
    val getMonthlySummaryUseCase = GetMonthlySummaryUseCase(transactionRepository)
}

