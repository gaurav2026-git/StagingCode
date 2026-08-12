package com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.CalculateValidity

import androidx.annotation.Keep


@Keep
data class CalValidity(
    val apiMessage: ApiMessage,
    val `data`: Data
)