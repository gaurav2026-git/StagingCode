package com.nic.mparivahan.VahanServices.DMS.DmsModle

import androidx.annotation.Keep

@Keep

data class DmsUploadRes(
    val dmsFileDetails: List<DmsFileDetailX>,
    val statusCode: String,
    val statusDesc: String
)