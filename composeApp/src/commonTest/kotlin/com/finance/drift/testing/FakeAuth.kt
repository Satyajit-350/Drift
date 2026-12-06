package com.finance.drift.testing

import com.finance.drift.domain.auth.AuthRepository
import com.finance.drift.domain.auth.SessionRepository
import com.finance.drift.domain.auth.SignUpOutcome
import com.finance.drift.domain.auth.User
import com.finance.drift.domain.common.DomainError
import com.finance.drift.domain.common.Result
import kotlinx.coroutines.flow.MutableStateFlow

/**
 * Stands in for Supabase: one object plays both the auth API and the session stream,
 * so signing in here flips [isSignedIn] just like the real session status does.
 */
class FakeAuth(
    var failWith: DomainError? = null,
    var confirmEmail: Boolean = false,
) : AuthRepository, SessionRepository {
    override val isSignedIn = MutableStateFlow(false)
    val signIns = mutableListOf<Pair<String, String>>()
    val signUps = mutableListOf<Triple<String, String, String>>()
    val resets = mutableListOf<String>()

    override suspend fun signIn(email: String, password: String): Result<Unit> {
        signIns += email to password
        return respond(Unit) { isSignedIn.value = true }
    }

    override suspend fun signUp(fullName: String, email: String, password: String): Result<SignUpOutcome> {
        signUps += Triple(fullName, email, password)
        return if (confirmEmail) respond(SignUpOutcome.ConfirmationEmailSent)
        else respond(SignUpOutcome.SignIn) { isSignedIn.value = true }
    }

    override suspend fun sendPasswordReset(email: String): Result<Unit> {
        resets += email
        return respond(Unit)
    }

    override suspend fun signOut(): Result<Unit> = respond(Unit) { isSignedIn.value = false }

    override fun currentUser(): User? = if (isSignedIn.value) User("user-1", signIns.lastOrNull()?.first) else null

    private inline fun <T> respond(value: T, onSuccess: () -> Unit = {}): Result<T> =
        failWith?.let { Result.Failure(it) } ?: Result.Success(value).also { onSuccess() }
}
