package com.nic.mparivahan.RC.Model

import androidx.annotation.Keep

@Keep

data class CitizenDocInfo(
    val docCtzId: Long,
    val docId: Long,
    val docNumber: String,
    val docStatus: Int,
    val docType: String
)