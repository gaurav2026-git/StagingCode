package com.nic.mparivahan.Citizen.Models

import androidx.annotation.Keep


@Keep
data class SaveVioFeedBack(
    val statusCode: String,
    val statusDesc: String
)