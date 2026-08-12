package com.nic.mparivahan.Citizen.Models

import androidx.annotation.Keep


@Keep
data class GetDashboardPojo(
    val contents: ArrayList<Content>,
    val statusCode: String,
    val statusDesc: String
)