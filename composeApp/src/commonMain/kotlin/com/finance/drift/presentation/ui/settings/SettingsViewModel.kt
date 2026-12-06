package com.finance.drift.presentation.ui.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.finance.drift.domain.auth.usecase.SignOutUseCase
import kotlinx.coroutines.launch

class SettingsViewModel(private val signOutUseCase: SignOutUseCase) : ViewModel() {
    fun signOut() {
        viewModelScope.launch { signOutUseCase() }
    }
}
