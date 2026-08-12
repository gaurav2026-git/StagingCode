package com.nic.mparivahan.Citizen.Models

import androidx.annotation.Keep


@Keep
data class GetOffenceList(
    val mparOffenceList: ArrayList<MparOffence>,
    val statusCode: String,
    val statusDesc: String
)