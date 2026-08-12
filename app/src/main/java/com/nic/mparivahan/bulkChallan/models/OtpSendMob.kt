package com.nic.mparivahan.bulkChallan.models

import androidx.annotation.Keep

@Keep
data class OtpSendMob(
    val apiMessage: ApiMessageX,
    val `data`: DataOtp
)