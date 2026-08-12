package com.nic.mparivahan.bulkChallan.models

import androidx.annotation.Keep

@Keep
data class Offence(
    val mva: String,
    val mva1: String,
    val offenceId: Int,
    val offenceName: String
)