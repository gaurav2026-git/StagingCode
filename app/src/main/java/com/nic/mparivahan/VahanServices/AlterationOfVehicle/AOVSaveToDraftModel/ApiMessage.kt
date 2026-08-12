package com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVSaveToDraftModel

import androidx.annotation.Keep


@Keep
data class ApiMessage(
    val developerMessage: String,
    val message: String,
    val messageParam: Any,
    val statusCode: Int
):java.io.Serializable