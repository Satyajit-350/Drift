package com.finance.drift.presentation.navigation

import androidx.navigation3.runtime.NavKey
import com.finance.drift.presentation.widgets.NavDestination
import kotlin.test.*

class MainRouteTest {
    @Test fun tabsSitOnHomeAndAddIsPushedOnce() {
        val stack = mutableListOf<NavKey>(MainRoute.Home)
        stack.select(NavDestination.Stats)
        assertEquals(listOf<NavKey>(MainRoute.Home, MainRoute.Stats), stack)
        stack.select(NavDestination.Settings)
        assertEquals(listOf<NavKey>(MainRoute.Home, MainRoute.Settings), stack)
        stack.select(NavDestination.Add)
        stack.select(NavDestination.Add)
        assertEquals(listOf<NavKey>(MainRoute.Home, MainRoute.Settings, MainRoute.AddExpense), stack)
        stack.select(NavDestination.Home)
        assertEquals(listOf<NavKey>(MainRoute.Home), stack)
    }

    @Test fun onlyTabRoutesShowTheBottomBar() {
        assertEquals(NavDestination.Split, MainRoute.Split.tab)
        assertNull(MainRoute.AddExpense.tab)
        assertNull(MainRoute.WidgetGallery.tab)
    }

    @Test fun everyRouteIsRegisteredForSavedState() {
        val module = mainRouteSavedStateConfiguration.serializersModule
        // A missing registration only crashes on iOS, when the back stack is saved, so check every route here.
        listOf(MainRoute.Home, MainRoute.Stats, MainRoute.Split, MainRoute.Settings,
            MainRoute.AddExpense, MainRoute.WidgetGallery).forEach { route ->
            assertNotNull(module.getPolymorphic(NavKey::class, route), "$route is not registered")
        }
    }
}
