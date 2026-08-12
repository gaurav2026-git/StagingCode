package com.nic.mparivahan.VahanServices.MiscellaneousFeePayment.MFPModel

import androidx.annotation.Keep
@Keep
data class Data(
    val applNo: String?,
    val offCd: Int?,
    val opDt: Long,
    val purCd: Int,
    val regnNo: String?,
    val feeCharge:String?,
    val stateCd: String?
):java.io.Serializable