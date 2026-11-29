package com.finance.drift.presentation.navigation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.finance.drift.domain.auth.SessionRepository
import com.finance.drift.domain.onboarding.OnboardingRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

/** The app's flows, in the order a new user passes through them. */
enum class AppDestination { Loading, Onboarding, Auth, Main, LoadError }

class AppViewModel(
    private val onboarding: OnboardingRepository,
    private val session: SessionRepository,
) : ViewModel() {
    private val mutableDestination = MutableStateFlow(AppDestination.Loading)
    val destination = mutableDestination.asStateFlow()
    private var observation: Job? = null

    init { retry() }

    fun retry() {
        observation?.cancel()
        mutableDestination.value = AppDestination.Loading
        observation = viewModelScope.launch {
            try {
                combine(onboarding.completedSetup, session.isSignedIn) { setup, signedIn ->
                    when {
                        setup == null -> AppDestination.Onboarding
                        !signedIn -> AppDestination.Auth
                        else -> AppDestination.Main
                    }
                }.collect { mutableDestination.value = it }
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (_: Exception) {
                mutableDestination.value = AppDestination.LoadError
            }
        }
    }
}
