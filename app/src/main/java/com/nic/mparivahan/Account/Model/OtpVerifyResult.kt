package com.nic.mparivahan.Account.Model

import androidx.annotation.Keep


@Keep

data class OtpVerifyResult(
        val mparCitizenUser: MparCitizenUser?,
        val `param`: Any?,
        val recordId: Any?,
        val statusCode: String?,
        val statusDesc: String?
)