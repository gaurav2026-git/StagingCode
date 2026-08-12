package com.nic.mparivahan.VahanServices.DMS.DmsModle

import androidx.annotation.Keep

@Keep

data class DmsUploadReq(
    val appNo: String,
    val dmsFileDetails: List<DmsFileDetail>,
    val state: String
)