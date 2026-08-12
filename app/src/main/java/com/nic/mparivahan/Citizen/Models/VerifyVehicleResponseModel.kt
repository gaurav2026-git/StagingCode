package com.nic.mparivahan.Citizen.Models

import androidx.annotation.Keep


@Keep
data class VerifyVehicleResponseModel(
    val statusCode: String,
    val statusDesc: String
)
