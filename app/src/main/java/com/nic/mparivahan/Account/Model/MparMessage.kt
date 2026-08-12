package com.nic.mparivahan.Account.Model

import androidx.annotation.Keep

@Keep
data class MparMessage(
    val id: Int,
    val isActive: Boolean,
    val isAndroid: Boolean,
    val isIos: Boolean,
    val msgDesc: String,
    val stateCd: String
)