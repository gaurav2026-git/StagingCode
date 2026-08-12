package com.nic.mparivahan.RC

import androidx.annotation.Keep
import com.nic.mparivahan.RC.Model.NrvDetails

@Keep
data class RCModle(
        val nrvDetails: NrvDetails,
        val statusCode: String,
        val statusDesc: String
)