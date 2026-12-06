package com.finance.drift.data.profile.mapper

import com.finance.drift.data.profile.dto.ProfileDto
import com.finance.drift.domain.profile.Profile

/**
 * Created by Satyajit on 06/12/26
 **/
fun ProfileDto.toDomain() = Profile(
    id,
    fullName,
    currency,
    dailyLimitMinor
)