package com.nic.mparivahan.VahanServices.DRcModle

import androidx.annotation.Keep

@Keep

data class DMSViewDocModle(
    val fileContent: String,
    val fileExt: String,
    val fileName: String,
    val mimeType: String,
    val statusCode: String,
    val statusDesc: String
)