package com.joaop.renda.mei.financeiro.data.repository

import com.joaop.renda.mei.financeiro.data.dao.TransactionDao
import com.joaop.renda.mei.financeiro.data.db.entities.TransactionEntity
import com.joaop.renda.mei.financeiro.domain.TransactionType
import java.util.Locale
import kotlinx.coroutines.flow.Flow

class TransactionRepository(
    private val dao: TransactionDao
) {
    fun observeAll(): Flow<List<TransactionEntity>> = dao.observeAll()

    fun observeByMonth(year: Int, month: Int): Flow<List<TransactionEntity>> {
        return dao.observeByMonth(yearMonth(year, month))
    }

    fun observeTotalByType(year: Int, month: Int, type: TransactionType): Flow<Long> {
        return dao.observeTotalByType(yearMonth(year, month), type)
    }

    suspend fun getById(id: Long): TransactionEntity? = dao.getById(id)

    suspend fun upsert(transaction: TransactionEntity): Long = dao.upsert(transaction)

    suspend fun update(transaction: TransactionEntity) = dao.update(transaction)

    suspend fun delete(transaction: TransactionEntity) = dao.delete(transaction)

    private fun yearMonth(year: Int, month: Int): String {
        val safeMonth = month.coerceIn(1, 12)
        return String.format(Locale.US, "%04d-%02d", year, safeMonth)
    }
}

