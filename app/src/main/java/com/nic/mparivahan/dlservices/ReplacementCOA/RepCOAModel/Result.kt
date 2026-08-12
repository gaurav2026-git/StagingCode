package com.nic.mparivahan.dlservices.ReplacementCOA.RepCOAModel

import androidx.annotation.Keep

@Keep
data class Result(
        val Result: List<ResultX>,
        val status_code: String,
        val status_desc: String,
        val ReqStatus: String
)