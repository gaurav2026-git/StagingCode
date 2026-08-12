package com.nic.mparivahan.Citizen.Models

import androidx.annotation.Keep


@Keep
data class GetStated(
    val states: ArrayList<Name>,
    val statusCode: String,
    val statusDesc: String
)