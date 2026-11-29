package com.finance.drift.presentation.navigation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.finance.drift.domain.onboarding.OnboardingRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

enum class AppDestination { Loading, Onboarding, Main, LoadError }

class AppViewModel(private val repository: OnboardingRepository) : ViewModel() {
    private val mutableDestination = MutableStateFlow(AppDestination.Loading)
    val destination = mutableDestination.asStateFlow()
    private var observation: Job? = null

    init { retry() }

    fun retry() {
        observation?.cancel()
        mutableDestination.value = AppDestination.Loading
        observation = viewModelScope.launch {
            try {
                repository.completedSetup.collect {
                    mutableDestination.value = if (it == null) AppDestination.Onboarding else AppDestination.Main
                }
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (_: Exception) {
                mutableDestination.value = AppDestination.LoadError
            }
        }
    }
}
