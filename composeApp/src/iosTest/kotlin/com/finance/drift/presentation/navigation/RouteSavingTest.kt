package com.finance.drift.presentation.navigation

import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.serialization.NavBackStackSerializer
import androidx.savedstate.serialization.decodeFromSavedState
import androidx.savedstate.serialization.encodeToSavedState
import com.finance.drift.presentation.navigation.auth.AuthRoute
import com.finance.drift.presentation.navigation.main.MainRoute
import kotlin.test.Test
import kotlin.test.assertEquals

/** iOS has no reflection, so this proves the sealed serializers alone can save every route. */
class RouteSavingTest {
    @Test fun mainBackStackSurvivesSaveAndRestore() {
        val serializer = NavBackStackSerializer(MainRoute.serializer())
        val routes = listOf<MainRoute>(MainRoute.Settings, MainRoute.WidgetGallery, MainRoute.AddExpense)
        val restored = decodeFromSavedState(serializer, encodeToSavedState(serializer, NavBackStack(*routes.toTypedArray())))
        assertEquals(routes, restored.toList())
    }

    @Test fun authBackStackSurvivesSaveAndRestore() {
        val serializer = NavBackStackSerializer(AuthRoute.serializer())
        val routes = listOf<AuthRoute>(AuthRoute.Login, AuthRoute.SignUp)
        val restored = decodeFromSavedState(serializer, encodeToSavedState(serializer, NavBackStack(*routes.toTypedArray())))
        assertEquals(routes, restored.toList())
    }
}
