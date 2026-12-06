package com.finance.drift.core.security

/**
 * Created by Satyajit on 06/12/26
 **/
interface SecureStore {
    suspend fun get(key: String): String?
    suspend fun put(key: String, value: String)
    suspend fun remove(key: String)
}