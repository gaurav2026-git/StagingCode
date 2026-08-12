package com.nic.mparivahan.bulkChallan.models

import androidx.annotation.Keep

@Keep
data class ChallanDetail(
    val challanNo: String,
    val regnNo: String
)