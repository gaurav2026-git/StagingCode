package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep

@Keep
data class TalukaDtoResponseModal(
    val code: Int?,
    val distCd: Int?,
    val stateCd: String,
    val descr: String,
    val offCd: Int,
    val ntvOffCd: Int,
)
