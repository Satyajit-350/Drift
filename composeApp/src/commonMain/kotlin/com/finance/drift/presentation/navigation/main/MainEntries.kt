package com.finance.drift.presentation.navigation.main

import androidx.navigation3.runtime.EntryProviderScope
import com.finance.drift.presentation.ui.WidgetGalleryScreen
import com.finance.drift.presentation.ui.main.PlaceholderScreen
import com.finance.drift.presentation.ui.settings.SettingsViewModel
import com.finance.drift.presentation.widgets.BrutButton
import drift.composeapp.generated.resources.*
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

/*
 * One function per feature maps that feature's routes to screens. Screens receive callbacks,
 * never the navigator, so they stay previewable; only these functions decide where a tap goes.
 */

fun EntryProviderScope<MainRoute>.homeEntries() {
    entry<MainRoute.Home> { PlaceholderScreen(stringResource(Res.string.main_home)) }
}

fun EntryProviderScope<MainRoute>.statsEntries() {
    entry<MainRoute.Stats> { PlaceholderScreen(stringResource(Res.string.main_stats)) }
}

fun EntryProviderScope<MainRoute>.splitEntries() {
    entry<MainRoute.Split> { PlaceholderScreen(stringResource(Res.string.main_split)) }
}

fun EntryProviderScope<MainRoute>.expenseEntries(navigator: MainNavigator) {
    entry<MainRoute.AddExpense> {
        PlaceholderScreen(stringResource(Res.string.main_add_expense)) {
            BrutButton(stringResource(Res.string.main_close), onClick = navigator::goBack)
        }
    }
}

fun EntryProviderScope<MainRoute>.settingsEntries(navigator: MainNavigator) {
    entry<MainRoute.Settings> {
        val model: SettingsViewModel = koinViewModel()
        PlaceholderScreen(stringResource(Res.string.main_settings)) {
            BrutButton(stringResource(Res.string.main_open_gallery), onClick = { navigator.navigate(MainRoute.WidgetGallery) })
            BrutButton(stringResource(Res.string.main_sign_out), onClick = model::signOut)
        }
    }
    entry<MainRoute.WidgetGallery> { WidgetGalleryScreen() }
}
