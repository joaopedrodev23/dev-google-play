package com.joaop.renda.mei.financeiro.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.joaop.renda.mei.financeiro.domain.TransactionType
import com.joaop.renda.mei.financeiro.ui.screens.AddEditTransactionScreen
import com.joaop.renda.mei.financeiro.ui.screens.HomeScreen
import com.joaop.renda.mei.financeiro.ui.screens.MonthlySummaryScreen
import com.joaop.renda.mei.financeiro.ui.screens.OnboardingScreen
import com.joaop.renda.mei.financeiro.ui.screens.SettingsScreen
import com.joaop.renda.mei.financeiro.ui.screens.TransactionListScreen
import com.joaop.renda.mei.financeiro.ui.viewmodel.AddEditTransactionViewModel
import com.joaop.renda.mei.financeiro.ui.viewmodel.HomeViewModel
import com.joaop.renda.mei.financeiro.ui.viewmodel.MonthlySummaryViewModel
import com.joaop.renda.mei.financeiro.ui.viewmodel.OnboardingViewModel
import com.joaop.renda.mei.financeiro.ui.viewmodel.SettingsViewModel
import com.joaop.renda.mei.financeiro.ui.viewmodel.TransactionListViewModel

@Composable
fun AppNavHost(
    viewModelFactory: ViewModelProvider.Factory,
    startDestination: String = Screen.Onboarding.route
) {
    val navController = rememberNavController()
    val context = LocalContext.current

    NavHost(navController = navController, startDestination = startDestination) {
        composable(Screen.Onboarding.route) {
            val viewModel: OnboardingViewModel = viewModel(factory = viewModelFactory)
            OnboardingScreen(
                viewModel = viewModel,
                onContinue = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Onboarding.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Home.route) {
            val viewModel: HomeViewModel = viewModel(factory = viewModelFactory)
            HomeScreen(
                viewModel = viewModel,
                onAddIncome = { navController.navigate(Screen.AddEdit.createRoute(type = TransactionType.INCOME)) },
                onAddExpense = { navController.navigate(Screen.AddEdit.createRoute(type = TransactionType.EXPENSE)) },
                onViewTransactions = { navController.navigate(Screen.Transactions.route) },
                onViewSummary = { navController.navigate(Screen.Summary.route) },
                onSettings = { navController.navigate(Screen.Settings.route) }
            )
        }

        composable(Screen.Transactions.route) {
            val viewModel: TransactionListViewModel = viewModel(factory = viewModelFactory)
            TransactionListScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
                onAdd = { navController.navigate(Screen.AddEdit.createRoute()) },
                onEdit = { id -> navController.navigate(Screen.AddEdit.createRoute(transactionId = id)) }
            )
        }

        composable(
            route = Screen.AddEdit.route,
            arguments = listOf(
                navArgument("transactionId") {
                    type = NavType.LongType
                    defaultValue = -1L
                },
                navArgument("type") {
                    type = NavType.StringType
                    defaultValue = TransactionType.INCOME.name
                }
            )
        ) { backStackEntry ->
            val viewModel: AddEditTransactionViewModel = viewModel(factory = viewModelFactory)
            val transactionId = backStackEntry.arguments?.getLong("transactionId") ?: -1L
            val typeName = backStackEntry.arguments?.getString("type") ?: TransactionType.INCOME.name
            val initialType = runCatching { TransactionType.valueOf(typeName) }
                .getOrDefault(TransactionType.INCOME)

            LaunchedEffect(transactionId, typeName) {
                viewModel.initialize(transactionId, initialType)
            }

            AddEditTransactionScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
                onSaved = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Summary.route) {
            val viewModel: MonthlySummaryViewModel = viewModel(factory = viewModelFactory)
            MonthlySummaryScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Settings.route) {
            val viewModel: SettingsViewModel = viewModel(factory = viewModelFactory)
            SettingsScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
                onContact = {
                    val intent = android.content.Intent(android.content.Intent.ACTION_SENDTO).apply {
                        data = android.net.Uri.parse("mailto:contato@exemplo.com")
                        putExtra(android.content.Intent.EXTRA_SUBJECT, "Contato - Controle Financeiro MEI")
                    }
                    context.startActivity(intent)
                }
            )
        }
    }
}

