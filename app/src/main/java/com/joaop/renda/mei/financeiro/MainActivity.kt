package com.joaop.renda.mei.financeiro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.joaop.renda.mei.financeiro.ui.navigation.AppNavHost

class MainActivity : ComponentActivity() {
    private val appContainer by lazy { AppContainer(applicationContext) }
    private val viewModelFactory by lazy { AppViewModelFactory(appContainer) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface {
                    AppNavHost(viewModelFactory = viewModelFactory)
                }
            }
        }
    }
}

