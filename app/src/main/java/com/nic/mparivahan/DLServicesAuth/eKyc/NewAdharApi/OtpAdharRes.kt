package com.nic.mparivahan.DLServicesAuth.eKyc.NewAdharApi

import androidx.annotation.Keep

@Keep
data class OtpAdharRes(
    val dOAuthOTP: DOAuthOTP,
    val dOEkyc: String,
    val ekyid: String,
    val finalxml: String,
    val reason: String,
    val status: String,
    val txnNo: String
)