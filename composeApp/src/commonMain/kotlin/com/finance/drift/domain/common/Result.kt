package com.finance.drift.domain.common

/**
 * Created by Satyajit on 06/12/26
 **/
sealed interface Result<out T> {
    data class Success<T>(val data: T): Result<T>
    data class Failure(val error: DomainError): Result<Nothing>
}

inline fun <T,R> Result<T>.map(transform: (T) -> R): Result<R> = when(this) {
    is Result.Success -> Result.Success(transform(data))
    is Result.Failure -> this
}