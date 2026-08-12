package com.nic.mparivahan.VahanServices.VahanMultiService.FeeModel

import androidx.annotation.Keep


@Keep
data class Fees(
    val feeAmount: Int,
    val feeHeadDescr: String?,
    val fineAmount: Int,
    val purCd: Int,
    val servicecharge: String?,
    val totalAmount: Int,
)