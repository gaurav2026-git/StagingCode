package com.nic.mparivahan.Citizen.Models

import androidx.annotation.Keep


@Keep
data class GetLastAccident(
    val mparCitizenAccident: MparCitizenAccidentX,
    val statusCode: String,
    val statusDesc: String
)