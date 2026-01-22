package com.joaop.renda.mei.financeiro.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import com.joaop.renda.mei.financeiro.ui.viewmodel.SettingsViewModel

@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel,
    onBack: () -> Unit,
    onContact: () -> Unit
) {
    val proUnlocked by viewModel.proUnlocked.collectAsState()

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(text = "Configurações", style = MaterialTheme.typography.titleLarge)
                OutlinedButton(onClick = onBack) { Text(text = "Voltar") }
            }

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(text = "Pro", style = MaterialTheme.typography.labelLarge)
                    Text(text = if (proUnlocked) "Desbloqueado" else "Não desbloqueado")
                    Button(onClick = { /* Stub: compra será implementada depois */ }, enabled = false) {
                        Text(text = "Comprar Pro")
                    }
                    OutlinedButton(onClick = viewModel::restorePurchase, enabled = false) {
                        Text(text = "Restaurar compra")
                    }
                }
            }

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(text = "Privacidade", style = MaterialTheme.typography.labelLarge)
                    Text(text = "Nenhum dado sensível é coletado.")
                    OutlinedButton(onClick = { /* Definir link real posteriormente */ }, enabled = false) {
                        Text(text = "Política de Privacidade")
                    }
                }
            }

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(text = "Contato", style = MaterialTheme.typography.labelLarge)
                    Text(text = "Envie sugestões ou dúvidas por e-mail.")
                    Button(onClick = onContact) {
                        Text(text = "Falar com suporte")
                    }
                }
            }
        }
    }
}

