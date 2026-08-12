package com.nic.mparivahan.RC.Model

import androidx.annotation.Keep


@Keep

data class t(
    val nrvDetails: NrvDetailsX,
    val statusCode: String,
    val statusDesc: String
)