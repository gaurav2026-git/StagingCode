package com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftResponse

import androidx.annotation.Keep

@Keep
data class DraftResponse(
    val apiMessage: ApiMessage?,
    val `data`: Data?
)