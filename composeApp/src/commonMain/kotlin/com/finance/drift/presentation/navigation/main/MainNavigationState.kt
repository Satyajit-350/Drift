package com.finance.drift.presentation.navigation.main

import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSerializable
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.rememberDecoratedNavEntries
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.savedstate.compose.serialization.serializers.MutableStateSerializer
import com.finance.drift.presentation.navigation.rememberRouteBackStack

/** Saved across configuration changes and process death: the selected tab and every tab's stack. */
@Composable
fun rememberMainNavigationState(): MainNavigationState {
    val currentTab = rememberSerializable(serializer = MutableStateSerializer(MainRoute.Tab.serializer())) {
        mutableStateOf<MainRoute.Tab>(MainRoute.tabs.first())
    }
    val backStacks = MainRoute.tabs.associateWith { tab -> rememberRouteBackStack(MainRoute.serializer(), tab) }
    return remember { MainNavigationState(currentTab, backStacks) }
}

/** Holds navigation state only; [MainNavigator] is the one place that changes it. */
class MainNavigationState(
    currentTab: MutableState<MainRoute.Tab>,
    val backStacks: Map<MainRoute.Tab, NavBackStack<MainRoute>>,
) {
    val startTab: MainRoute.Tab = MainRoute.tabs.first()
    var currentTab: MainRoute.Tab by currentTab

    val currentRoute: MainRoute get() = backStacks.getValue(currentTab).last()

    /** "Exit through home": the start tab's stack is always underneath the current tab's. */
    val tabsInUse: List<MainRoute.Tab>
        get() = if (currentTab == startTab) listOf(startTab) else listOf(startTab, currentTab)

    /**
     * Each tab gets its own decorators, so screens in a hidden tab keep their saved state
     * and ViewModels until they are popped.
     */
    @Composable
    fun toDecoratedEntries(entryProvider: (MainRoute) -> NavEntry<MainRoute>): List<NavEntry<MainRoute>> {
        val entriesByTab = backStacks.mapValues { (_, stack) ->
            rememberDecoratedNavEntries(
                backStack = stack,
                entryDecorators = listOf(
                    rememberSaveableStateHolderNavEntryDecorator(),
                    rememberViewModelStoreNavEntryDecorator(),
                ),
                entryProvider = entryProvider,
            )
        }
        return tabsInUse.flatMap { entriesByTab.getValue(it) }
    }
}

class MainNavigator(private val state: MainNavigationState) {
    fun navigate(route: MainRoute) {
        when (route) {
            // Tapping the selected tab again returns it to its root screen.
            state.currentTab -> state.backStacks.getValue(state.currentTab).popToRoot()
            is MainRoute.Tab -> state.currentTab = route
            state.currentRoute -> Unit
            else -> state.backStacks.getValue(state.currentTab).add(route)
        }
    }

    fun goBack() {
        val stack = state.backStacks.getValue(state.currentTab)
        if (stack.size > 1) stack.removeLastOrNull()
        else if (state.currentTab != state.startTab) state.currentTab = state.startTab
    }

    private fun NavBackStack<MainRoute>.popToRoot() {
        while (size > 1) removeLastOrNull()
    }
}
