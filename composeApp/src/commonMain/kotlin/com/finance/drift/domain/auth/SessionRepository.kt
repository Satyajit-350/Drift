package com.finance.drift.domain.auth

import kotlinx.coroutines.flow.Flow

interface SessionRepository {
    val isSignedIn: Flow<Boolean>
}
