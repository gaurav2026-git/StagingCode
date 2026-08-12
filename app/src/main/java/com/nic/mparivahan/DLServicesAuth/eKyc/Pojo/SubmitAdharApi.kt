package com.nic.mparivahan.DLServicesAuth.eKyc.Pojo

import androidx.annotation.Keep

@Keep
data class SubmitAdharApi(
    val alerMessage: Any,
    val statusCode: String,
    val statusDesc: String,
    val ekycId: Long,
)