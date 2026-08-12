package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOPurposeData.TOPurposeResponseData

import androidx.annotation.Keep


@Keep
data class Data(
    val code: Int,
    val description: String?,
    val stateCode: String?
)