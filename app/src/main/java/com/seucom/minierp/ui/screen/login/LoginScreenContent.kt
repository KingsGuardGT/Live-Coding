package com.seucom.minierp.ui.screen.login

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.seucom.minierp.R
import com.seucom.minierp.ui.components.DefaultButton
import com.seucom.minierp.ui.components.DefaultTextField
import com.seucom.minierp.ui.components.DefaultTitle
import com.seucom.minierp.ui.theme.MiniERPTheme

@Composable
fun LoginScreenContent(
    username: String,
    password: String,
    isLoading: Boolean,
    onUsernameChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onSubmit: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier.fillMaxSize()
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(horizontal = 32.dp)
        ) {
            DefaultTitle()
            DefaultTextField(
                label = "",
                text = username,
                isEnabled = !isLoading,
                isError = false,
                errorMsg = "",
                isHideInput = false,
                placeholder = "",
                newValue = { onUsernameChange(it) },
                modifier = Modifier.padding(top = 16.dp)
            )
            DefaultTextField(
                label = "",
                text = password,
                isEnabled = !isLoading,
                isError = false,
                errorMsg = "",
                isHideInput = true,
                placeholder = "",
                newValue = { onPasswordChange(it) },
            )
            DefaultButton(
                text = stringResource(R.string.login),
                onSubmit = onSubmit,
                isEnabled = !isLoading,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
private fun LoginScreenContentPreview() {
    MiniERPTheme {
        LoginScreenContent(
            username = "",
            password = "",
            isLoading = false,
            onUsernameChange = {},
            onPasswordChange = {},
            onSubmit = {}
        )
    }
}