package com.finance.drift.domain.profile

import com.finance.drift.domain.common.Result

/**
 * Created by Satyajit on 06/12/26
 **/

interface ProfileRepository {
    suspend fun getMyProfile(): Result<Profile>
    suspend fun updateDailyLimit(minor: Long): Result<Unit>
}