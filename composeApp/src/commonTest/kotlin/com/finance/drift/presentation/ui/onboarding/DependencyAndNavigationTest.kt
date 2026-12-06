package com.finance.drift.presentation.ui.onboarding

import com.finance.drift.presentation.ui.onboarding.state.*
import com.finance.drift.core.di.domainModule
import com.finance.drift.core.di.presentationModule
import com.finance.drift.domain.auth.AuthRepository
import com.finance.drift.domain.auth.SessionRepository
import com.finance.drift.domain.onboarding.*
import com.finance.drift.presentation.navigation.*
import com.finance.drift.presentation.ui.auth.AuthViewModel
import com.finance.drift.presentation.ui.settings.SettingsViewModel
import com.finance.drift.testing.FakeAuth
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
    @Test fun koinResolvesViewModelsAndFlowsReplaceTheRoot() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        val repository = object : OnboardingRepository {
            override val completedSetup = MutableStateFlow<OnboardingSetup?>(null)
            override suspend fun complete(setup: OnboardingSetup) { completedSetup.value = setup }
        }
        val session = FakeAuth()
        // Real use cases and view models; the data layer (Supabase) is replaced by fakes.
        val application = koinApplication {
            modules(domainModule, presentationModule, module {
                single<OnboardingRepository> { repository }
                single<SessionRepository> { session }
                single<AuthRepository> { session }
            })
        }
        try {
            val root = application.koin.get<AppViewModel>()
            val onboarding = application.koin.get<OnboardingViewModel>()
            val auth = application.koin.get<AuthViewModel>()
            val settings = application.koin.get<SettingsViewModel>()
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
            assertEquals(AppDestination.Auth, root.destination.value)
            auth.setEmail("arjun@spend.app")
            auth.setPassword("secret")
            auth.signIn()
            runCurrent()
            assertEquals(AppDestination.Main, root.destination.value)
            settings.signOut()
            runCurrent()
            assertEquals(AppDestination.Auth, root.destination.value)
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
            val model = AppViewModel(repository, FakeAuth().apply { isSignedIn.value = true })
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
