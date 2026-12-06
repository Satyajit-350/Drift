package com.finance.drift.data.profile

import com.finance.drift.core.network.safeCall
import com.finance.drift.data.profile.mapper.toDomain
import com.finance.drift.data.profile.remote.ProfileRemoteDataSource
import com.finance.drift.domain.auth.AuthRepository
import com.finance.drift.domain.common.DomainError
import com.finance.drift.domain.profile.Profile
import com.finance.drift.domain.profile.ProfileRepository
import com.finance.drift.domain.common.Result

/**
 * Created by Satyajit on 06/12/26
 **/
class ProfileRepositoryImpl(
    private val remote: ProfileRemoteDataSource,
    private val auth: AuthRepository,
) : ProfileRepository {
    //get from supabase
    override suspend fun getMyProfile(): Result<Profile> {
        val user = auth.currentUser() ?: return Result.Failure(DomainError.Unauthorized)
        return safeCall { remote.getProfile(user.id).toDomain() }
    }
    //update in supabase
    override suspend fun updateDailyLimit(minor: Long): Result<Unit> {
        val user = auth.currentUser() ?: return Result.Failure(DomainError.Unauthorized)
        return safeCall { remote.updateDailyLimit(user.id, minor) }
    }
}