package com.nic.mparivahan.VahanEkyc.Wrapper.EkycResponse

import androidx.annotation.Keep


@Keep
data class DOAuthOTP(
    val actionErrorCode: String?,
    val email: String?,
    val errorCode: String?,
    val last_four_mobile: String?,
    val mobileverify: Boolean,
    val reason: String?,
    val status: String?,
    val uidtkn: String?
)