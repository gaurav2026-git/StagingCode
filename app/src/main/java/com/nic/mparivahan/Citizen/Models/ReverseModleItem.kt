package com.nic.mparivahan.Citizen.Models

import androidx.annotation.Keep

@Keep
data class ReverseModleItem(
    val districtcode: String?,
    val districtname: String?,
    val statecode: String?,
    val statename: String?,
    val district_lgd:String?
)