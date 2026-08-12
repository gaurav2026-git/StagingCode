package com.nic.mparivahan.VahanEkyc.Wrapper.EkycResponse

import androidx.annotation.Keep


@Keep
data class EkycVerifyResponse(
    val apiMessage: ApiMessage?,
    val `data`: Data?
):java.io.Serializable