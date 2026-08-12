package com.nic.mparivahan.Welcome.Model

import androidx.annotation.Keep

@Keep

data class VersionX(
    val versionDesc: String,
    val versionMandate: Boolean,
    val versionNo: Int,
    val versionOs: String,
    val versionUpdatedBy: String
)