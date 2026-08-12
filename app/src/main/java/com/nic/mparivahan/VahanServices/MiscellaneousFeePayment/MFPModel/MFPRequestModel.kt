package com.nic.mparivahan.VahanServices.MiscellaneousFeePayment.MFPModel

import androidx.annotation.Keep

@Keep

data class MFPRequestModel(
    val applNo: String?,
    val feeCharge: Double,
    val officeCode: Int,
    val purposeCode: Int,
    val regnNo: String,
    val stateCode: String
)