package com.nic.mparivahan.ProfileDetails.Model

import androidx.annotation.Keep


@Keep
data class UpdateCitizenProfile(
    val statusCode: String,
    val statusDesc: String,
    val mparCitizenProfile: MparCitizenProfile
)