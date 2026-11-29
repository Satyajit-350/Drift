package com.finance.drift.presentation.navigation.main

import androidx.compose.runtime.mutableStateOf
import androidx.navigation3.runtime.NavBackStack
import kotlin.test.*

class MainNavigatorTest {
    private val state = MainNavigationState(
        currentTab = mutableStateOf(MainRoute.Home),
        backStacks = MainRoute.tabs.associateWith { NavBackStack<MainRoute>(it) },
    )
    private val navigator = MainNavigator(state)

    @Test fun eachTabKeepsItsOwnHistory() {
        navigator.navigate(MainRoute.Settings)
        navigator.navigate(MainRoute.WidgetGallery)
        navigator.navigate(MainRoute.Stats)
        assertEquals(listOf<MainRoute.Tab>(MainRoute.Home, MainRoute.Stats), state.tabsInUse)
        navigator.navigate(MainRoute.Settings)
        assertEquals(MainRoute.WidgetGallery, state.currentRoute)
    }

    @Test fun backPopsTheTabThenExitsThroughHome() {
        navigator.navigate(MainRoute.Settings)
        navigator.navigate(MainRoute.WidgetGallery)
        navigator.goBack()
        assertEquals(MainRoute.Settings, state.currentRoute)
        navigator.goBack()
        assertEquals(MainRoute.Home, state.currentTab)
        assertEquals(listOf<MainRoute.Tab>(MainRoute.Home), state.tabsInUse)
    }

    @Test fun reselectingATabReturnsToItsRoot() {
        navigator.navigate(MainRoute.Settings)
        navigator.navigate(MainRoute.WidgetGallery)
        navigator.navigate(MainRoute.Settings)
        assertEquals(listOf<MainRoute>(MainRoute.Settings), state.backStacks.getValue(MainRoute.Settings).toList())
    }

    @Test fun addExpenseIsPushedOnceOnTheCurrentTab() {
        navigator.navigate(MainRoute.AddExpense)
        navigator.navigate(MainRoute.AddExpense)
        assertEquals(listOf<MainRoute>(MainRoute.Home, MainRoute.AddExpense), state.backStacks.getValue(MainRoute.Home).toList())
        assertNull(state.currentRoute as? MainRoute.Tab, "the bottom bar hides over pushed screens")
    }

    @Test fun everyTabMapsToABottomBarItemAndBack() {
        MainRoute.tabs.forEach { assertEquals(it, it.navDestination.route) }
    }
}
