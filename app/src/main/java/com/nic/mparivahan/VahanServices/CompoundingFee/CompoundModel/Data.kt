package com.nic.mparivahan.VahanServices.CompoundingFee.CompoundModel

import com.nic.mparivahan.VahanServices.CompoundingFee.ComModle.Fees


import androidx.annotation.Keep

@Keep

data class Data(
    val applNo: String?,
    val officeCode: String?,
    val purposeCode: String?,
    val regnNo: String?,
    val stateCode: String?,
    val feeCharge:String?,
    val feesList: ArrayList<Fees>?

)