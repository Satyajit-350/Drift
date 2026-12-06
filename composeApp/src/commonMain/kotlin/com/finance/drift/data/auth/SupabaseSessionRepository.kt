package com.finance.drift.data.auth

import com.finance.drift.data.auth.remote.AuthRemoteDataSource
import com.finance.drift.domain.auth.SessionRepository
import io.github.jan.supabase.auth.status.SessionStatus
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filterNot
import kotlinx.coroutines.flow.map

/**
 * Created by Satyajit on 06/12/26
 **/
class SupabaseSessionRepository (remote : AuthRemoteDataSource): SessionRepository {
    override val isSignedIn: Flow<Boolean> = remote.sessionStatus
        .filterNot { it is SessionStatus.Initializing }
        .map { status ->
            when(status){
                is SessionStatus.Authenticated -> true
                is SessionStatus.Initializing -> false
                is SessionStatus.NotAuthenticated -> false
                is SessionStatus.RefreshFailure -> true
            }
        }.distinctUntilChanged()

}