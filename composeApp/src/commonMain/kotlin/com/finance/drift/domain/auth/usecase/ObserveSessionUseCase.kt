package com.finance.drift.domain.auth.usecase

import com.finance.drift.domain.auth.SessionRepository
import kotlinx.coroutines.flow.Flow

/**
 * Created by Satyajit on 06/12/26
 **/

class ObserveSessionUseCase(private val session: SessionRepository) {
    operator fun invoke(): Flow<Boolean> = session.isSignedIn
}