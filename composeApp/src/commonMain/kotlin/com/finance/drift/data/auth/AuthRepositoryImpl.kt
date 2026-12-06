package com.finance.drift.data.auth

import com.finance.drift.core.network.safeCall
import com.finance.drift.data.auth.remote.AuthRemoteDataSource
import com.finance.drift.domain.auth.AuthRepository
import com.finance.drift.domain.auth.SignUpOutcome
import com.finance.drift.domain.auth.User
import com.finance.drift.domain.common.Result

/**
 * Created by Satyajit on 06/12/26
 **/
class AuthRepositoryImpl(private val remote: AuthRemoteDataSource): AuthRepository {

    override suspend fun signIn(
        email: String,
        password: String
    ): Result<Unit> {
        return safeCall { remote.signIn(email, password) }
    }

    override suspend fun signUp(
        fullName: String,
        email: String,
        password: String
    ): Result<SignUpOutcome> {
        return safeCall {
            if(remote.signUp(fullName, email, password)) SignUpOutcome.SignIn else SignUpOutcome.ConfirmationEmailSent
        }
    }

    override suspend fun sendPasswordReset(email: String): Result<Unit> {
        return safeCall {
            remote.sendPasswordReset(email)
        }
    }

    override suspend fun signOut(): Result<Unit> {
        return safeCall {
            remote.signOut()
        }
    }

    override fun currentUser(): User? {
        return remote.currentUser()?.let { User(it.id, it.email) }
    }

}