package com.finance.drift.core.di

import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration

/**
 * Platform entry points call this once per process, before creating Compose UI.
 * [platformConfig] lets Android register its Context via `androidContext(...)`.
 */
fun initKoin(preferencesPath: String, platformConfig: KoinAppDeclaration = {}) = startKoin {
    platformConfig()
    modules(preferencesModule(preferencesPath), platformModule, networkModule, dataModule, domainModule, presentationModule)
}
