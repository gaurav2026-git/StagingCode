package com.nic.mparivahan.DLServicesAuth.Wrapper.EkycModel

import androidx.annotation.Keep

@Keep
data class eKycResponse(
    val apiMessage: ApiMessage?,
    val `data`: Data?
)