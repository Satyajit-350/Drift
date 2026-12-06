package com.finance.drift.core.security

import com.russhwolf.settings.ExperimentalSettingsImplementation
import com.russhwolf.settings.KeychainSettings
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.withContext

/**
 * Created by Satyajit on 06/12/26
 *
 * Stores values in the iOS Keychain, which encrypts them for us. Entries are scoped to
 * [SERVICE] and readable only while the device is unlocked.
 **/
@OptIn(ExperimentalSettingsImplementation::class)
class IosSecureStore : SecureStore {
    private val keychain = KeychainSettings(service = SERVICE)

    override suspend fun get(key: String): String? = withContext(Dispatchers.IO) { keychain.getStringOrNull(key) }

    override suspend fun put(key: String, value: String) = withContext(Dispatchers.IO) { keychain.putString(key, value) }

    override suspend fun remove(key: String) = withContext(Dispatchers.IO) { keychain.remove(key) }

    private companion object {
        const val SERVICE = "com.finance.drift.secure"
    }
}
