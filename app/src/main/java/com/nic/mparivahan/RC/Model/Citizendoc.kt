package com.nic.mparivahan.RC.Model

import androidx.annotation.Keep

@Keep

data class Citizendoc(
    val citizenDocInfo: CitizenDocInfo,
    val statusCode: String,
    val statusDesc: String
)