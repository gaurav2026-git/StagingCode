package com.nic.mparivahan.VahanServices.FancyServices.AvailableFancyModel

import androidx.annotation.Keep


@Keep
data class AvailableFancyRequest2(
    val pageNumber: String,
    val pageSize: String,
    val rtoCode: String,
    val stateCode: String
)