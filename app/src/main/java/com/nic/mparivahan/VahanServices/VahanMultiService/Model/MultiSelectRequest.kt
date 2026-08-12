package com.nic.mparivahan.VahanServices.VahanMultiService.Model

import androidx.annotation.Keep

@Keep
data class MultiSelectRequest(
    val applNo: String,
    val officeCode: Int,
    val openDate: String,
    val purposeCode: ArrayList<String>,
    val regnNo: String,
    val stateCode: String
)