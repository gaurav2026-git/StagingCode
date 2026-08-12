package com.nic.mparivahan.Citizen.UpdatedAPI.NewResponse

import androidx.annotation.Keep

@Keep
data class HospHistory(
    val mparCitizenIrads: ArrayList<MparCitizenIrad>,
    val statusCode: String,
    val statusDesc: String
)