package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOBuyer.TOBuyerApplication.TOBuyerSaveToDraftAAdhar.TOSaveToDraftModelAadhar

import androidx.annotation.Keep

@Keep
data class ApiMessage(
    val developerMessage: String?,
    val message: String?,
    val messageParam: Any?,
    val statusCode: Int,
    val timeStamp: String?
)