package com.nic.mparivahan.VahanServices.Nominee.NModel

import androidx.annotation.Keep

@Keep

data class NomineeRequest(
    val applNo: String?,
    val nominationDt: String,
    val nomineeName: String,
    val offCd: Int,
    val opdt: String,
    val purCd: Int,
    val regnNo: String,
    val relation: Int,
    val stateCd: String
)