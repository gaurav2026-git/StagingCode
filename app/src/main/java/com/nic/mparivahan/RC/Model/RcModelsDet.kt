package com.nic.mparivahan.RC.Model

import androidx.annotation.Keep

@Keep

data class RcModelsDet(
        var nrvDetails: NrvDetails,
        val statusCode: String,
        val statusDesc: String)