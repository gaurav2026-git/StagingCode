package com.nic.mparivahan.VahanServices.VahanPaymentModel

import androidx.annotation.Keep

@Keep
data class BeforePaymentNewData(
    val pgiUrl: String,
    val encData: String = "",
    val encryptedData: String = "",
    val paymentMethod: String,
    val transType: String,
)
