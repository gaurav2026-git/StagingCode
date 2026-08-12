package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep

@Keep

data class ApiMessage(
    val data:String?,
    val developerMessage: String?,
    val message: String?,
    val messageParam: Any?,
    val statusCode: Int
)