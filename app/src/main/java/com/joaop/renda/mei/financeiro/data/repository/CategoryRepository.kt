package com.joaop.renda.mei.financeiro.data.repository

import com.joaop.renda.mei.financeiro.data.dao.CategoryDao
import com.joaop.renda.mei.financeiro.data.db.entities.CategoryEntity
import kotlinx.coroutines.flow.Flow

class CategoryRepository(
    private val dao: CategoryDao
) {
    fun observeAll(): Flow<List<CategoryEntity>> = dao.observeAll()

    suspend fun insert(category: CategoryEntity): Long = dao.insert(category)

    suspend fun insertDefaultsIfEmpty() {
        if (dao.count() == 0) {
            dao.insertAll(DefaultCategories.asEntities())
        }
    }

    suspend fun delete(category: CategoryEntity) = dao.delete(category)
}

