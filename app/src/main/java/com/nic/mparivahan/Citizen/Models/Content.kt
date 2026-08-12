package com.nic.mparivahan.Citizen.Models

import androidx.annotation.Keep


@Keep
data class Content(
    val recordCount: Int,
    val recordName: String,
    val recordType: Int
)