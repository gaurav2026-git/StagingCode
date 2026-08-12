package com.nic.mparivahan.VahanServices.SpecialPermit

import androidx.annotation.Keep

@Keep
data class SpPermitData(
    val allotmentOffice: String? = "",
    val stateCode: String? = "",
    val regnNo: String? = "",
    val periodMode: ArrayList<String>,
    val natureOfGoods: ArrayList<String>,
    val vmServiceType: ArrayList<String>,
    val tmConfigSpecialPermitDetails: SpPermitConfigDetails
)
