package com.joaop.renda.mei.financeiro.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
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
import com.joaop.renda.mei.financeiro.data.db.entities.TransactionEntity
import com.joaop.renda.mei.financeiro.domain.TransactionType
import com.joaop.renda.mei.financeiro.ui.components.formatCurrency
import com.joaop.renda.mei.financeiro.ui.components.formatMonthYear
import com.joaop.renda.mei.financeiro.ui.viewmodel.TransactionListViewModel

@Composable
fun TransactionListScreen(
    viewModel: TransactionListViewModel,
    onBack: () -> Unit,
    onAdd: () -> Unit,
    onEdit: (Long) -> Unit
) {
    val month by viewModel.month.collectAsState()
    val transactions by viewModel.transactions.collectAsState()

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(text = "Lançamentos", style = MaterialTheme.typography.titleLarge)
                OutlinedButton(onClick = onBack) {
                    Text(text = "Voltar")
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(onClick = viewModel::previousMonth) {
                    Text(text = "<")
                }
                Text(text = formatMonthYear(month), style = MaterialTheme.typography.titleMedium)
                IconButton(onClick = viewModel::nextMonth) {
                    Text(text = ">")
                }
            }

            Button(onClick = onAdd, modifier = Modifier.padding(top = 16.dp)) {
                Text(text = "Adicionar lançamento")
            }

            Spacer(modifier = Modifier.height(12.dp))

            if (transactions.isEmpty()) {
                Text(text = "Nenhum lançamento neste mês.")
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(transactions, key = { it.id }) { item ->
                        TransactionRow(item = item, onClick = { onEdit(item.id) })
                    }
                }
            }
        }
    }
}

@Composable
private fun TransactionRow(item: TransactionEntity, onClick: () -> Unit) {
    val label = if (item.type == TransactionType.INCOME) "Ganho" else "Gasto"

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(text = label, style = MaterialTheme.typography.labelLarge)
                Text(text = formatCurrency(item.amountCents), style = MaterialTheme.typography.titleMedium)
            }
            Text(text = item.date.toString(), style = MaterialTheme.typography.bodySmall)
            if (!item.description.isNullOrBlank()) {
                Text(text = item.description ?: "", style = MaterialTheme.typography.bodyMedium)
            }
            if (!item.category.isNullOrBlank()) {
                Text(text = "Categoria: ${item.category}", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

