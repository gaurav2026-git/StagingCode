package com.nic.mparivahan.RC.Model

import androidx.annotation.Keep

@Keep

data class CreateVirtualDocModle(
    val statusCode: String,
    val statusDesc: String,
    val citizenDocInfo: CitizenDocInfo
    )