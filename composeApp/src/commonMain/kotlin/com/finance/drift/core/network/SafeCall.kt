package com.finance.drift.core.network

import com.finance.drift.domain.common.DomainError
import com.finance.drift.domain.common.Result
import io.github.jan.supabase.auth.exception.AuthErrorCode
import io.github.jan.supabase.auth.exception.AuthRestException
import io.github.jan.supabase.exceptions.HttpRequestException
import io.github.jan.supabase.exceptions.RestException
import io.ktor.client.plugins.HttpRequestTimeoutException
import kotlin.coroutines.cancellation.CancellationException

/**
 * Created by Satyajit on 06/12/26
 **/
suspend inline fun <T> safeCall(block: () -> T): Result<T> = try{
    Result.Success(block())
} catch (e: CancellationException) {
    throw e                                       // never swallow coroutine cancellation
} catch (e: AuthRestException) {
    Result.Failure(e.toDomainError())
} catch (e: RestException) {                      // Postgrest errors (4xx/5xx)
    Result.Failure(if (e.statusCode == 401 || e.statusCode == 403) DomainError.Unauthorized else DomainError.Unknown(e.error))
} catch (e: HttpRequestTimeoutException) {
    Result.Failure(DomainError.Timeout)
} catch (e: HttpRequestException) {               // io.github.jan.supabase.exceptions — no connection
    Result.Failure(DomainError.Network)
} catch (e: Exception) {
    Result.Failure(DomainError.Unknown(e.message))
}

fun AuthRestException.toDomainError(): DomainError = when (errorCode) {
    AuthErrorCode.InvalidCredentials -> DomainError.Auth.InvalidCredentials
    AuthErrorCode.UserAlreadyExists, AuthErrorCode.EmailExists -> DomainError.Auth.EmailTaken
    AuthErrorCode.WeakPassword -> DomainError.Auth.WeakPassword
    AuthErrorCode.EmailNotConfirmed -> DomainError.Auth.EmailNotConfirmed
    AuthErrorCode.OverRequestRateLimit, AuthErrorCode.OverEmailSendRateLimit -> DomainError.RateLimited
    else -> DomainError.Unknown(message)
}