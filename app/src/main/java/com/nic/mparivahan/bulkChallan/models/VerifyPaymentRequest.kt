package com.nic.mparivahan.bulkChallan.models

import androidx.annotation.Keep

@Keep
data class VerifyPaymentRequest(
    val challanAmount: String,
    val challanNo: String,
    val deptType: Int,
    val dp_Cd: String,
    val offCode: String,
    val regnNo: String,
    val stateCd: String,
    val verifyApiName: String,
    val did: String,
    val mid: String,
    val tid: String,
    val recordId: String
)