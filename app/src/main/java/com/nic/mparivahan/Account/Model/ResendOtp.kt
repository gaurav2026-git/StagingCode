package com.nic.mparivahan.Account.Model

import androidx.annotation.Keep

@Keep

data class ResendOtp(
    val statusCode: String,
    val statusDesc: String
)