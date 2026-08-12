package com.nic.mparivahan.Account.Model

import androidx.annotation.Keep


@Keep

data class SendOtpResult(
    val `param`: String="  ",
    val recordId: Int,
    val statusCode: String,
    val statusDesc: String
)