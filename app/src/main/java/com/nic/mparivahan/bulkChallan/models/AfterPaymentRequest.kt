package com.nic.mparivahan.bulkChallan.models

import androidx.annotation.Keep

@Keep
data class AfterPaymentRequest(
    val deptType: Int,
    val encData: String,
    val multipleChallanList: List<MultipleChallanX>,
    val pgiType: String,
    val stateCd: String,

    val did: String,
    val mid: String,
    val tid: String,
    val recordId: String
)