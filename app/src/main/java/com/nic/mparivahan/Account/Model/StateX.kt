package com.nic.mparivahan.Account.Model

import androidx.annotation.Keep


@Keep

data class StateX(
    val egovCode: Int,
    val id: Int,
    val isActive: Int,
    val logo: Any,
    val name: String,
    val s4Enabled: Int,
    val stateCode: String,
    val v4Enabled: Int
)