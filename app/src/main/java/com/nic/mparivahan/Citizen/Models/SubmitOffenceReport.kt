package com.nic.mparivahan.Citizen.Models

import androidx.annotation.Keep


@Keep
data class SubmitOffenceReport(
    val statusCode: String,
    val statusDesc: String
)