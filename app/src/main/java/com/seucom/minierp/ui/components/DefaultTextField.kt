package com.seucom.minierp.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.seucom.minierp.R
import com.seucom.minierp.ui.theme.MiniERPTheme

@Composable
fun DefaultTextField(
    label: String,
    text: String,
    isEnabled: Boolean,
    isError: Boolean,
    errorMsg: String,
    isHideInput: Boolean,
    placeholder: String,
    newValue: (String) -> Unit,
    modifier: Modifier = Modifier,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
) {
    var hideInput by rememberSaveable { mutableStateOf(isHideInput) }

    OutlinedTextField(
        value = text,
        onValueChange = { newValue(it) },
        label = { Text(text = label) },
        singleLine = true,
        keyboardOptions = keyboardOptions,
        enabled = isEnabled,
        isError = isError,
        supportingText = {
            if (isError) {
                Text(
                    text = errorMsg,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        visualTransformation = if (hideInput) PasswordVisualTransformation() else VisualTransformation.None,
        trailingIcon = {
            if (isHideInput) {
                IconButton(onClick = { hideInput = !hideInput }) {
                    val visibilityIcon = if (hideInput) Icons.Filled.Visibility else Icons.Filled.VisibilityOff
                    val desc = stringResource(if (hideInput) R.string.show_password else R.string.hide_password)
                    Icon(imageVector = visibilityIcon, contentDescription = desc)
                }
            }
        },
        placeholder = {
            Text(
                text = placeholder,
                style = TextStyle(color = Color.Gray)
            )
        },
        shape = RoundedCornerShape(10.dp),
        modifier = modifier
            .fillMaxWidth()
    )
}

@Preview(showSystemUi = false, showBackground = true)
@Composable
private fun DefaultTextFieldPreview() {
    MiniERPTheme {
        DefaultTextField(
            label = "",
            text = "",
            isEnabled = true,
            isError = false,
            errorMsg = "",
            isHideInput = false,
            placeholder = "",
            newValue = {}
        )
    }
}