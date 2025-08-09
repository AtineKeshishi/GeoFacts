package com.example.geofacts.presentation.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CircularLoadingIndicator(
    isLoading: Boolean,
    modifier: Modifier
) {
    if (isLoading)
        CircularProgressIndicator(
        modifier = modifier
            .padding(8.dp)
            .size(30.dp),
        color = MaterialTheme.colorScheme.primary,
        strokeWidth = 2.dp,
    )
}