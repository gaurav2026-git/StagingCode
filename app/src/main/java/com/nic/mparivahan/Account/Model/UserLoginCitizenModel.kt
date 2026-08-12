package com.nic.mparivahan.Account.Model

import androidx.annotation.Keep


@Keep

data class UserLoginCitizenModel(
    val ctzRecordId: Long,
    val ctzMobile: String,
    val ctzMpinStatus: String,
    val ctzToken: String
)
