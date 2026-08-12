package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep


@Keep

data class DmsAPIModle(
    val statusCode: String,
    val statusDesc: String,
    val uploadDataDto: UploadDataDto
)