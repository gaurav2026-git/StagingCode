package com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVSaveToDraftModel

import androidx.annotation.Keep


@Keep
data class AOVSaveToDraftReponse(
    val apiMessage: ApiMessage?,
    val `data`: Data?
):java.io.Serializable