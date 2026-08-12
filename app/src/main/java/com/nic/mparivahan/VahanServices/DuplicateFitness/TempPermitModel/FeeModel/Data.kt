package com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.FeeModel

import androidx.annotation.Keep


@Keep
data class Data(
    val feeDobj: ArrayList<FeeDobj>?,
    val sumOfFee: String?,
    val sumOfFine: String?,
    val sumOfTotal: String?
)