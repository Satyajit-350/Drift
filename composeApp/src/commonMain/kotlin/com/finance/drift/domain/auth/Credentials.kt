package com.finance.drift.domain.auth

/** Loose shape check only: something@something.tld. The server is the real judge. */
fun isValidEmail(email: String): Boolean = EMAIL.matches(email.trim())

private val EMAIL = Regex("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")

const val MIN_PASSWORD_LENGTH = 8

/**
 * One point each for: 8+ characters, mixed case, a digit, a symbol (or 14+ characters).
 * Anything under [MIN_PASSWORD_LENGTH] is capped at [Weak].
 */
enum class PasswordStrength {
    Empty, Weak, Fair, Strong, VeryStrong;

    /** Minimum accepted when creating an account. */
    val isAcceptable: Boolean get() = this >= Fair

    companion object {
        fun of(password: String): PasswordStrength {
            if (password.isEmpty()) return Empty
            var score = 0
            if (password.length >= MIN_PASSWORD_LENGTH) score++
            if (password.any(Char::isLowerCase) && password.any(Char::isUpperCase)) score++
            if (password.any(Char::isDigit)) score++
            if (password.any { !it.isLetterOrDigit() } || password.length >= 14) score++
            if (password.length < MIN_PASSWORD_LENGTH) score = minOf(score, 1)
            return entries[score.coerceIn(1, 4)]
        }
    }
}
