package com.nic.mparivahan.pmRahatPack.pojos

import androidx.annotation.Keep

@Keep
data class MparStateNodal(
    val designation: String?,
    val email: String?,
    val id: Int?,
    val isActive: Int?,
    val landline: String?,
    val mobile: Long?,
    val name: String?,
    val stateCode: String?
)