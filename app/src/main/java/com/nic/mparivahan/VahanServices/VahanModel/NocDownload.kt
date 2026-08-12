package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep

@Keep
data class NocDownload(
    val apiMessage: ApiMessage?,
    val `data`: String?
)