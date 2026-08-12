package com.nic.mparivahan.VahanServices.FancyServices.AvailableFancyModel

import androidx.annotation.Keep


@Keep
data class AvailableFancyModel(
    val `data`: List<Data>,
    val message: String,
    val status: String
)