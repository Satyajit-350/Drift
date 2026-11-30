package com.finance.drift.core.di

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import com.finance.drift.data.auth.PreferencesSessionRepository
import com.finance.drift.data.preferences.createPreferencesStore
import com.finance.drift.data.onboarding.PreferencesOnboardingRepository
import com.finance.drift.domain.auth.SessionRepository
import com.finance.drift.domain.onboarding.OnboardingRepository
import com.finance.drift.domain.onboarding.CompleteOnboardingUseCase
import com.finance.drift.presentation.navigation.AppViewModel
import com.finance.drift.presentation.ui.auth.AuthViewModel
import com.finance.drift.presentation.ui.onboarding.OnboardingViewModel
import com.finance.drift.presentation.ui.settings.SettingsViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

/** Supply the platform's private storage path once at application startup. */
fun preferencesModule(filePath: String) = module {
    single<DataStore<Preferences>> { createPreferencesStore(filePath) }
}

val appModule = module {
    single<OnboardingRepository> { PreferencesOnboardingRepository(get()) }
    single<SessionRepository> { PreferencesSessionRepository(get()) }
    factory { CompleteOnboardingUseCase(get()) }
    viewModel { AppViewModel(get(), get()) }
    viewModel { OnboardingViewModel(get()) }
    viewModel { AuthViewModel(get()) }
    viewModel { SettingsViewModel(get()) }
}
