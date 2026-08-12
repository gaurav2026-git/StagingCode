package com.nic.mparivahan.VahanServices.Model

import androidx.annotation.Keep

@Keep

data class PermitDetailDto(
    val appl_no: String,
    val issue_dt: Long,
    val permitCatg: String,
    val permitType: String,
    val permitValidFrom: String,
    val permitValidUpto: String,
    val pmt_catg_code: String,
    val pmt_no: String,
    val pmt_type_code: String,
    val purcd: String,
    val rcpt_no: String,
    val regn_no: String,
    val valid_from: Long,
    val valid_upto: Long
)