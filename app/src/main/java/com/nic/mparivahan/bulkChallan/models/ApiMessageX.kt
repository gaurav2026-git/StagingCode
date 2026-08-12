package com.nic.mparivahan.bulkChallan.models

import androidx.annotation.Keep

@Keep
data class ApiMessageX(
    val developerMessage: String,
    val message: String,
    val messageParam: Any,
    val statusCode: Int
)