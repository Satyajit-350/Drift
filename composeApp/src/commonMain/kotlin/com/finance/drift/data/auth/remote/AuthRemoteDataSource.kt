package com.finance.drift.data.auth.remote

import com.finance.drift.Platform
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.auth.providers.builtin.Email
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

/**
 * Created by Satyajit on 06/12/26
 **/
class AuthRemoteDataSource(
    private val auth: Auth,
    private val platform: Platform,
){
    suspend fun signIn(email: String, password: String){
        auth.signInWith(Email) {
            this.email = email
            this.password = password
        }
    }

    suspend fun signUp(fullName: String, email: String, password: String): Boolean {
        auth.signUpWith(Email){
            this.email = email
            this.password = password
            // Saved in auth.users.raw_user_meta_data; the profiles trigger copies it into the row.
            data = buildJsonObject {
                put("full_name", fullName)
                put("platform", platform.type)
                put("os_version", platform.osVersion)
            }
        }
        return auth.currentSessionOrNull() != null
    }
    suspend fun sendPasswordReset(email: String) = auth.resetPasswordForEmail(email)
    suspend fun signOut() = auth.signOut()
    fun currentUser() = auth.currentUserOrNull()
    val sessionStatus get() = auth.sessionStatus
}