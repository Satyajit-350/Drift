package com.finance.drift.domain.profile.usecase

import com.finance.drift.domain.profile.ProfileRepository

/**
 * Created by Satyajit on 06/12/26
 **/
class GetMyProfileUseCase(private val repo: ProfileRepository) {
    suspend operator fun invoke() = repo.getMyProfile()
}