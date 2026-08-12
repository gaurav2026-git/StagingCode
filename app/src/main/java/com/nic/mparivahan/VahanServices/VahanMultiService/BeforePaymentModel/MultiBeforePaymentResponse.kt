package com.nic.mparivahan.VahanServices.VahanMultiService.BeforePaymentModel

import androidx.annotation.Keep


@Keep
data class MultiBeforePaymentResponse(
    val pgiUrl: String,
    val encData: String,
    val encryptedData: String,
    val paymentMethod: String,
    val transType: String
) : java.io.Serializable