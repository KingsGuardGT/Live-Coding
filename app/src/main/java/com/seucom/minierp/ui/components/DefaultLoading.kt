package com.seucom.minierp.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.seucom.minierp.ui.theme.MiniERPTheme

@Composable
fun DefaultLoading(modifier: Modifier = Modifier) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier.fillMaxSize()
    ) {
        CircularProgressIndicator()
    }
}

@Preview(showSystemUi = false, showBackground = true)
@Composable
private fun DefaultLoadingPreview() {
    MiniERPTheme {
        DefaultLoading()
    }
}