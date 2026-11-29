package com.finance.drift.presentation.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.finance.drift.presentation.ui.WidgetGalleryScreen
import com.finance.drift.presentation.ui.main.PlaceholderScreen
import com.finance.drift.presentation.widgets.BottomNavBar
import drift.composeapp.generated.resources.*
import org.jetbrains.compose.resources.stringResource

@Composable
fun MainNavigation() {
    val backStack = rememberNavBackStack(mainRouteSavedStateConfiguration, MainRoute.Home)
    val currentTab = (backStack.lastOrNull() as? MainRoute)?.tab

    Box(Modifier.fillMaxSize()) {
        NavDisplay(
            backStack = backStack,
            onBack = { backStack.removeLastOrNull() },
            entryDecorators = listOf(
                rememberSaveableStateHolderNavEntryDecorator(),
                rememberViewModelStoreNavEntryDecorator(),
            ),
            entryProvider = entryProvider {
                entry<MainRoute.Home> { PlaceholderScreen(stringResource(Res.string.main_home)) }
                entry<MainRoute.Stats> { PlaceholderScreen(stringResource(Res.string.main_stats)) }
                entry<MainRoute.Split> { PlaceholderScreen(stringResource(Res.string.main_split)) }
                entry<MainRoute.Settings> {
                    PlaceholderScreen(
                        title = stringResource(Res.string.main_settings),
                        actionLabel = stringResource(Res.string.main_open_gallery),
                        onAction = { backStack.add(MainRoute.WidgetGallery) },
                    )
                }
                entry<MainRoute.AddExpense> {
                    PlaceholderScreen(
                        title = stringResource(Res.string.main_add_expense),
                        actionLabel = stringResource(Res.string.main_close),
                        onAction = { backStack.removeLastOrNull() },
                    )
                }
                entry<MainRoute.WidgetGallery> { WidgetGalleryScreen() }
            },
        )

        if (currentTab != null) {
            BottomNavBar(
                current = currentTab,
                onSelect = backStack::select,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .navigationBarsPadding()
                    .padding(start = 16.dp, end = 16.dp, bottom = 22.dp),
            )
        }
    }
}
