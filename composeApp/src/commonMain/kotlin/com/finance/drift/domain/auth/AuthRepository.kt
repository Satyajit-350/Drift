package com.finance.drift.domain.auth

import com.finance.drift.domain.common.Result

/**
 * Created by Satyajit on 06/12/26
 **/
interface AuthRepository {
    suspend fun signIn(email: String, password: String): Result<Unit>
    suspend fun signUp(fullName: String, email: String, password: String): Result<SignUpOutcome>
    suspend fun sendPasswordReset(email: String): Result<Unit>
    suspend fun signOut(): Result<Unit>
    fun currentUser(): User?
}