package com.joaop.renda.mei.financeiro.domain.usecase

import com.joaop.renda.mei.financeiro.data.repository.TransactionRepository
import com.joaop.renda.mei.financeiro.domain.MonthlySummary
import com.joaop.renda.mei.financeiro.domain.TransactionType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine

class GetMonthlySummaryUseCase(
    private val repository: TransactionRepository
) {
    operator fun invoke(year: Int, month: Int): Flow<MonthlySummary> {
        val incomes = repository.observeTotalByType(year, month, TransactionType.INCOME)
        val expenses = repository.observeTotalByType(year, month, TransactionType.EXPENSE)

        return combine(incomes, expenses) { totalIncome, totalExpense ->
            MonthlySummary(
                totalIncomeCents = totalIncome,
                totalExpenseCents = totalExpense,
                balanceCents = totalIncome - totalExpense
            )
        }
    }
}

