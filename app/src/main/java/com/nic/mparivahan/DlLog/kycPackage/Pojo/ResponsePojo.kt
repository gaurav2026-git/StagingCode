package com.nic.mparivahan.DlLog.kycPackage.Pojo

import androidx.annotation.Keep

@Keep
data class ResponsePojo(
    val alerMessage: String,
    val statusCode: String,
    val statusDesc: String
)