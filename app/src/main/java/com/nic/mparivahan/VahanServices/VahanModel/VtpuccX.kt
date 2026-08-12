package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep


@Keep

data class VtpuccX(
    val op_dt: Long,
    val pucc_centreno: String,
    val pucc_from: Long,
    val pucc_no: String,
    val pucc_upto: Long,
    val vtpuccid: VtpuccidX
)