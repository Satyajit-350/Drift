package com.finance.drift.domain.common

/**
 * Created by Satyajit on 06/12/26
 * Everything the UI may need to explain. Data layer maps library exceptions into these.
 **/
sealed interface DomainError {
    data object Network: DomainError
    data object Timeout: DomainError
    data object Unauthorized: DomainError
    data object RateLimited: DomainError
    data class Unknown(val message: String?): DomainError

    sealed interface Auth: DomainError {
        data object InvalidCredentials: Auth
        data object EmailTaken: Auth
        data object WeakPassword: Auth
        data object EmailNotConfirmed: Auth
    }
}