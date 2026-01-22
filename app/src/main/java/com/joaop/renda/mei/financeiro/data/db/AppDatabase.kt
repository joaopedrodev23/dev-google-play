package com.joaop.renda.mei.financeiro.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.joaop.renda.mei.financeiro.data.dao.CategoryDao
import com.joaop.renda.mei.financeiro.data.dao.TransactionDao
import com.joaop.renda.mei.financeiro.data.db.entities.CategoryEntity
import com.joaop.renda.mei.financeiro.data.db.entities.TransactionEntity

@Database(
    entities = [
        TransactionEntity::class,
        CategoryEntity::class
    ],
    version = 1
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun transactionDao(): TransactionDao
    abstract fun categoryDao(): CategoryDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "controle_financeiro.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}

