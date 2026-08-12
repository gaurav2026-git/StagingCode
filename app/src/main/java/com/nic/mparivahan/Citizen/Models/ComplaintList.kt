package com.nic.mparivahan.Citizen.Models

import androidx.annotation.Keep


@Keep
data class ComplaintList(
    val citizenViolations: ArrayList<MparCitizenViolationX>,
    val statusCode: String,
    val statusDesc: String
)