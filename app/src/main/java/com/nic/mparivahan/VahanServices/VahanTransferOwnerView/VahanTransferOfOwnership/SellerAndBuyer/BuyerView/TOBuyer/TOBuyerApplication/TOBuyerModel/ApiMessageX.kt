package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.BuyerView.TOBuyer.TOBuyerApplication.TOBuyerModel

import androidx.annotation.Keep


@Keep
data class ApiMessageX(
    val developerMessage: String?,
    val message: String?,
    val messageParam: Any?,
    val statusCode: Int,
    val timeStamp: String?
):java.io.Serializable