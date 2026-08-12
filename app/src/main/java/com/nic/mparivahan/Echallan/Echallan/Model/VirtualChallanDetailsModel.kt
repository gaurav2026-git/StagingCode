package com.nic.mparivahan.Echallan.Model

import androidx.annotation.Keep

@Keep
data class VirtualChallanDetailsModel(
    val status: String,
    val result: VirtualChallanResultModel
)
