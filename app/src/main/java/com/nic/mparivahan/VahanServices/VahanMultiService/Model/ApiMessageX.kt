package com.nic.mparivahan.VahanServices.VahanMultiService.Model

import androidx.annotation.Keep


@Keep
data class ApiMessageX(
    val developerMessage: String?,
    val message: String?,
    val messageParam: String?,
    val statusCode: Int
)