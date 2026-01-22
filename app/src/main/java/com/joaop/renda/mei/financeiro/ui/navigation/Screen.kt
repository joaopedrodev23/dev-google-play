package com.joaop.renda.mei.financeiro.ui.navigation

import com.joaop.renda.mei.financeiro.domain.TransactionType

sealed class Screen(val route: String) {
    data object Onboarding : Screen("onboarding")
    data object Home : Screen("home")
    data object Transactions : Screen("transactions")
    data object AddEdit : Screen("add_edit?transactionId={transactionId}&type={type}") {
        fun createRoute(transactionId: Long = -1L, type: TransactionType = TransactionType.INCOME): String {
            return "add_edit?transactionId=$transactionId&type=${type.name}"
        }
    }
    data object Summary : Screen("summary")
    data object Settings : Screen("settings")
}

