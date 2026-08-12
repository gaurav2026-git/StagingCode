package com.nic.mparivahan.bullChallan.models

import androidx.annotation.Keep

@Keep
data class OffenceX(
    val mva: String,
    val mva1: String,
    val offenceId: Int,
    val offenceName: String
)