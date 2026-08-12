package com.nic.mparivahan.bulkChallan.models

import androidx.annotation.Keep

@Keep
data class bullkchallan(
    val result: ArrayList<ResultBulk>,
    val statusCode: String,
    val statusDesc: String
)