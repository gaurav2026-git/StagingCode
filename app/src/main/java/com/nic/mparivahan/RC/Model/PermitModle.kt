package com.nic.mparivahan.RC.Model

import androidx.annotation.Keep

@Keep
data class PermitModle(
    val `data`: String,
    val errorCode: String,
    val message: String
)