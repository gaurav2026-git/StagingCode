package com.nic.mparivahan.Dl.Model

import androidx.annotation.Keep

@Keep

data class DlDetailsResp(
    val dlresponse: Dlresponse,
    val statusCode: String,
    val statusDesc: String
)