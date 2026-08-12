package com.nic.mparivahan.DLServicesAuth.eKyc.NewAdharApi

import androidx.annotation.Keep

@Keep
data class NewAdharResponse(
    val dOAuthOTP: Any,
    val dOEkyc: DOEkyc,
    val ekyid: Any,
    val finalxml: String,
    val reason: Any,
    val status: String,
    val txnNo: Any
)