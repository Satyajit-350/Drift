package com.finance.drift

import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import com.finance.drift.core.theme.DriftTheme
import com.finance.drift.presentation.ui.WidgetGalleryScreen

@Composable
@Preview(showBackground = true)
fun App() {
    DriftTheme {
        WidgetGalleryScreen()
    }
}