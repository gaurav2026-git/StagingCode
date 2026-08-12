package com.nic.mparivahan.VahanServices.DMS.DmsModle

import androidx.annotation.Keep

@Keep

data class DmsFileDetail(
    val apiFile: String,
    val docCatgId: String,
    val docId: String,
    val fileName: String,
    val uploaded: Boolean
)