package com.finance.drift

import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.finance.drift.core.theme.DriftTheme
import com.finance.drift.presentation.navigation.AppNavigation

@Composable
fun App() {
    DriftTheme {
        Surface(Modifier.fillMaxSize()) { AppNavigation() }
    }
}
