package com.nic.mparivahan.Account.Model

import androidx.annotation.Keep


@Keep

data class UserRegisterResult(
    val statusCode: String,
    val statusDesc: String
)