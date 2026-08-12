package com.nic.mparivahan.FetchVahanLog.Pojo

import androidx.annotation.Keep

@Keep
data class DltVhnTransaction(
    val logCount: Int,
    val statusCode: String,
    val statusDesc: String
)