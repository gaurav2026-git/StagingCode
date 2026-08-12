package com.nic.mparivahan.ProfileDetails.Model

import androidx.annotation.Keep


@Keep
data class SaveProfileModel(
    val statusCode: String,
    val statusDesc: String
)