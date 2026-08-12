package com.nic.mparivahan.Account.Model

import androidx.annotation.Keep

@Keep


data class otpRegistartionResult(
    val mparCitizenUser: MparCitizenUserX?,
    val `param`: String?,
    val statusCode: String,
    val statusDesc: String
)