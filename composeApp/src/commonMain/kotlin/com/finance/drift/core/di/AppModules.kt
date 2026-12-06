package com.finance.drift.core.di

import com.finance.drift.Platform
import com.finance.drift.getPlatform
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import com.finance.drift.data.auth.AuthRepositoryImpl
import com.finance.drift.data.auth.SupabaseSessionRepository
import com.finance.drift.data.auth.remote.AuthRemoteDataSource
import com.finance.drift.data.preferences.createPreferencesStore
import com.finance.drift.data.onboarding.PreferencesOnboardingRepository
import com.finance.drift.data.profile.ProfileRepositoryImpl
import com.finance.drift.data.profile.remote.ProfileRemoteDataSource
import com.finance.drift.domain.auth.AuthRepository
import com.finance.drift.domain.auth.SessionRepository
import com.finance.drift.domain.auth.usecase.ObserveSessionUseCase
import com.finance.drift.domain.auth.usecase.SendPasswordResetUseCase
import com.finance.drift.domain.auth.usecase.SignInUseCase
import com.finance.drift.domain.auth.usecase.SignOutUseCase
import com.finance.drift.domain.auth.usecase.SignUpUseCase
import com.finance.drift.domain.onboarding.CompleteOnboardingUseCase
import com.finance.drift.domain.onboarding.OnboardingRepository
import com.finance.drift.domain.profile.ProfileRepository
import com.finance.drift.domain.profile.usecase.GetMyProfileUseCase
import com.finance.drift.presentation.navigation.AppViewModel
import com.finance.drift.presentation.ui.auth.AuthViewModel
import com.finance.drift.presentation.ui.onboarding.OnboardingViewModel
import com.finance.drift.presentation.ui.settings.SettingsViewModel
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

/** Supply the platform's private storage path once at application startup. */
fun preferencesModule(filePath: String) = module {
    single<DataStore<Preferences>> { createPreferencesStore(filePath) }
}

val dataModule = module {
    single<Platform> { getPlatform() }
    single<OnboardingRepository> { PreferencesOnboardingRepository(get()) }
    singleOf(::AuthRemoteDataSource)
    singleOf(::ProfileRemoteDataSource)
    single<AuthRepository> { AuthRepositoryImpl(get()) }
    single<SessionRepository> { SupabaseSessionRepository(get()) }
    single<ProfileRepository> { ProfileRepositoryImpl(get(), get()) }
}

val domainModule = module{
    factoryOf(::SignInUseCase)
    factoryOf(::SignUpUseCase)
    factoryOf(::SignOutUseCase)
    factoryOf(::SendPasswordResetUseCase)
    factoryOf(::ObserveSessionUseCase)
    factoryOf(::GetMyProfileUseCase)
    factoryOf(::CompleteOnboardingUseCase)
}

val presentationModule = module {
    viewModelOf(::AppViewModel)
    viewModelOf(::OnboardingViewModel)
    viewModelOf(::AuthViewModel)
    viewModelOf(::SettingsViewModel)
}
