package com.example.geofacts.util

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.geofacts.R
import java.text.NumberFormat
import java.util.Locale

@Composable
fun Boolean.toYesNo(): String = if (this) stringResource(R.string.yes) else stringResource(R.string.no)


fun formatNumber(value: Long?, isArea: Boolean = false): String {
    val formatted = NumberFormat.getNumberInstance(Locale.US).format(value)
    return if (isArea) "$formatted KM²" else formatted
}