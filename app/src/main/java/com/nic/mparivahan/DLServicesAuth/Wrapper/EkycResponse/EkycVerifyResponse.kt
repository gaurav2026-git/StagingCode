package com.nic.mparivahan.DLServicesAuth.Wrapper.EkycResponse

import androidx.annotation.Keep

@Keep
data class EkycVerifyResponse(
    val apiMessage: ApiMessage?,
    val `data`: Data?
)