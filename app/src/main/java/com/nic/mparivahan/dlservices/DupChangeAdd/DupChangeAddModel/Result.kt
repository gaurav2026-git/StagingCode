package com.nic.mparivahan.dlservices.DupChangeAdd.DupChangeAddModel

import androidx.annotation.Keep


@Keep

data class Result(
    val ReqStatus: String,
    val Result: List<ResultX>,
    val status_code: String,
    val status_desc: String
)