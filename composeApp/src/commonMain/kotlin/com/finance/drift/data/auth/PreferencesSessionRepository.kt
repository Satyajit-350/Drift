package com.finance.drift.data.auth

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import com.finance.drift.domain.auth.SessionRepository
import kotlinx.coroutines.flow.map

/**
 * Stores only a signed-in flag. Auth tokens must not go here: this file is unencrypted,
 * so real credentials belong in Keystore/Keychain-backed storage.
 */
class PreferencesSessionRepository(private val store: DataStore<Preferences>) : SessionRepository {
    override val isSignedIn = store.data.map { it[SignedIn] == true }

    override suspend fun signIn() {
        store.edit { it[SignedIn] = true }
    }

    override suspend fun signOut() {
        store.edit { it.remove(SignedIn) }
    }

    private companion object {
        val SignedIn = booleanPreferencesKey("signed_in")
    }
}
