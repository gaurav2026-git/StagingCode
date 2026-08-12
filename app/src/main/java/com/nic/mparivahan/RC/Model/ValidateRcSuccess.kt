package com.nic.mparivahan.RC.Model

import androidx.annotation.Keep

@Keep

data class ValidateRcSuccess(
    val statusCode: String,
    val statusDesc: String
)