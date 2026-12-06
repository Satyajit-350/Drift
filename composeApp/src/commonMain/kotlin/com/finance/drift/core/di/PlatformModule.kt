package com.finance.drift.core.di

import org.koin.core.module.Module

/**
 * Created by Satyajit on 05/12/26
 *
 * Bindings that need platform APIs: Keystore on Android, Keychain on iOS.
 * Provides a [com.finance.drift.core.security.SecureStore].
 **/
expect val platformModule: Module
