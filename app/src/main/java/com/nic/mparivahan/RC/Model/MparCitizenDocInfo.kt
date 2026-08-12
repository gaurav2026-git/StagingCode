package com.nic.mparivahan.RC.Model

import androidx.annotation.Keep
import java.io.Serializable

@Keep

data class MparCitizenDocInfo(
    val docCreatedAt: String?,
    val docCtzId: Long,
    val docId: Long,
    val docNumber: String,
    val docStatus: Int,
    val docType: String,
    val docDob: String?,
    val docUpdatedAt: String?
):Serializable