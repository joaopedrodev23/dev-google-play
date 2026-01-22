package com.joaop.renda.mei.financeiro.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.IconButton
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
import com.joaop.renda.mei.financeiro.ui.viewmodel.MonthlySummaryViewModel

@Composable
fun MonthlySummaryScreen(
    viewModel: MonthlySummaryViewModel,
    onBack: () -> Unit
) {
    val month by viewModel.month.collectAsState()
    val summary by viewModel.summary.collectAsState()

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(text = "Resumo mensal", style = MaterialTheme.typography.titleLarge)
                OutlinedButton(onClick = onBack) { Text(text = "Voltar") }
            }

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                IconButton(onClick = viewModel::previousMonth) {
                    Text(text = "<")
                }
                Text(text = formatMonthYear(month), style = MaterialTheme.typography.titleMedium)
                IconButton(onClick = viewModel::nextMonth) {
                    Text(text = ">")
                }
            }

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(text = "Ganhos", style = MaterialTheme.typography.labelLarge)
                    Text(text = formatCurrency(summary.totalIncomeCents), style = MaterialTheme.typography.titleLarge)
                    Text(text = "Gastos", style = MaterialTheme.typography.labelLarge)
                    Text(text = formatCurrency(summary.totalExpenseCents), style = MaterialTheme.typography.titleLarge)
                    Text(text = "Saldo", style = MaterialTheme.typography.labelLarge)
                    Text(text = formatCurrency(summary.balanceCents), style = MaterialTheme.typography.titleLarge)
                }
            }
        }
    }
}

