package com.finance.drift.presentation.ui.onboarding.state

import com.finance.drift.domain.onboarding.OnboardingSetup

enum class OnboardingStep { Welcome, Voice, Budget }

enum class NotificationPreference { EightyPercent, DailySummary, WeeklyReport }

/** Everything the onboarding screens draw. Only [OnboardingViewModel][com.finance.drift.presentation.ui.onboarding.OnboardingViewModel] creates new copies. */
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
