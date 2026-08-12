package com.nic.mparivahan.VahanServices.FancyServices.AllotmentLetterModel

import androidx.annotation.Keep


@Keep
data class AllotmentLetterModel(
    val `data`: String,
    val message: String,
    val status: String
)