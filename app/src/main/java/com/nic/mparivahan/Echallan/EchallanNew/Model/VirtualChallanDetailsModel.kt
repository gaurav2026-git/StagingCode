package com.nic.mparivahan.Echallan.EchallanNew.Model

import androidx.annotation.Keep

@Keep
data class VirtualChallanDetailsModel(
    val statusCode: String,
    val statusDesc: String,
    val result: VirtualChallanResultModel
)
