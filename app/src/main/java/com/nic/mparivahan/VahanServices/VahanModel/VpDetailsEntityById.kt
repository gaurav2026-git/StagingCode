package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep


@Keep

data class VpDetailsEntityById(
    val rcpt_no: String,
    val transaction_no: String
)