package com.nic.mparivahan.bulkChallan.models

import androidx.annotation.Keep

@Keep
data class AfterPaymentResponse(
    val amount: String,
    val bankRefNo: String,
    val challanDetails: List<ChallanDetail>,
    val deptType: Int,
    val paymentDt: String,
    val paymentId: String,
    val paymentStatus: String,
    val stateCd: String,
    val statusCode: String,
    val statusDesc: String,
    val transId: String
)