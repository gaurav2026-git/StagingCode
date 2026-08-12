package com.nic.mparivahan.VahanServices.VahanMultiService.BeforePaymentModel

import androidx.annotation.Keep


@Keep
data class RcCanceldto(
    val applNo: String,
    val approvedBy: String,
    val cancelDt: String,
    val fileRefNo: String,
    val offCd: Int,
    val opdt: String,
    val purCd: Int,
    val reason: String,
    val regnNo: String,
    val stateCd: String
):java.io.Serializable