package com.finance.drift.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.saveable.rememberSerializable
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.serialization.NavBackStackSerializer
import kotlinx.serialization.KSerializer

/**
 * A back stack for one sealed route family that survives configuration changes and process death.
 *
 * Passing the sealed parent's serializer (closed polymorphism) means every subtype is known at
 * compile time, so new routes need no manual registration — on iOS either.
 */
@Composable
fun <T : NavKey> rememberRouteBackStack(routeSerializer: KSerializer<T>, vararg start: T): NavBackStack<T> =
    rememberSerializable(serializer = NavBackStackSerializer(routeSerializer)) { NavBackStack(*start) }
