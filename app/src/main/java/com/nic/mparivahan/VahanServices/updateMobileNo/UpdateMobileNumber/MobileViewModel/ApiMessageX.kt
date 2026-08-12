package com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileNumber.MobileViewModel

import androidx.annotation.Keep


@Keep
data class ApiMessageX(
    val developerMessage: String?,
    val message: String?,
    val messageParam: Any?,
    val statusCode: Int,
    val timeStamp: String?
)