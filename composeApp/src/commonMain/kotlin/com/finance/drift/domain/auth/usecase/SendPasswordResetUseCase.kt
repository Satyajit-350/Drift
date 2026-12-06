package com.finance.drift.domain.auth.usecase

import androidx.compose.ui.text.toLowerCase
import com.finance.drift.domain.auth.AuthRepository

/**
 * Created by Satyajit on 06/12/26
 **/
class SendPasswordResetUseCase(private val auth: AuthRepository){
    suspend operator fun invoke(email: String) = auth.sendPasswordReset(email.trim().lowercase())
}