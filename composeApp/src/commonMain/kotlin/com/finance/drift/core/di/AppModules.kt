package com.finance.drift.core.di

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import com.finance.drift.data.preferences.createPreferencesStore
import com.finance.drift.data.onboarding.PreferencesOnboardingRepository
import com.finance.drift.domain.onboarding.OnboardingRepository
import com.finance.drift.domain.onboarding.CompleteOnboardingUseCase
import com.finance.drift.presentation.navigation.AppViewModel
import com.finance.drift.presentation.ui.onboarding.OnboardingViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

/** Supply the platform's private storage path once at application startup. */
fun preferencesModule(filePath: String) = module {
    single<DataStore<Preferences>> { createPreferencesStore(filePath) }
}

val appModule = module {
    single<OnboardingRepository> { PreferencesOnboardingRepository(get()) }
    factory { CompleteOnboardingUseCase(get()) }
    viewModel { AppViewModel(get()) }
    viewModel { OnboardingViewModel(get()) }
}
