package com.nic.mparivahan.Account.Model

import androidx.annotation.Keep


@Keep

data class LogoutModle(
    val statusCode: String,
    val statusDesc: String
)