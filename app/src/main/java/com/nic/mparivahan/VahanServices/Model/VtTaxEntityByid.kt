package com.nic.mparivahan.VahanServices.Model

import androidx.annotation.Keep


@Keep
data class VtTaxEntityByid(
    val off_cd: Int,
    val pur_cd: Int,
    val rcpt_no: String,
    val state_cd: String
)