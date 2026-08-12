package com.nic.mparivahan.DLServicesAuth.eKyc.Pojo

import androidx.annotation.Keep

@Keep
data class CheckByState(
    val authRequired: String,
    val ekycCustOptions: Any,
    val ekycRequired: String,
    val responseMsg: ResponseMsg
)