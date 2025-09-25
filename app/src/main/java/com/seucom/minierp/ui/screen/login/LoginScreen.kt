package com.seucom.minierp.ui.screen.login

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.seucom.minierp.ui.components.DefaultLoading
import org.koin.androidx.compose.koinViewModel

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    modifier: Modifier = Modifier,
    loginViewModel: LoginViewModel = koinViewModel()
) {
    val context = LocalContext.current

    var username by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }

    val isLoading by loginViewModel.isLoading.collectAsStateWithLifecycle()

    if (isLoading) {
        DefaultLoading()
    }

    if (!isLoading) {
        LoginScreenContent(
            username = username,
            password = password,
            isLoading = isLoading,
            onUsernameChange = { username = it },
            onPasswordChange = { password = it },
            onSubmit = {
                loginViewModel.login(username, password, onSuccess = {
                    Toast.makeText(context, "Login Success", Toast.LENGTH_SHORT).show()
                    onLoginSuccess()
                }) { errorMsg ->
                    Toast.makeText(context, errorMsg, Toast.LENGTH_SHORT).show()
                }
            },
            modifier = modifier
        )
    }
}