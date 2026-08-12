package com.nic.mparivahan.dlservices.ui.coa.NewService.UpdateServiceModel

import androidx.annotation.Keep


@Keep

data class Result(
    val Result: List<ResultX>,
    val status_code: String,
    val status_desc: String
)