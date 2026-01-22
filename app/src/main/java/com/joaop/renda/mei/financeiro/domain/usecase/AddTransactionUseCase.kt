package com.joaop.renda.mei.financeiro.domain.usecase

import com.joaop.renda.mei.financeiro.data.db.entities.TransactionEntity
import com.joaop.renda.mei.financeiro.data.repository.TransactionRepository

class AddTransactionUseCase(
    private val repository: TransactionRepository
) {
    suspend operator fun invoke(transaction: TransactionEntity): Long {
        return repository.upsert(transaction)
    }
}

