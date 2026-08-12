package com.nic.mparivahan.ProfileDetails.Model

import androidx.annotation.Keep


@Keep
data class FetchProfileImgResponseModel(
    val statusCode: String,
    val statusDesc: String,
    val ctzImage: String
)
