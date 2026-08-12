package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOSaveToDraftModel

data class ApiMessage(
    val developerMessage: String,
    val message: String,
    val messageParam: Any,
    val statusCode: Int,
    val timeStamp: String
)