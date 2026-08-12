package com.nic.mparivahan.DLServicesAuth.eKyc.NewService.NewServPojo

import androidx.annotation.Keep

@Keep
data class EkycImplState(
    val ekycIsRtoCode: String,
    val ekycIsStCode: String,
    val ekycIsStatus: String,
    val ekycIsTrcd: Int
)