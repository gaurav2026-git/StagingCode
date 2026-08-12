package com.nic.mparivahan.VahanServices.FancyServices.AvailableFancyModel

import androidx.annotation.Keep

@Keep
data class FancyRto(
    val `data`: List<DataX>,
    val message: String,
    val status: String
)