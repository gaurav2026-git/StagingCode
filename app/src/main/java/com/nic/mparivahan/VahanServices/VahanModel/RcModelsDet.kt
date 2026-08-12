package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep

@Keep

data class RcModelsDet(
        val nrvDetails: NrvDetails,
        val statusCode: String,
        val statusDesc: String)