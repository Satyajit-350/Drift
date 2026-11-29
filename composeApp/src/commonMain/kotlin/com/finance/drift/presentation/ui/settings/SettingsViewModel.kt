package com.finance.drift.presentation.ui.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.finance.drift.domain.auth.SessionRepository
import kotlinx.coroutines.launch

class SettingsViewModel(private val session: SessionRepository) : ViewModel() {
    fun signOut() {
        viewModelScope.launch { session.signOut() }
    }
}
