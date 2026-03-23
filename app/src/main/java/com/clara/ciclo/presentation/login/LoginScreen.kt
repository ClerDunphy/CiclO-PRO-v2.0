package com.clara.ciclo.presentation.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.clara.ciclo.presentation.components.CommonButton
import com.clara.ciclo.presentation.components.LoadingView

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    viewModel: LoginViewModel = hiltViewModel()
) {
    // ViewModel observer
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(uiState.isLoggedIn) {
        if (uiState.isLoggedIn) {
            onLoginSuccess() // Navigates o execute action when user starts session
        }
    }

    LoginScreenContent(
        uiState = uiState,
        onLoginClick = { viewModel.onLoginWithGoogle() },
        onDismissError = { viewModel.dismissError() }
    )
}

@Composable
fun LoginScreenContent(
    uiState: LoginUiState, // Screen state
    onLoginClick: () -> Unit, // Action when "Sign it with Google"
    onDismissError: () -> Unit // Cleans errors when showed
) {
    val snackbarHostState = remember { SnackbarHostState() } // It remains when recomposition

    LaunchedEffect(uiState.errorMessage) {
        uiState.errorMessage?.let { message ->
            snackbarHostState.showSnackbar(message)
            onDismissError()
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        if (uiState.isLoading) { // Shows loading indicator
            LoadingView(
                modifier = Modifier
                    .fillMaxSize()
                    .testTag("login_loading")
            )
        } else {
            Column( // Normal contents without loading
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(24.dp)
                    .testTag("login_screen"),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "CiclO",
                    style = MaterialTheme.typography.displayLarge,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.testTag("login_title")
                )

                Spacer(modifier = Modifier.height(48.dp))

                CommonButton(
                    text = "Sign in with Google",
                    onClick = onLoginClick,
                    modifier = Modifier.testTag("login_google_button")
                )
            }
        }
    }
}
