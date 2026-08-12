package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.SellerModel

import androidx.annotation.Keep


@Keep
data class ApiMessage(
    val developerMessage: String?,
    val message: String?,
    val messageParam: String?,
    val statusCode: Int?,
    val timeStamp: String?
)