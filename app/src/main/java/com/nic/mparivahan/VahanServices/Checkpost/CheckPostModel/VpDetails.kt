package com.nic.mparivahan.Checkpost.CheckPostModel

import androidx.annotation.Keep

@Keep

data class VpDetails(
    val bankCode: String,
    val paymentMode: String
)