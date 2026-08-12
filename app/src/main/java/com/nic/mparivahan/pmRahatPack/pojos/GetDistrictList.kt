package com.nic.mparivahan.pmRahatPack.pojos

import androidx.annotation.Keep

@Keep
data class GetDistrictList(
    val mparStateDistrictList: ArrayList<MparStateDistrict>,
    val statusCode: String,
    val statusDesc: String
)