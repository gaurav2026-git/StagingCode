package com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftResponse

import androidx.annotation.Keep


@Keep
data class ApiMessage(
    val developerMessage: String?,
    val statusCode: Int,
)