package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.SellerModel.ErrorRes

import androidx.annotation.Keep


@Keep
data class ErrorResponse(
    val apiMessage: ApiMessage?,
    val `data`: Data?
)