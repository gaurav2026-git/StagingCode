package com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVModel

import androidx.annotation.Keep

@Keep

data class AOVModel(
    val apiMessage: ApiMessage,
    val `data`: Data
)