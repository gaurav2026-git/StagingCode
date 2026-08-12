package com.nic.mparivahan.Echallan.EchallanNew.Model

import androidx.annotation.Keep

@Keep
data class UpdateLogModel(
    val logCount: Int,
    val statusCode: String,
    val statusDesc: String
)
