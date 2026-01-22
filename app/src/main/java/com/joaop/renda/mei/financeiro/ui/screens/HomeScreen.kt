package com.joaop.renda.mei.financeiro.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.joaop.renda.mei.financeiro.ui.components.formatCurrency
import com.joaop.renda.mei.financeiro.ui.components.formatMonthYear
import com.joaop.renda.mei.financeiro.ui.viewmodel.HomeViewModel

@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    onAddIncome: () -> Unit,
    onAddExpense: () -> Unit,
    onViewTransactions: () -> Unit,
    onViewSummary: () -> Unit,
    onSettings: () -> Unit
) {
    val summary by viewModel.monthlySummary.collectAsState()
    val monthLabel = formatMonthYear(viewModel.currentMonth)

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(text = "Resumo de $monthLabel", style = MaterialTheme.typography.titleLarge)

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = "Ganhos", style = MaterialTheme.typography.labelLarge)
                    Text(text = formatCurrency(summary.totalIncomeCents), style = MaterialTheme.typography.titleLarge)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "Gastos", style = MaterialTheme.typography.labelLarge)
                    Text(text = formatCurrency(summary.totalExpenseCents), style = MaterialTheme.typography.titleLarge)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "Saldo", style = MaterialTheme.typography.labelLarge)
                    Text(text = formatCurrency(summary.balanceCents), style = MaterialTheme.typography.titleLarge)
                }
            }

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(modifier = Modifier.weight(1f), onClick = onAddIncome) {
                    Text(text = "Adicionar ganho")
                }
                Button(modifier = Modifier.weight(1f), onClick = onAddExpense) {
                    Text(text = "Adicionar gasto")
                }
            }

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedButton(modifier = Modifier.weight(1f), onClick = onViewTransactions) {
                    Text(text = "Ver lançamentos")
                }
                OutlinedButton(modifier = Modifier.weight(1f), onClick = onViewSummary) {
                    Text(text = "Resumo mensal")
                }
            }

            OutlinedButton(onClick = onSettings) {
                Text(text = "Configurações")
            }
        }
    }
}

