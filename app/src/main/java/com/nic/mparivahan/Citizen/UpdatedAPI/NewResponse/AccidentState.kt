package com.nic.mparivahan.Citizen.UpdatedAPI.NewResponse

import androidx.annotation.Keep

@Keep
data class AccidentState(
    val e4Enabled: Int,
    val egovCode: Int,
    val id: Int,
    val isAccident: Boolean,
    val isActive: Int,
    val isAndroid: Boolean,
    val isIos: Boolean,
    val isNgmp: Int,
    val isSentinal: Boolean,
    val isTraffic: Boolean,
    val name: String,
    val s4Enabled: Int,
    val stateCode: String,
    val v4Enabled: Int
)