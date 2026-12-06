package com.finance.drift.data.profile.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Created by Satyajit on 06/12/26
 **/
@Serializable
data class ProfileDto(
    val id: String,
    @SerialName("full_name") val fullName: String,
    val currency: String,
    @SerialName("daily_limit_minor") val dailyLimitMinor: Long? = null,
)