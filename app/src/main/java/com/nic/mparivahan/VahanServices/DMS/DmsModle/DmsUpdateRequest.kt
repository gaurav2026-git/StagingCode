package com.nic.mparivahan.VahanServices.DMS.DmsModle

import androidx.annotation.Keep

@Keep

data class DmsUpdateRequest(
    val appNo: String,
    val docKey: String,
    val fileName: String,
    val fileToUpload: String,
    val state: String
)