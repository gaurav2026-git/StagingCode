package com.nic.mparivahan.Account.Model

import androidx.annotation.Keep

@Keep
data class GetEnableStateModel(
    val states: ArrayList<StateX>,
    val statusCode: String,
    val statusDesc: String
)