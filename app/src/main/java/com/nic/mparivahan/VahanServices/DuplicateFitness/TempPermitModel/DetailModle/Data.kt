package com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.DetailModle

data class Data(
    val allotmentOffice: String,
    val goodsType: Any,
    val natureOfGoods: List<String>,
    val period: Int,
    val periodMode: List<String>,
    val purposeOfJourny: List<String>,
    val regnNo: Any,
    val stateCode: Any,
    val tmConfigurationTempPmt: TmConfigurationTempPmt,
    val validFrom: Any,
    val validUpto: Any,
    val vmServiceType: List<String>
)