package com.joaop.renda.mei.financeiro.data.db.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.joaop.renda.mei.financeiro.domain.TransactionType
import java.time.LocalDate

@Entity(tableName = "transactions")
data class TransactionEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val type: TransactionType,
    val amountCents: Long,
    val date: LocalDate,
    val category: String?,
    val description: String?
)

