package com.finance.drift.presentation.ui.onboarding

import com.finance.drift.presentation.ui.onboarding.state.*
import com.finance.drift.domain.onboarding.*
import com.finance.drift.presentation.ui.onboarding.*
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.*
import kotlin.test.*

@OptIn(ExperimentalCoroutinesApi::class)
class OnboardingTest {
    private class Repository : OnboardingRepository {
        override val completedSetup = MutableStateFlow<OnboardingSetup?>(null)
        var calls = 0
        var fail = false
        override suspend fun complete(setup: OnboardingSetup) {
            calls++
            delay(10)
            if (fail) error("Storage unavailable")
            completedSetup.value = setup
        }
    }

    @Test fun navigationPreservesSelections() {
        val vm = OnboardingViewModel(CompleteOnboardingUseCase(Repository()))
        vm.next()
        assertEquals(OnboardingStep.Voice, vm.state.value.step)
        vm.skip()
        vm.selectBudget(150_000)
        vm.setPreference(NotificationPreference.WeeklyReport, true)
        vm.back()
        assertEquals(OnboardingStep.Voice, vm.state.value.step)
        vm.back()
        assertEquals(OnboardingStep.Welcome, vm.state.value.step)
        vm.skip()
        assertEquals(OnboardingStep.Budget, vm.state.value.step)
        assertEquals(150_000, vm.state.value.setup.dailyLimitMinor)
        assertTrue(vm.state.value.setup.weeklyReport)
    }

    @Test fun rejectsInvalidSetupBeforeWriting() = runTest {
        val repo = Repository()
        val complete = CompleteOnboardingUseCase(repo)
        for (amount in listOf(0L, 19_999L, 250_001L, 21_000L)) {
            assertFailsWith<IllegalArgumentException> { complete(OnboardingSetup(dailyLimitMinor = amount)) }
        }
        assertFailsWith<IllegalArgumentException> { complete(OnboardingSetup(currencyCode = "USD")) }
        assertEquals(0, repo.calls)
    }

    @Test fun failedSaveCanRetryAndRapidTapsSaveOnce() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        try {
            val repo = Repository().apply { fail = true }
            val vm = OnboardingViewModel(CompleteOnboardingUseCase(repo))
            vm.skip()
            vm.selectBudget(200_000)
            vm.setPreference(NotificationPreference.DailySummary, false)
            vm.finish()
            vm.finish()
            assertTrue(vm.state.value.isSaving)
            advanceUntilIdle()
            assertEquals(1, repo.calls)
            assertTrue(vm.state.value.saveFailed)
            assertNull(repo.completedSetup.value)
            assertEquals(200_000, vm.state.value.setup.dailyLimitMinor)
            repo.fail = false
            vm.finish()
            advanceUntilIdle()
            assertEquals(2, repo.calls)
            assertEquals(vm.state.value.setup, repo.completedSetup.value)
            assertFalse(repo.completedSetup.value!!.dailySummary)
        } finally { Dispatchers.resetMain() }
    }
}
