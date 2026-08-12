package com.nic.mparivahan.Citizen.Models

import androidx.annotation.Keep

@Keep
data class MparOffence(
    val offenceDispName: String,
    val offenceId: Int,
    val offenceChallanId: Int,
    val offenceVchCatg:String

)