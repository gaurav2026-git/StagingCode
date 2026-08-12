package com.nic.mparivahan.bullChallan.models

import androidx.annotation.Keep

@Keep
data class PaymentEligibility(
    val paymentEligible: Int,
    val payment_gateway: Int
)