package com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.CalculateValidity

import androidx.annotation.Keep


@Keep
data class Data(
    val allotmentOffice: Any?,
    val goodsType: Any?,
    val natureOfGoods: Any?,
    val period: Int?,
    val periodMode: Any?,
    val purposeOfJourny: Any?,
    val regnNo: Any?,
    val stateCode: Any?,
    val tmConfigurationTempPmt: Any?,
    val validFrom: Any?,
    val validUpto: String?,
    val vmServiceType: Any?
)