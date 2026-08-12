package com.nic.mparivahan.ProfileDetails.ModleRef

import androidx.annotation.Keep


@Keep
data class profiledetails(
    val mparCitizenProfile: mparCitizenProfile,
    val statusCode: String,
    val statusDesc: String
)