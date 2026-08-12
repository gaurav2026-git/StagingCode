package com.nic.mparivahan.VahanServices.DuplicateFitnessCertificateDownload.DFCModel

import androidx.annotation.Keep


@Keep
data class ApiMessage(
    val developerMessage: String,
    val message: String,
    val messageParam: Any,
    val statusCode: Int
)