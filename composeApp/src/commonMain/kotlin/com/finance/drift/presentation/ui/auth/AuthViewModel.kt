package com.finance.drift.presentation.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.finance.drift.domain.auth.SessionRepository
import com.finance.drift.presentation.ui.auth.state.AuthNotice
import com.finance.drift.presentation.ui.auth.state.AuthTab
import com.finance.drift.presentation.ui.auth.state.AuthUiState
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Holds the shared Sign in / Sign up form. Validation is real; the session is still a stub,
 * so a valid form simply flips the signed-in flag. The password is never persisted.
 */
class AuthViewModel(private val session: SessionRepository) : ViewModel() {
    private val mutableState = MutableStateFlow(AuthUiState())
    val state = mutableState.asStateFlow()

    fun setFullName(value: String) = edit { copy(fullName = value) }
    fun setEmail(value: String) = edit { copy(email = value) }
    fun setPassword(value: String) = edit { copy(password = value) }
    fun setAcceptedTerms(value: Boolean) = edit { copy(acceptedTerms = value) }

    fun signIn() = submit(AuthTab.SignIn)
    fun signUp() = submit(AuthTab.SignUp)

    /** Forgot password, Google, Apple, fingerprint, Terms and Privacy are not built yet. */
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
            try {
                // TODO: send credentials to the auth backend and keep the token in Keystore/Keychain.
                session.signIn()
                // Stay disabled until the root gate swaps Auth for Main.
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (_: Exception) {
                mutableState.update { it.copy(isSubmitting = false, notice = AuthNotice.Failed) }
            }
        }
    }
}
