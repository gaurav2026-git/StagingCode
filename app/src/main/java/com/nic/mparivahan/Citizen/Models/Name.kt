package com.nic.mparivahan.Citizen.Models

import androidx.annotation.Keep


@Keep
data class Name(
    val name: String,
    val stateCode: String,
    val isSentinal: Boolean,

    )