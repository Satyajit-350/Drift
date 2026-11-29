package com.finance.drift.presentation.navigation.main

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.finance.drift.presentation.widgets.BottomNavBar

@Composable
fun MainNavigation() {
    val state = rememberMainNavigationState()
    val navigator = remember(state) { MainNavigator(state) }
    val entryProvider = entryProvider {
        homeEntries()
        statsEntries()
        splitEntries()
        expenseEntries(navigator)
        settingsEntries(navigator)
    }

    Box(Modifier.fillMaxSize()) {
        NavDisplay(
            entries = state.toDecoratedEntries(entryProvider),
            onBack = navigator::goBack,
        )

        // Only a tab's root screen shows the bar; anything pushed on top is full screen.
        val currentTab = state.currentRoute as? MainRoute.Tab
        if (currentTab != null) {
            BottomNavBar(
                current = currentTab.navDestination,
                onSelect = { navigator.navigate(it.route) },
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .navigationBarsPadding()
                    .padding(start = 16.dp, end = 16.dp, bottom = 22.dp),
            )
        }
    }
}
