package com.finance.drift.domain.auth.usecase

import com.finance.drift.domain.auth.AuthRepository
import com.finance.drift.domain.auth.PasswordStrength
import com.finance.drift.domain.auth.SignUpOutcome
import com.finance.drift.domain.common.DomainError
import com.finance.drift.domain.common.Result

/**
 * Created by Satyajit on 06/12/26
 **/
class SignUpUseCase(private val auth: AuthRepository){
    suspend operator fun invoke(fullName: String, email: String, password: String): Result<SignUpOutcome>{
        if(!PasswordStrength.of(password).isAcceptable) return Result.Failure(DomainError.Auth.WeakPassword)
        return auth.signUp(
            fullName.trim(),
            email.trim().lowercase(),
            password
        )
    }
}