package com.nic.mparivahan.VahanServices.eSign.ModelEsign

import androidx.annotation.Keep


@Keep
data class esignModel(
    val apiMessage: ApiMessage,
    val `data`: String
)