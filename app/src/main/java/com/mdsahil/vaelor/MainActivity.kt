package com.mdsahil.vaelor

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mdsahil.vaelor.ui.HomeScreen
import com.mdsahil.vaelor.ui.LoginScreen
import com.mdsahil.vaelor.ui.theme.VaelorTheme
import com.mdsahil.vaelor.viewmodel.LoginViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VaelorTheme {
                val loginViewModel: LoginViewModel = viewModel()
                val uiState by loginViewModel.uiState.collectAsState()

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    if (uiState.isLoginSuccess) {
                        HomeScreen(
                            email = uiState.email,
                            onLogoutClick = loginViewModel::onLogout,
                            modifier = Modifier.padding(innerPadding)
                        )
                    } else {
                        LoginScreen(
                            uiState = uiState,
                            onEmailChange = loginViewModel::onEmailChange,
                            onPasswordChange = loginViewModel::onPasswordChange,
                            onTogglePasswordVisibility = loginViewModel::onTogglePasswordVisibility,
                            onLoginClick = loginViewModel::onLoginClick,
                            modifier = Modifier.padding(innerPadding)
                        )
                    }
                }
            }
        }
    }
}