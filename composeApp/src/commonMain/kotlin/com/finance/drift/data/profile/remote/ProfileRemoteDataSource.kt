package com.finance.drift.data.profile.remote

import com.finance.drift.data.profile.dto.ProfileDto
import io.github.jan.supabase.postgrest.Postgrest

/**
 * Created by Satyajit on 06/12/26
 **/
class ProfileRemoteDataSource(private val postgrest: Postgrest) {
    // Fetching a User Profile
    suspend fun getProfile(userId: String): ProfileDto =
        postgrest.from(TABLE).select {
            filter {
                eq("id", userId)
            }
        }.decodeSingle()

    suspend fun updateDailyLimit(userId: String, minor: Long) {
        postgrest.from(TABLE).update(
            {
                set("daily_limit_minor", minor)
            }
        ){
            filter{
                eq("id", userId)
            }
        }
    }

    private companion object{ const val TABLE = "profiles"}
}