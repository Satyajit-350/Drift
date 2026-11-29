package com.finance.drift.presentation.navigation.auth

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.finance.drift.presentation.navigation.rememberRouteBackStack
import com.finance.drift.presentation.ui.auth.AuthViewModel
import com.finance.drift.presentation.ui.main.PlaceholderScreen
import com.finance.drift.presentation.widgets.BrutButton
import drift.composeapp.generated.resources.*
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

/** Signing in flips the session flag, and the root gate replaces this whole flow with Main. */
@Composable
fun AuthNavigation(model: AuthViewModel = koinViewModel()) {
    val backStack = rememberRouteBackStack(AuthRoute.serializer(), AuthRoute.Login)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator(),
        ),
        entryProvider = entryProvider {
            entry<AuthRoute.Login> {
                PlaceholderScreen(stringResource(Res.string.auth_login)) {
                    BrutButton(stringResource(Res.string.auth_login), onClick = model::signIn, primary = true)
                    BrutButton(stringResource(Res.string.auth_create_account), onClick = { backStack.add(AuthRoute.SignUp) })
                }
            }
            entry<AuthRoute.SignUp> {
                PlaceholderScreen(stringResource(Res.string.auth_sign_up)) {
                    BrutButton(stringResource(Res.string.auth_sign_up), onClick = model::signIn, primary = true)
                    BrutButton(stringResource(Res.string.auth_have_account), onClick = { backStack.removeLastOrNull() })
                }
            }
        },
    )
}
