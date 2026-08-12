package com.nic.mparivahan.VahanServices.VahanMultiService.BeforePaymentModel

import androidx.annotation.Keep


@Keep
data class AddNomineeDto(
    val applNo: String,
    val nominationDt: String,
    val nomineeName: String,
    val offCd: Int,
    val opdt: String,
    val regnNo: String,
    val relation: Int,
    val stateCd: String
):java.io.Serializable