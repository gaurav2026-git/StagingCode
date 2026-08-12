package com.nic.mparivahan.VahanServices.Model

import androidx.annotation.Keep

@Keep

data class Latesttaxdetails(
    val collected_by: String,
    val flag: Any,
    val payment_mode: String,
    val rcpt_dt: Long,
    val regn_no: String,
    val tax_amt: Int,
    val tax_fine: Int,
    val tax_from: Long,
    val tax_mode: String,
    val tax_upto: Long,
    val vtTaxEntityByid: VtTaxEntityByid
)