package com.nic.mparivahan.Account.Model

import androidx.annotation.Keep

@Keep
data class PopUpResponse(
    val mparMessageList: ArrayList<MparMessage>,
    val statusCode: String,
    val statusDesc: String
)