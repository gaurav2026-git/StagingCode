package com.nic.mparivahan.pmRahatPack.pojos

import androidx.annotation.Keep

@Keep
data class DistictListApi(
    val mparDistricts: ArrayList<MparDistrict>,
    val statusCode: String,
    val statusDesc: String
)