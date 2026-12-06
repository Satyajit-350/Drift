package com.finance.drift.presentation.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.finance.drift.domain.auth.SignUpOutcome
import com.finance.drift.domain.auth.usecase.SendPasswordResetUseCase
import com.finance.drift.domain.auth.usecase.SignInUseCase
import com.finance.drift.domain.auth.usecase.SignUpUseCase
import com.finance.drift.domain.common.map
import com.finance.drift.presentation.ui.auth.state.AuthNotice
import com.finance.drift.presentation.ui.auth.state.AuthTab
import com.finance.drift.presentation.ui.auth.state.AuthUiState
import com.finance.drift.domain.common.Result
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Holds the shared Sign in / Sign up form and sends it to Supabase through the use cases.
 * On success the session flow flips, and the root gate swaps Auth for Main.
 * The password is never persisted.
 */
class AuthViewModel(
    private val signInUseCase: SignInUseCase,
    private val signUpUseCase: SignUpUseCase,
    private val sendPasswordReset: SendPasswordResetUseCase,
) : ViewModel() {
    private val mutableState = MutableStateFlow(AuthUiState())
    val state = mutableState.asStateFlow()

    fun setFullName(value: String) = edit { copy(fullName = value) }
    fun setEmail(value: String) = edit { copy(email = value) }
    fun setPassword(value: String) = edit { copy(password = value) }
    fun setAcceptedTerms(value: Boolean) = edit { copy(acceptedTerms = value) }

    fun signIn() = submit(AuthTab.SignIn)
    fun signUp() = submit(AuthTab.SignUp)

    /** Google, Apple, fingerprint, Terms and Privacy are not built yet. */
    fun showNotAvailable() = mutableState.update { if (it.isSubmitting) it else it.copy(notice = AuthNotice.NotAvailableYet) }

    private fun edit(transform: AuthUiState.() -> AuthUiState) {
        mutableState.update { if (it.isSubmitting) it else it.transform().copy(notice = null) }
    }

    private fun submit(tab: AuthTab) {
        val current = mutableState.value
        if (current.isSubmitting) return
        val showingErrors = when (tab) {
            AuthTab.SignIn -> current.copy(showSignInErrors = true)
            AuthTab.SignUp -> current.copy(showSignUpErrors = true)
        }
        if (!current.errors(tab).isEmpty) {
            mutableState.value = showingErrors.copy(notice = null)
            return
        }
        mutableState.value = showingErrors.copy(isSubmitting = true, notice = null)
        viewModelScope.launch {
            val s = mutableState.value
            val result = when (tab) {
                AuthTab.SignIn -> signInUseCase(s.email, s.password).map { null }
                AuthTab.SignUp -> signUpUseCase(s.fullName, s.email, s.password).map { outcome ->
                    if (outcome == SignUpOutcome.ConfirmationEmailSent) AuthNotice.ConfirmEmailSent else null
                }
            }
            when (result) {
                // Signed in → keep isSubmitting; the root gate swaps to Main via sessionStatus.
                is Result.Success -> result.data?.let { notice -> mutableState.update { it.copy(isSubmitting = false, notice = notice) } }
                is Result.Failure -> mutableState.update { it.copy(isSubmitting = false, password = "", notice = AuthNotice.Error(result.error)) }
            }
        }
    }

    /** Emails a reset link to the address in the form; shows the email error first if it's invalid. */
    fun forgotPassword() {
        val current = mutableState.value
        if (current.isSubmitting) return
        if (current.emailError != null) {
            mutableState.value = current.copy(showSignInErrors = true, notice = null)
            return
        }
        mutableState.value = current.copy(isSubmitting = true, isSendingReset = true, notice = null)
        viewModelScope.launch {
            val notice = when (val result = sendPasswordReset(current.email)) {
                is Result.Success -> AuthNotice.ResetEmailSent
                is Result.Failure -> AuthNotice.Error(result.error)
            }
            mutableState.update { it.copy(isSubmitting = false, isSendingReset = false, notice = notice) }
        }
    }
}
