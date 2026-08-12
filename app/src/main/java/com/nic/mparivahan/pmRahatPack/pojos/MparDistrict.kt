package com.nic.mparivahan.pmRahatPack.pojos

import androidx.annotation.Keep

@Keep
data class MparDistrict(
    val districtLgdCode: String,
    val districtName: String,
    val id: Int,
    val isActive: Int,
    val stateCode: String,
    val stateName: String
)