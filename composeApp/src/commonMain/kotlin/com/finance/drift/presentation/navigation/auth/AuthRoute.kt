package com.finance.drift.presentation.navigation.auth

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

/** Screens of the signed-out flow. Add new auth screens (OTP, forgot password, …) here. */
@Serializable
sealed interface AuthRoute : NavKey {
    @Serializable data object Login : AuthRoute
    @Serializable data object SignUp : AuthRoute
}
