package com.nic.mparivahan.VahanServices.TransferOfPermit.TransferPermitModal

import androidx.annotation.Keep

@Keep
data class PermitDetailDataModal(
    val vtPermit : VtPermitModal,
    val homeAuth: PermitHomeAuthModal
)
