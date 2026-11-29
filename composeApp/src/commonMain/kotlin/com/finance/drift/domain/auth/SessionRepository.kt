package com.finance.drift.domain.auth

import kotlinx.coroutines.flow.Flow

interface SessionRepository {
    val isSignedIn: Flow<Boolean>

    /** Placeholder until the auth backend exists; the real version will take credentials. */
    suspend fun signIn()
    suspend fun signOut()
}
