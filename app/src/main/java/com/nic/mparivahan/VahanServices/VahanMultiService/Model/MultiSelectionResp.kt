package com.nic.mparivahan.VahanServices.VahanMultiService.Model

import androidx.annotation.Keep


@Keep
data class MultiSelectionResp(
    val apiMessage: ApiMessage?,
    val `data`: Any?
)