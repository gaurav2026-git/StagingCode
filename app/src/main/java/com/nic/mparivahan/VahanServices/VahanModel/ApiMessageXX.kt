package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep
import java.io.Serializable


@Keep
data class ApiMessageXX(
    val developerMessage: String?,
    val message: String?,
    val messageParam: String?,
    val statusCode: Int
):Serializable