package com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel

import androidx.annotation.Keep
import com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.DetailModle.TmConfigurationTempPmt


@Keep
data class Data(
    val allotmentOffice: String,
    val goodsType: Any,
    val natureOfGoods: ArrayList<String>?,
    val period: Int,
    val periodMode: ArrayList<String>?,
    val purposeOfJourny: ArrayList<String>?,
    val regnNo: Any,
    val stateCode: Any,
    val validFrom: Any,
    val validUpto: Any,
    val vmServiceType: ArrayList<String>?,
    val tmConfigurationTempPmt: TmConfigurationTempPmt?
    ):java.io.Serializable