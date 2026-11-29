package com.finance.drift.core.di

import org.koin.core.context.startKoin

/** Platform entry points call this once per process, before creating Compose UI. */
fun initKoin(preferencesPath: String) = startKoin {
    modules(preferencesModule(preferencesPath), appModule)
}
