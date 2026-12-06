package com.finance.drift.core.security

import io.github.jan.supabase.auth.SessionManager
import io.github.jan.supabase.auth.user.UserSession
import kotlinx.serialization.json.Json

/**
 * Created by Satyajit on 06/12/26
 **/
class SecureSessionManager(
    private val store: SecureStore,
    private val json: Json = Json { ignoreUnknownKeys = true }
): SessionManager{
    override suspend fun saveSession(session: UserSession) =
        store.put(KEY, json.encodeToString(UserSession.serializer(), session))

    override suspend fun loadSession(): UserSession? =
        store.get(KEY)?.let { runCatching { json.decodeFromString(UserSession.serializer(), it) }.getOrNull() }

    override suspend fun deleteSession() = store.remove(KEY)

    private companion object { const val KEY = "supabase_session" }

}