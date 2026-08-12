package com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.FeeModel

import androidx.annotation.Keep


@Keep
data class FeeDobj(
    val feeAmount: String?,
    val feeHeadDescr: String?,
    val fineAmount: String?,
    val purCd: Int?,
    val totalAmount: String?,
    val servicecharge: String?
    )