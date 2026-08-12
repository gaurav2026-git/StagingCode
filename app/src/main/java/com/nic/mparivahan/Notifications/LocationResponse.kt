package com.nic.mparivahan.Notifications

import androidx.annotation.Keep


@Keep
data class LocationResponse(
        val statusCode: String,
        val statusDesc: String
)