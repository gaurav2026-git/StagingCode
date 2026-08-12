package com.nic.mparivahan.VahanServices.HTPModel

import androidx.annotation.Keep
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOBuyer.TOBuyerApplication.TOBuyerSaveToDraftAAdhar.TOSaveToDraftModelAadhar.ApiMessage

@Keep
data class HptSearchResponseModal(
    val data: HptDetailsData,
    val apiMessage: ApiMessage
)
