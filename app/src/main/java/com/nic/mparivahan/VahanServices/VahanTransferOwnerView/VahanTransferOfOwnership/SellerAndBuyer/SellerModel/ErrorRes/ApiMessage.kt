package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.SellerModel.ErrorRes

import androidx.annotation.Keep


@Keep
data class ApiMessage(
    val developerMessage: String?,
    val message: String?,
    val messageParam: Any?,
    val statusCode: Int,
    val timeStamp: String?
)