package com.joaop.renda.mei.financeiro.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.joaop.renda.mei.financeiro.domain.MonthlySummary
import com.joaop.renda.mei.financeiro.domain.usecase.GetMonthlySummaryUseCase
import java.time.YearMonth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn

class MonthlySummaryViewModel(
    private val getMonthlySummaryUseCase: GetMonthlySummaryUseCase
) : ViewModel() {
    private val selectedMonth = MutableStateFlow(YearMonth.now())

    val month: StateFlow<YearMonth> = selectedMonth.asStateFlow()

    val summary: StateFlow<MonthlySummary> = selectedMonth
        .flatMapLatest { yearMonth ->
            getMonthlySummaryUseCase(yearMonth.year, yearMonth.monthValue)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), MonthlySummary(0L, 0L, 0L))

    fun previousMonth() {
        selectedMonth.value = selectedMonth.value.minusMonths(1)
    }

    fun nextMonth() {
        selectedMonth.value = selectedMonth.value.plusMonths(1)
    }
}

