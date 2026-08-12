package com.nic.mparivahan.DLServicesAuth.eKyc.NewAdharApi

import androidx.annotation.Keep

@Keep
data class TokenGeneration(
    val authorization: String,
    val reason: String,
    val serviceId: String,
    val status: String,
    val traceId: String
)