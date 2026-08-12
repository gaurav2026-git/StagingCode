package com.nic.mparivahan.bullChallan.models

import androidx.annotation.Keep
import com.nic.mparivahan.bulkChallan.models.MultipleChallan

@Keep
data class IniPaymentReq(
    val address: String,
    val contested: String,
    val deptType: String,
    val grandTotal: String,
    val mobileNumber: String,
    val multipleChallanList: List<MultipleChallan>,
    val ownerName: String,
    val stateCd: String,
    val did: String,
    val mid: String,
    val tid: String,
    val recordId: String
)