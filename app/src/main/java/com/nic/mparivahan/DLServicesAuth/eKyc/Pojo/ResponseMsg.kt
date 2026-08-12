package com.nic.mparivahan.DLServicesAuth.eKyc.Pojo

import androidx.annotation.Keep

@Keep
data class ResponseMsg(
    val developerMessage: String,
    val message: String,
    val statusCode: Int
)