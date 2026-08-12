package com.nic.mparivahan.bulkChallan.models

import androidx.annotation.Keep

@Keep
data class MultipleChallanX(
    val challanNo: String,
    val offCode: String,
    val regnNo: String
)