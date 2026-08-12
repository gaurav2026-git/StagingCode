package com.nic.mparivahan.DLServicesAuth.eKyc.NewAdharApi

import androidx.annotation.Keep

@Keep
data class DOAuthOTP(
    val actionErrorCode: Any,
    val email: Any,
    val errorCode: Any,
    val last_four_mobile: String,
    val mobileverify: Boolean,
    val reason: Any,
    val status: String,
    val uidtkn: Any
)