package com.nic.mparivahan.VahanServices.VahanMultiService.FeeModel

import androidx.annotation.Keep

@Keep
data class FeesResponse(
    val feesList: ArrayList<ArrayList<Fees>>?,
    val regn_no: String,
    val state_cd: String,
    val totalAmount: Int
)