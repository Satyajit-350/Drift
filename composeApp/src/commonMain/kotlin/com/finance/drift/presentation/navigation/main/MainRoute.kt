package com.finance.drift.presentation.navigation.main

import androidx.navigation3.runtime.NavKey
import com.finance.drift.presentation.widgets.NavDestination
import kotlinx.serialization.Serializable

/**
 * Screens of the signed-in app. Every route must be a subtype of this sealed interface so the
 * back stacks can be saved without registering routes one by one.
 *
 * Routes with arguments are data classes carrying IDs, e.g. `data class ExpenseDetail(val id: String)`;
 * screens load the data itself from a ViewModel.
 */
@Serializable
sealed interface MainRoute : NavKey {
    /** Bottom-bar destinations. Each tab keeps its own back stack. */
    @Serializable sealed interface Tab : MainRoute

    @Serializable data object Home : Tab
    @Serializable data object Stats : Tab
    @Serializable data object Split : Tab
    @Serializable data object Settings : Tab

    @Serializable data object AddExpense : MainRoute
    @Serializable data object WidgetGallery : MainRoute

    companion object {
        /** Tab order in the bottom bar; the first is the start tab the user always exits through. */
        val tabs: List<Tab> = listOf(Home, Stats, Split, Settings)
    }
}

val MainRoute.Tab.navDestination: NavDestination
    get() = when (this) {
        MainRoute.Home -> NavDestination.Home
        MainRoute.Stats -> NavDestination.Stats
        MainRoute.Split -> NavDestination.Split
        MainRoute.Settings -> NavDestination.Settings
    }

/** Bottom-bar taps: the four tabs switch stacks, the centre button opens Add expense. */
val NavDestination.route: MainRoute
    get() = when (this) {
        NavDestination.Home -> MainRoute.Home
        NavDestination.Stats -> MainRoute.Stats
        NavDestination.Split -> MainRoute.Split
        NavDestination.Settings -> MainRoute.Settings
        NavDestination.Add -> MainRoute.AddExpense
    }
