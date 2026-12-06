package com.finance.drift.domain.auth

/**
 * Created by Satyajit on 06/12/26
 **/
data class User(
    val id: String,
    val email: String?
)

sealed interface SignUpOutcome{
    data object SignIn: SignUpOutcome
    data object ConfirmationEmailSent: SignUpOutcome
}
