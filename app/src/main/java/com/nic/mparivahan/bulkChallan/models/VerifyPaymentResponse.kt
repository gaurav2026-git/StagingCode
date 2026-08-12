package com.nic.mparivahan.bulkChallan.models

import androidx.annotation.Keep

@Keep
data class VerifyPaymentResponse(
    val encData: String,
    val message: String,
    val pgi_url: String,
    val rajkoshResponse: Any,
    val statusCode: String,
    val statusDesc: String,
    val type: String,
    val url: String,
    val vurl: String
)