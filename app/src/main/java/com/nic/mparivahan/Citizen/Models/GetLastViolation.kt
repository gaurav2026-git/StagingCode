package com.nic.mparivahan.Citizen.Models

import androidx.annotation.Keep


@Keep
data class GetLastViolation(
    val citizenViolation: CitizenViolation,
    val statusCode: String,
    val statusDesc: String
)