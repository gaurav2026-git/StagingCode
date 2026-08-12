package com.nic.mparivahan.Account.Model

import androidx.annotation.Keep

@Keep
data class StateMaster(
    val states: ArrayList<State>,
    val statusCode: String,
    val statusDesc: String
)