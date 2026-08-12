package com.nic.mparivahan.Welcome.Model

import androidx.annotation.Keep

@Keep

data class Version(
    val statusCode: String,
    val statusDesc: String,
    val version: VersionX?,
)


