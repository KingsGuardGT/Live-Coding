package com.seucom.minierp.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.seucom.minierp.ui.theme.MiniERPTheme

@Composable
fun DefaultButton(
    text: String,
    onSubmit: () -> Unit,
    isEnabled: Boolean,
    modifier: Modifier = Modifier,
) {
    Button(
        onClick = onSubmit,
        shape = RoundedCornerShape(10.dp),
        enabled = isEnabled,
        modifier = modifier
            .fillMaxWidth()
    ) {
        Text(
            text = text,
            color = MaterialTheme.colorScheme.surface,
            style = MaterialTheme.typography.titleMedium
        )
    }
}


@Preview
@Composable
fun DefaultButtonPreview() {
    MiniERPTheme {
        DefaultButton("Login", modifier = Modifier, onSubmit = {}, isEnabled = true)
    }
}