package com.joaop.renda.mei.financeiro.data.repository

import com.joaop.renda.mei.financeiro.data.db.entities.CategoryEntity

object DefaultCategories {
    private val names = listOf(
        "Alimentação",
        "Transporte",
        "Casa",
        "Saúde",
        "Lazer",
        "Educação",
        "Trabalho",
        "Outros"
    )

    fun asEntities(): List<CategoryEntity> {
        return names.map { name ->
            CategoryEntity(name = name, isDefault = true)
        }
    }
}

