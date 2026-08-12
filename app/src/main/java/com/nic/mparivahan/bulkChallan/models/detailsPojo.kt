package com.nic.mparivahan.bullChallan.models

import androidx.annotation.Keep

@Keep
data class detailsPojo(
    val result: List<Result>,
    val statusCode: String,
    val statusDesc: String
)