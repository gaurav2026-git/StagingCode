package com.nic.mparivahan.VahanServices.VahanMultiService.BeforePaymentModel

import androidx.annotation.Keep


@Keep
data class MiscellaneousDto(
    val feeCharge: Int,
    val officeCode: Int,
    val purposeCode: Int,
    val regnNo: String,
    val stateCode: String
):java.io.Serializable