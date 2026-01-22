package com.joaop.renda.mei.financeiro.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.joaop.renda.mei.financeiro.domain.MonthlySummary
import com.joaop.renda.mei.financeiro.domain.usecase.GetMonthlySummaryUseCase
import java.time.YearMonth
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class HomeViewModel(
    private val getMonthlySummaryUseCase: GetMonthlySummaryUseCase
) : ViewModel() {
    val currentMonth: YearMonth = YearMonth.now()

    val monthlySummary: StateFlow<MonthlySummary> = getMonthlySummaryUseCase(
        currentMonth.year,
        currentMonth.monthValue
    ).stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        MonthlySummary(0L, 0L, 0L)
    )
}

