package com.finance.drift.presentation.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.finance.drift.domain.auth.SessionRepository
import kotlinx.coroutines.launch

/** Placeholder: signs in without credentials until the login and sign-up screens are built. */
class AuthViewModel(private val session: SessionRepository) : ViewModel() {
    fun signIn() {
        viewModelScope.launch { session.signIn() }
    }
}
