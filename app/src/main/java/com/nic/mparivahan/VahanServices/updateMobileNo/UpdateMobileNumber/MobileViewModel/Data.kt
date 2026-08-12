package com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileNumber.MobileViewModel

import androidx.annotation.Keep

@Keep
data class Data(
    val applNo: String?,
    val authMode: String?,
    val mobileNo: String?,
    val officeCode: Int,
    val openDate: String?,
    val purposeCode: Int,
    val regnNo: String?,
    val stateCode: String?
):java.io.Serializable