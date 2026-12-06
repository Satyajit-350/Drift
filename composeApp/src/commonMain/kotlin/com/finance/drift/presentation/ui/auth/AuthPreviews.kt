package com.finance.drift.presentation.ui.auth

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.finance.drift.core.theme.DriftTheme
import com.finance.drift.presentation.ui.auth.state.AuthTab
import com.finance.drift.presentation.ui.auth.state.AuthUiState

private val sample = AuthUiState(fullName = "Arjun Verma", email = "arjun@spend.app", password = "Drift2026xy", acceptedTerms = true)

@Preview
@Composable
private fun SignInPreview() = AuthPreview(AuthTab.SignIn, dark = false)

@Preview
@Composable
private fun SignUpPreview() = AuthPreview(AuthTab.SignUp, dark = false)

@Preview
@Composable
private fun SignUpDarkPreview() = AuthPreview(AuthTab.SignUp, dark = true)

@Composable
fun AuthPreview(tab: AuthTab, dark: Boolean) {
    DriftTheme(darkTheme = dark) {
        AuthScreen(tab, sample, onBack = {}, onSelectTab = {}, onFullNameChange = {}, onEmailChange = {},
            onPasswordChange = {}, onAcceptedTermsChange = {}, onSubmit = {}, onForgotPassword = {}, onNotAvailable = {})
    }
}
