package com.nic.mparivahan.bulkChallan.models

import androidx.annotation.Keep

@Keep
data class DataOtp(
    val mobileNo: String,
    val otp: String,
    val regNo: String,
    val userId: String
)