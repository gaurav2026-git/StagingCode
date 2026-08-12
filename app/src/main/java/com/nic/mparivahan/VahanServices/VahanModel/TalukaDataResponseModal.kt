package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep

@Keep
data class TalukaDataResponseModal(
    val regNo: String,
    val stateCd: String,
    val talukaEnabel: Boolean,
    val purCd: String,
    val tmTalukDto: ArrayList<TalukaDtoResponseModal>
)
