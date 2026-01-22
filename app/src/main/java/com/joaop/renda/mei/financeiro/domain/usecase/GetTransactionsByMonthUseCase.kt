package com.joaop.renda.mei.financeiro.domain.usecase

import com.joaop.renda.mei.financeiro.data.db.entities.TransactionEntity
import com.joaop.renda.mei.financeiro.data.repository.TransactionRepository
import kotlinx.coroutines.flow.Flow

class GetTransactionsByMonthUseCase(
    private val repository: TransactionRepository
) {
    operator fun invoke(year: Int, month: Int): Flow<List<TransactionEntity>> {
        return repository.observeByMonth(year, month)
    }
}

