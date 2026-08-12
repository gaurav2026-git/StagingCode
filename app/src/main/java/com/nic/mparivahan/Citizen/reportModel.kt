package com.nic.mparivahan

import androidx.annotation.Keep

@Keep
data class ReportModel(
    val id: String,
    val date: String,
    val vehicleNo: String,
    val loation: String,
    val status: String
)