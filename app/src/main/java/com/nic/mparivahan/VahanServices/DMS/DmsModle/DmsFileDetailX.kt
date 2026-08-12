package com.nic.mparivahan.VahanServices.DMS.DmsModle

import androidx.annotation.Keep

@Keep

data class DmsFileDetailX(
    val docCatgId: String,
    val docId: Int,
    val fileName: String,
    val objectId: String,
    val uploaded: Boolean
)