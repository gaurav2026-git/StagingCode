package com.nic.mparivahan.VahanServices.VahanPaymentModel

import androidx.annotation.Keep


@Keep

data class PaymentBeforeUrlResponse(
    val returnUrl: String
)