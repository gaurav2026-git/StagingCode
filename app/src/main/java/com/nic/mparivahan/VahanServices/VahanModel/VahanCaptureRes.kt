package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep

@Keep

data class VahanCaptureRes(
    val logCount: Int,
    val statusCode: String,
    val statusDesc: String
)