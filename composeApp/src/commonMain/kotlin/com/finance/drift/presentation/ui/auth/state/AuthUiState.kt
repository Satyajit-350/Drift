package com.finance.drift.presentation.ui.auth.state

import com.finance.drift.domain.auth.PasswordStrength
import com.finance.drift.domain.auth.isValidEmail
import com.finance.drift.domain.common.DomainError

enum class AuthTab { SignIn, SignUp }

enum class AuthFieldError { Required, InvalidEmail, WeakPassword }

/** One-off message under the main button. */
sealed interface AuthNotice {
    data class Error(val error: DomainError) : AuthNotice
    data object ConfirmEmailSent : AuthNotice     // after sign-up when Confirm email is ON
    data object ResetEmailSent : AuthNotice
    data object NotAvailableYet : AuthNotice
}

/**
 * Both tabs share one form, so an email typed on Sign in is still there on Sign up.
 * Errors stay hidden until that tab's button has been pressed once.
 */
data class AuthUiState(
    val fullName: String = "",
    val email: String = "",
    val password: String = "",
    val acceptedTerms: Boolean = false,
    val showSignInErrors: Boolean = false,
    val showSignUpErrors: Boolean = false,
    /** A request is in flight; the whole form is locked. */
    val isSubmitting: Boolean = false,
    /** The request in flight is the password reset, not sign in / sign up. */
    val isSendingReset: Boolean = false,
    val notice: AuthNotice? = null,
) {
    val passwordStrength: PasswordStrength get() = PasswordStrength.of(password)

    val emailError: AuthFieldError?
        get() = when {
            email.isBlank() -> AuthFieldError.Required
            !isValidEmail(email) -> AuthFieldError.InvalidEmail
            else -> null
        }

    fun errors(tab: AuthTab): AuthErrors = when (tab) {
        AuthTab.SignIn -> AuthErrors(
            email = emailError,
            password = if (password.isEmpty()) AuthFieldError.Required else null,
        )
        AuthTab.SignUp -> AuthErrors(
            fullName = if (fullName.isBlank()) AuthFieldError.Required else null,
            email = emailError,
            password = when {
                password.isEmpty() -> AuthFieldError.Required
                !passwordStrength.isAcceptable -> AuthFieldError.WeakPassword
                else -> null
            },
            terms = !acceptedTerms,
        )
    }

    /** What the screen should show: real errors only after the tab was submitted once. */
    fun visibleErrors(tab: AuthTab): AuthErrors {
        val shown = if (tab == AuthTab.SignIn) showSignInErrors else showSignUpErrors
        return if (shown) errors(tab) else AuthErrors()
    }
}

data class AuthErrors(
    val fullName: AuthFieldError? = null,
    val email: AuthFieldError? = null,
    val password: AuthFieldError? = null,
    val terms: Boolean = false,
) {
    val isEmpty: Boolean get() = fullName == null && email == null && password == null && !terms
}
