package com.nic.mparivahan.DLServicesAuth.Model

import androidx.annotation.Keep

@Keep
data class ServiceCheckPojo(
    val Result: String,
    val allowed: String,
    val status_code: String,
    val status_desc: String
)