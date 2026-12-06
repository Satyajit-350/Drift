package com.finance.drift.domain.auth.usecase

import com.finance.drift.domain.auth.AuthRepository

/**
 * Created by Satyajit on 06/12/26
 **/

class SignOutUseCase(private val auth: AuthRepository){
    suspend operator fun invoke() = auth.signOut()
}