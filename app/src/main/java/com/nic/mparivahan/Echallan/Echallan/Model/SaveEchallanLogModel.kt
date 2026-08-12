package com.nic.mparivahan.Echallan.Model

import androidx.annotation.Keep

@Keep
data class SaveEchallanLogModel(
    val logCount: Int,
    val statusCode: String,
    val statusDesc: String
)
