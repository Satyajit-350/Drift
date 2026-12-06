package com.finance.drift.domain.auth.usecase

import com.finance.drift.domain.auth.AuthRepository
import com.finance.drift.domain.common.Result

/**
 * Created by Satyajit on 06/12/26
 **/

class SignInUseCase(private val auth: AuthRepository){
    suspend operator fun invoke(email: String, password: String): Result<Unit> = auth.signIn(email.trim().lowercase(), password)
}