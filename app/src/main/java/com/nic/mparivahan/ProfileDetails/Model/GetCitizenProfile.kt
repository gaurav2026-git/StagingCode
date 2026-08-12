package com.nic.mparivahan.ProfileDetails.Model

import androidx.annotation.Keep


@Keep
data class GetCitizenProfile(
    val citizenprofileInfo: List<CitizenprofileInfo>,
    val statusCode: String,
    val statusDesc: String
)