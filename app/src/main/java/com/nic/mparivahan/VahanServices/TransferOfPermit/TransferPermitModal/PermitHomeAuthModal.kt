package com.nic.mparivahan.VahanServices.TransferOfPermit.TransferPermitModal

import androidx.annotation.Keep

@Keep
data class PermitHomeAuthModal(
    val regnNo: String = "",
    val previousPermitNo: String = "",
    val perviousAuthNo: String = "",
    val previousAuthFrom: String = "",
    val previousAuthUpto: String = "",
    val purposeCode: Int = 0,
    val previousIssueDate: String = "",
)
