package com.finance.drift.core.di

import com.finance.drift.core.security.IosSecureStore
import com.finance.drift.core.security.SecureStore
import org.koin.core.module.Module
import org.koin.dsl.module

actual val platformModule: Module = module {
    single<SecureStore> { IosSecureStore() }
}
