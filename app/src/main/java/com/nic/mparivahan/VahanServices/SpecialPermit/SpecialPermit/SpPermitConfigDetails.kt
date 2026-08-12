package com.nic.mparivahan.VahanServices.SpecialPermit

import androidx.annotation.Keep

@Keep
data class SpPermitConfigDetails(
    val permanentPermitValid: Boolean?,
    val maxDaysSpl: Int,
    val maxWeeksSpl: Int,
    val minDaysSpl: Int,
    val minWeeksSpl: Int,
    val passengerListSpl: Boolean
)
