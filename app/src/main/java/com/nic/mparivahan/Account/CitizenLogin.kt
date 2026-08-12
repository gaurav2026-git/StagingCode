package com.nic.mparivahan.Account

import androidx.annotation.Keep

@Keep
data class CitizenLogin(
    var ctzRecordId: Int,
    var ctzMobile: String
)

@Keep
data class NewUserIdRequest(
    var citizenLogin: CitizenLogin,
    var recordId: Int,
    var mid: String,
    var cgid: String
)