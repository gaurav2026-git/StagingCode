package com.nic.mparivahan.pmRahatPack.pojos

import androidx.annotation.Keep

@Keep
data class MparStateGro(
    val altEmail: String,
    val altMobile: String,
    val district: String,
    val districtCode: Int,
    val email: String,
    val id: Int,
    val isActive: Int,
    val mobile: String,
    val name: String,
    val stateCode: String
)