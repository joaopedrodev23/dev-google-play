package com.joaop.renda.mei.financeiro.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.joaop.renda.mei.financeiro.ui.viewmodel.OnboardingViewModel

@Composable
fun OnboardingScreen(
    viewModel: OnboardingViewModel,
    onContinue: () -> Unit
) {
    val completed by viewModel.onboardingCompleted.collectAsState()

    LaunchedEffect(completed) {
        if (completed) {
            onContinue()
        }
    }

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Controle Financeiro Simples para MEI",
                style = MaterialTheme.typography.headlineSmall
            )
            Text(
                text = "Tudo funciona offline e nenhum dado sensível é coletado.",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 8.dp)
            )
            Text(
                text = "Ideal para MEI e autônomos brasileiros que precisam de simplicidade.",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 8.dp)
            )

            Button(
                onClick = {
                    viewModel.completeOnboarding()
                    onContinue()
                },
                modifier = Modifier.padding(top = 24.dp)
            ) {
                Text(text = "Começar")
            }
        }
    }
}

