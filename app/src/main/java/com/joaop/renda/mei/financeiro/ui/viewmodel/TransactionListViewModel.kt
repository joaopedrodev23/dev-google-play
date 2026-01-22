package com.joaop.renda.mei.financeiro.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.joaop.renda.mei.financeiro.data.db.entities.TransactionEntity
import com.joaop.renda.mei.financeiro.domain.usecase.GetTransactionsByMonthUseCase
import java.time.YearMonth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn

class TransactionListViewModel(
    private val getTransactionsByMonthUseCase: GetTransactionsByMonthUseCase
) : ViewModel() {
    private val selectedMonth = MutableStateFlow(YearMonth.now())

    val month: StateFlow<YearMonth> = selectedMonth.asStateFlow()

    val transactions: StateFlow<List<TransactionEntity>> = selectedMonth
        .flatMapLatest { yearMonth ->
            getTransactionsByMonthUseCase(yearMonth.year, yearMonth.monthValue)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun previousMonth() {
        selectedMonth.value = selectedMonth.value.minusMonths(1)
    }

    fun nextMonth() {
        selectedMonth.value = selectedMonth.value.plusMonths(1)
    }
}

