package com.nic.mparivahan.DLServicesAuth.eKyc.NewService.NewServPojo

import androidx.annotation.Keep

@Keep
data class ServPojo(
    val authRequired: String,
    val ekycCustOptions: Any,
    val ekycImplStates: ArrayList<EkycImplState>,
    val ekycRequired: String,
    val responseMsg: ResponseMsg
)