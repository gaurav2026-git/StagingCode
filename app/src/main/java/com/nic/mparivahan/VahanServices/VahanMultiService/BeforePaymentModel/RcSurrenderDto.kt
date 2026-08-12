package com.nic.mparivahan.VahanServices.VahanMultiService.BeforePaymentModel

import androidx.annotation.Keep

@Keep
data class RcSurrenderDto(
    val applNo: String,
    val approvedBy: String,
    val fc: String,
    val fcSno: String,
    val fileRefNo: String,
    val offCd: Int,
    val opDt: String,
    val permit: String,
    val permitSno: String,
    val purCd: Int,
    val rc: String,
    val rcSno: String,
    val reason: String,
    val regnNo: String,
    val stateCd: String,
    val surrDt: String,
    val taxexem: String
):java.io.Serializable