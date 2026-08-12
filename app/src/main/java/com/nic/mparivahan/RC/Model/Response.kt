package com.nic.mparivahan.RC.Model

import androidx.annotation.Keep


@Keep

data class Response(
    val nrvDetails: NrvDetails,
    val statusCode: String,
    val statusDesc: String
)