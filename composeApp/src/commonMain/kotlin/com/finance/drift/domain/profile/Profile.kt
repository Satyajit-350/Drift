package com.finance.drift.domain.profile

/**
 * Created by Satyajit on 06/12/26
 **/
data class Profile(
    val id: String,
    val fullName: String,
    val currency: String,
    val dailyLimitMinor: Long?
)