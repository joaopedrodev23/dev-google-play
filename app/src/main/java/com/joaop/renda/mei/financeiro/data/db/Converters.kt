package com.joaop.renda.mei.financeiro.data.db

import androidx.room.TypeConverter
import com.joaop.renda.mei.financeiro.domain.TransactionType
import java.time.LocalDate

class Converters {
    @TypeConverter
    fun fromLocalDate(date: LocalDate?): String? = date?.toString()

    @TypeConverter
    fun toLocalDate(value: String?): LocalDate? = value?.let { LocalDate.parse(it) }

    @TypeConverter
    fun fromType(type: TransactionType?): String? = type?.name

    @TypeConverter
    fun toType(value: String?): TransactionType? = value?.let { TransactionType.valueOf(it) }
}

