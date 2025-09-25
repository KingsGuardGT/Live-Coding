package com.seucom.minierp.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.seucom.minierp.R
import com.seucom.minierp.ui.theme.MiniERPTheme

@Composable
fun DefaultTitle(modifier: Modifier = Modifier) {
    Text(
        text = stringResource(R.string.login),
        style = MaterialTheme.typography.titleLarge.copy(
            textAlign = TextAlign.Center
        ),
        modifier = modifier
            .fillMaxWidth()
    )
}

@Preview(showSystemUi = false, showBackground = true)
@Composable
private fun DefaultTitlePreview() {
    MiniERPTheme {
        DefaultTitle()
    }
}