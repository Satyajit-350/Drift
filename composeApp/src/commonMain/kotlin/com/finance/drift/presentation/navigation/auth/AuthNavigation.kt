package com.finance.drift.presentation.navigation.auth

import androidx.compose.animation.core.snap
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.finance.drift.presentation.navigation.rememberRouteBackStack
import com.finance.drift.presentation.ui.auth.AuthScreen
import com.finance.drift.presentation.ui.auth.AuthViewModel
import com.finance.drift.presentation.ui.auth.state.AuthTab
import com.finance.drift.presentation.ui.onboarding.platformReducedMotion
import org.koin.compose.viewmodel.koinViewModel

/**
 * Sign in is the start route; Sign up is pushed on top, so the system back gesture
 * (and the back arrow) returns to Sign in. The tab bar just pushes or pops.
 * Both routes share one [AuthViewModel], owned by the root Auth entry, so the form carries over.
 * Signing in flips the session flag, and the root gate replaces this whole flow with Main.
 */
@Composable
fun AuthNavigation(model: AuthViewModel = koinViewModel()) {
    val backStack = rememberRouteBackStack(AuthRoute.serializer(), AuthRoute.Login)
    val state by model.state.collectAsStateWithLifecycle()
    val reducedMotion = platformReducedMotion()

    @Composable
    fun Screen(tab: AuthTab) = AuthScreen(
        tab = tab,
        state = state,
        onBack = if (backStack.size > 1) ({ backStack.removeLastOrNull() }) else null,
        onSelectTab = { backStack.selectTab(it) },
        onFullNameChange = model::setFullName,
        onEmailChange = model::setEmail,
        onPasswordChange = model::setPassword,
        onAcceptedTermsChange = model::setAcceptedTerms,
        onSubmit = if (tab == AuthTab.SignIn) model::signIn else model::signUp,
        onForgotPassword = model::forgotPassword,
        onNotAvailable = model::showNotAvailable,
    )

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        transitionSpec = {
            if (reducedMotion) {
                fadeIn(snap()) togetherWith fadeOut(snap())
            } else {
                // Forward: New screen slides in from the right, old screen slides out to the left
                slideInHorizontally(
                    animationSpec = tween(250),
                    initialOffsetX = { fullWidth -> fullWidth }
                ) togetherWith slideOutHorizontally(
                    animationSpec = tween(250),
                    targetOffsetX = { fullWidth -> -fullWidth }
                )
            }
        },
        popTransitionSpec = {
            if (reducedMotion) {
                fadeIn(snap()) togetherWith fadeOut(snap())
            } else {
                // Back: Previous screen slides in from the left, current screen slides out to the right
                slideInHorizontally(
                    animationSpec = tween(250),
                    initialOffsetX = { fullWidth -> -fullWidth }
                ) togetherWith slideOutHorizontally(
                    animationSpec = tween(250),
                    targetOffsetX = { fullWidth -> fullWidth }
                )
            }
        },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator(),
        ),
        entryProvider = entryProvider {
            entry<AuthRoute.Login> { Screen(AuthTab.SignIn) }
            entry<AuthRoute.SignUp> { Screen(AuthTab.SignUp) }
        },
    )
}

/** Sign up sits on top of Sign in: selecting Sign up pushes it once, selecting Sign in pops back to it. */
internal fun MutableList<AuthRoute>.selectTab(tab: AuthTab) {
    when (tab) {
        AuthTab.SignIn -> while (size > 1 && last() != AuthRoute.Login) removeAt(lastIndex)
        AuthTab.SignUp -> if (last() != AuthRoute.SignUp) add(AuthRoute.SignUp)
    }
}
