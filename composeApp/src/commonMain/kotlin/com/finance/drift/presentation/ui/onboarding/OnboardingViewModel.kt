package com.finance.drift.presentation.ui.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.finance.drift.domain.onboarding.*
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class OnboardingStep { Welcome, Voice, Budget }
enum class NotificationPreference { EightyPercent, DailySummary, WeeklyReport }
data class OnboardingUiState(
    val step: OnboardingStep = OnboardingStep.Welcome,
    val setup: OnboardingSetup = OnboardingSetup(),
    val isSaving: Boolean = false,
    val saveFailed: Boolean = false,
) {
    // Derived from a single state value; no second, independently mutable navigation state.
    // Intentionally in-memory: incomplete onboarding restarts at Welcome after process death.
    val backStack: List<OnboardingStep> get() = OnboardingStep.entries.take(step.ordinal + 1)
}

class OnboardingViewModel(private val complete: CompleteOnboardingUseCase) : ViewModel() {
    private val mutableState = MutableStateFlow(OnboardingUiState())
    val state = mutableState.asStateFlow()

    fun next() = edit { copy(step = when (step) {
        OnboardingStep.Welcome -> OnboardingStep.Voice
        else -> OnboardingStep.Budget
    }) }
    fun back() = edit { copy(step = when (step) {
        OnboardingStep.Budget -> OnboardingStep.Voice
        else -> OnboardingStep.Welcome
    }) }
    fun skip() = edit { copy(step = OnboardingStep.Budget) }
    fun selectBudget(minor: Long) = edit { copy(setup = setup.copy(dailyLimitMinor = minor), saveFailed = false) }
    fun setPreference(preference: NotificationPreference, enabled: Boolean) = edit {
        copy(setup = when (preference) {
            NotificationPreference.EightyPercent -> setup.copy(alertAtEightyPercent = enabled)
            NotificationPreference.DailySummary -> setup.copy(dailySummary = enabled)
            NotificationPreference.WeeklyReport -> setup.copy(weeklyReport = enabled)
        })
    }
    private fun edit(transform: OnboardingUiState.() -> OnboardingUiState) {
        mutableState.update { if (it.isSaving) it else it.transform() }
    }
    fun finish() {
        val current = mutableState.value
        if (current.isSaving || current.step != OnboardingStep.Budget) return
        mutableState.value = current.copy(isSaving = true, saveFailed = false)
        viewModelScope.launch {
            try {
                complete(current.setup)
                // Stay disabled until the persisted root state removes onboarding.
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (_: Exception) {
                mutableState.update { it.copy(isSaving = false, saveFailed = true) }
            }
        }
    }
}
