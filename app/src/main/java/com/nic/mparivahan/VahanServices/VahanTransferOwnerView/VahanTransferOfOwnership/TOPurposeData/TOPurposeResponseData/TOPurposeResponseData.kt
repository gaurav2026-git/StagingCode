package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOPurposeData.TOPurposeResponseData

import androidx.annotation.Keep


@Keep
data class TOPurposeResponseData(
    val apiMessage: ApiMessage?,
    val `data`: ArrayList<Data>?
)