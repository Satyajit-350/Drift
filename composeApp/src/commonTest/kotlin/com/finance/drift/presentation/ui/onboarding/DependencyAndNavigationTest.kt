package com.finance.drift.presentation.ui.onboarding

import com.finance.drift.core.di.appModule
import com.finance.drift.domain.onboarding.*
import com.finance.drift.presentation.navigation.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.test.*
import org.koin.dsl.koinApplication
import org.koin.dsl.module
import kotlin.test.*

@OptIn(ExperimentalCoroutinesApi::class)
class DependencyAndNavigationTest {
    @Test fun koinResolvesViewModelsAndCompletionReplacesRoot() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        val repository = object : OnboardingRepository {
            override val completedSetup = MutableStateFlow<OnboardingSetup?>(null)
            override suspend fun complete(setup: OnboardingSetup) { completedSetup.value = setup }
        }
        val application = koinApplication {
            modules(appModule, module { single<OnboardingRepository> { repository } })
        }
        try {
            val root = application.koin.get<AppViewModel>()
            val onboarding = application.koin.get<OnboardingViewModel>()
            assertSame(repository, application.koin.get<OnboardingRepository>())
            assertEquals(AppDestination.Loading, root.destination.value)
            runCurrent()
            assertEquals(AppDestination.Onboarding, root.destination.value)
            assertEquals(listOf(OnboardingStep.Welcome), onboarding.state.value.backStack)
            onboarding.next()
            assertEquals(listOf(OnboardingStep.Welcome, OnboardingStep.Voice), onboarding.state.value.backStack)
            onboarding.skip()
            assertEquals(OnboardingStep.Budget, onboarding.state.value.backStack.last())
            onboarding.back()
            assertEquals(OnboardingStep.Voice, onboarding.state.value.backStack.last())
            onboarding.next()
            onboarding.finish()
            runCurrent()
            assertEquals(AppDestination.Main, root.destination.value)
        } finally {
            application.close()
            Dispatchers.resetMain()
        }
    }

    @Test fun startupCanRetryAfterReadFailure() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        var failed = true
        val repository = object : OnboardingRepository {
            override val completedSetup = flow {
                if (failed) error("read failed")
                emit(OnboardingSetup())
            }
            override suspend fun complete(setup: OnboardingSetup) = Unit
        }
        try {
            val model = AppViewModel(repository)
            runCurrent()
            assertEquals(AppDestination.LoadError, model.destination.value)
            failed = false
            model.retry()
            assertEquals(AppDestination.Loading, model.destination.value)
            runCurrent()
            assertEquals(AppDestination.Main, model.destination.value)
        } finally { Dispatchers.resetMain() }
    }
}
