package com.example.geofacts.presentation.components

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import coil.compose.AsyncImage
import com.example.geofacts.util.toErrorDrawable


@Composable
fun EmptyScreen(
    error: Exception?,
    modifier: Modifier
) {
    error?.let {
        AsyncImage(
            model = error.toErrorDrawable(),
            contentDescription = null,
            modifier = modifier
        )
    }
}


