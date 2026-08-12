package com.nic.mparivahan.VahanServices.TransferOfPermit.TransferPermitModal

import androidx.annotation.Keep

@Keep
data class SurrenderPurposeDetailModal(
    val purCd: Int? = 0,
    val descr: String? = "",
    val feeType: String? = "",
    val inwardAppl: String? = "",
    val amtFromWsdl: Boolean? = false,
    val balanceFee: Boolean? = false
)
