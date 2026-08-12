package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.ToCommonModel2

import androidx.annotation.Keep

@Keep
data class ApiMessage(
    val developerMessage: Any,
    val message: String,
    val messageParam: Any,
    val statusCode: Int,
    val timeStamp: String
)