package com.nic.mparivahan.VahanServices.VahanMultiService.FeeModel

import androidx.annotation.Keep


@Keep
data class FeeRequest(
    val purposeCode: ArrayList<Int>,
    val regn_no: String,
    val state_cd: String
)