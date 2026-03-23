package com.clara.ciclo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.clara.ciclo.core.ui.theme.CicloTheme
import com.clara.ciclo.presentation.navigation.NavGraph
import dagger.hilt.android.AndroidEntryPoint

/**
 * Main entry point of the application.
 * Uses edge-to-edge display and Compose for UI.
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CicloTheme {
                NavGraph()
            }
        }
    }
}
