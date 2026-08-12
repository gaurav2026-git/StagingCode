package com.nic.mparivahan.VahanServices.DMS.DmsModle

import androidx.annotation.Keep

@Keep

data class UpdateDocResponse(
    val statusCode: String,
    val statusDesc: String
)