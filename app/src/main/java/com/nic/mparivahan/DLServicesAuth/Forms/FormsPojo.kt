package com.nic.mparivahan.DLServicesAuth.Forms

import androidx.annotation.Keep

@Keep
data class FormsPojo(
    val form_report: String,
    val status_code: String,
    val status_desc: String
)