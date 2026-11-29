package com.finance.drift.domain.onboarding

import kotlinx.coroutines.flow.Flow

data class OnboardingSetup(
    val dailyLimitMinor: Long = 100_000,
    val currencyCode: String = "INR",
    val alertAtEightyPercent: Boolean = true,
    val dailySummary: Boolean = true,
    val weeklyReport: Boolean = false,
)

interface OnboardingRepository {
    /** Null means onboarding has not been completed. */
    val completedSetup: Flow<OnboardingSetup?>
    suspend fun complete(setup: OnboardingSetup)
}

class CompleteOnboardingUseCase(private val repository: OnboardingRepository) {
    suspend operator fun invoke(setup: OnboardingSetup) {
        require(setup.currencyCode == "INR")
        require(setup.dailyLimitMinor in 20_000L..250_000L)
        require(setup.dailyLimitMinor % 5_000L == 0L)
        repository.complete(setup)
    }
}
