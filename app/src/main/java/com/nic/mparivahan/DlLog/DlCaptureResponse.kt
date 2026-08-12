package com.nic.mparivahan.dlservices.DlLog

import androidx.annotation.Keep

@Keep

data class DlCaptureResponse(
    val logCount: Int,
    val statusCode: String,
    val statusDesc: String
)