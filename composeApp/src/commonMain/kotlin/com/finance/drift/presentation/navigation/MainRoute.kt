package com.finance.drift.presentation.navigation

import androidx.navigation3.runtime.NavKey
import androidx.savedstate.serialization.SavedStateConfiguration
import com.finance.drift.presentation.widgets.NavDestination
import kotlinx.serialization.Serializable
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic

/** Destinations inside the signed-up app. Keys are serializable so the back stack survives process death. */
@Serializable
sealed interface MainRoute : NavKey {
    @Serializable data object Home : MainRoute
    @Serializable data object Stats : MainRoute
    @Serializable data object Split : MainRoute
    @Serializable data object Settings : MainRoute
    @Serializable data object AddExpense : MainRoute
    @Serializable data object WidgetGallery : MainRoute
}

/** iOS has no reflection, so every [NavKey] subtype must be registered here to be saved and restored. */
val mainRouteSavedStateConfiguration = SavedStateConfiguration {
    serializersModule = SerializersModule {
        polymorphic(NavKey::class) {
            subclass(MainRoute.Home::class, MainRoute.Home.serializer())
            subclass(MainRoute.Stats::class, MainRoute.Stats.serializer())
            subclass(MainRoute.Split::class, MainRoute.Split.serializer())
            subclass(MainRoute.Settings::class, MainRoute.Settings.serializer())
            subclass(MainRoute.AddExpense::class, MainRoute.AddExpense.serializer())
            subclass(MainRoute.WidgetGallery::class, MainRoute.WidgetGallery.serializer())
        }
    }
}

/** Tabs shown in [com.finance.drift.presentation.widgets.BottomNavBar]; other routes hide the bar. */
val MainRoute.tab: NavDestination?
    get() = when (this) {
        MainRoute.Home -> NavDestination.Home
        MainRoute.Stats -> NavDestination.Stats
        MainRoute.Split -> NavDestination.Split
        MainRoute.Settings -> NavDestination.Settings
        MainRoute.AddExpense, MainRoute.WidgetGallery -> null
    }

/**
 * Home is always the root. Other tabs sit directly on top of it, so Back from any tab returns
 * Home and Back from Home leaves the app. Add is pushed over the current screen.
 */
fun MutableList<NavKey>.select(destination: NavDestination) {
    when (destination) {
        NavDestination.Add -> if (lastOrNull() != MainRoute.AddExpense) add(MainRoute.AddExpense)
        NavDestination.Home -> resetTo(MainRoute.Home)
        NavDestination.Stats -> resetTo(MainRoute.Home, MainRoute.Stats)
        NavDestination.Split -> resetTo(MainRoute.Home, MainRoute.Split)
        NavDestination.Settings -> resetTo(MainRoute.Home, MainRoute.Settings)
    }
}

private fun MutableList<NavKey>.resetTo(vararg routes: MainRoute) {
    if (this == routes.toList()) return
    clear()
    addAll(routes)
}
