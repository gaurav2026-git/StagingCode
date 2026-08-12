package com.nic.mparivahan.VahanServices.CompoundingFee.CompoundModel


import androidx.annotation.Keep

@Keep

data class CompoundRequest(
    val applNo: String?,
    val feeCharge: Double?,
    val officeCode: Int,
    val purposeCode: Int,
    val regnNo: String,
    val stateCode: String
)