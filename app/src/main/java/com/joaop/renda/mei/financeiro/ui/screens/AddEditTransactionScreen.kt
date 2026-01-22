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
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.joaop.renda.mei.financeiro.domain.TransactionType
import com.joaop.renda.mei.financeiro.ui.viewmodel.AddEditTransactionViewModel

@Composable
fun AddEditTransactionScreen(
    viewModel: AddEditTransactionViewModel,
    onBack: () -> Unit,
    onSaved: () -> Unit
) {
    val state by viewModel.uiState.collectAsState()
    val categories by viewModel.categories.collectAsState()
    val focusManager = LocalFocusManager.current

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(
                    text = if (state.id == null) "Novo lançamento" else "Editar lançamento",
                    style = MaterialTheme.typography.titleLarge
                )
                OutlinedButton(onClick = onBack) {
                    Text(text = "Voltar")
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                TextButton(onClick = { viewModel.updateType(TransactionType.INCOME) }) {
                    Text(text = if (state.type == TransactionType.INCOME) "Ganho ?" else "Ganho")
                }
                TextButton(onClick = { viewModel.updateType(TransactionType.EXPENSE) }) {
                    Text(text = if (state.type == TransactionType.EXPENSE) "Gasto ?" else "Gasto")
                }
            }

            OutlinedTextField(
                value = state.amountText,
                onValueChange = viewModel::updateAmount,
                label = { Text("Valor (R$)") },
                placeholder = { Text("Ex: 120,50") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            OutlinedTextField(
                value = state.dateText,
                onValueChange = viewModel::updateDate,
                label = { Text("Data (AAAA-MM-DD)") },
                placeholder = { Text("2026-01-22") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Ascii)
            )

            if (state.type == TransactionType.EXPENSE) {
                CategoryDropdown(
                    categories = categories,
                    selected = state.category,
                    onSelect = viewModel::updateCategory
                )
            }

            OutlinedTextField(
                value = state.description,
                onValueChange = viewModel::updateDescription,
                label = { Text("Descrição (opcional)") },
                modifier = Modifier.fillMaxWidth()
            )

            if (state.errorMessage != null) {
                Text(text = state.errorMessage ?: "", color = MaterialTheme.colorScheme.error)
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    focusManager.clearFocus()
                    viewModel.save(onSaved)
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = !state.isSaving
            ) {
                Text(text = if (state.id == null) "Salvar" else "Atualizar")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CategoryDropdown(
    categories: List<String>,
    selected: String,
    onSelect: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val textFieldValue = if (selected.isBlank()) "Selecione uma categoria" else selected

    ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = it }) {
        OutlinedTextField(
            value = textFieldValue,
            onValueChange = {},
            label = { Text("Categoria") },
            readOnly = true,
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor()
        )

        ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            categories.forEach { category ->
                DropdownMenuItem(
                    text = { Text(text = category) },
                    onClick = {
                        onSelect(category)
                        expanded = false
                    }
                )
            }
            if (categories.isEmpty()) {
                DropdownMenuItem(
                    text = { Text(text = "Nenhuma categoria disponível") },
                    onClick = { expanded = false }
                )
            }
        }
    }
}

