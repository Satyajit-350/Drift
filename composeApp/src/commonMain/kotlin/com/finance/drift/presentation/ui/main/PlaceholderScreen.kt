package com.finance.drift.presentation.ui.main

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.finance.drift.presentation.widgets.AppBackground
import com.finance.drift.presentation.widgets.BrutLabel
import drift.composeapp.generated.resources.*
import org.jetbrains.compose.resources.stringResource

/** Stand-in for a screen until its feature is built. [actions] holds the buttons that navigate away. */
@Composable
fun PlaceholderScreen(title: String, actions: @Composable ColumnScope.() -> Unit = {}) {
    AppBackground {
        Column(
            Modifier.fillMaxSize().safeDrawingPadding().padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            BrutLabel(stringResource(Res.string.main_coming_soon))
            Text(title, style = MaterialTheme.typography.headlineLarge)
            actions()
        }
    }
}
