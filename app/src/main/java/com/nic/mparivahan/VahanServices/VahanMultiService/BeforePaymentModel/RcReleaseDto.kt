package com.nic.mparivahan.VahanServices.VahanMultiService.BeforePaymentModel

import androidx.annotation.Keep


@Keep
data class RcReleaseDto(
    val applNo: String,
    val offCd: Int,
    val purCd: Int,
    val regnNo: String,
    val relApprovedBy: String,
    val relFileRefNo: String,
    val relOpDt: String,
    val releaseDt: String,
    val stateCd: String
):java.io.Serializable