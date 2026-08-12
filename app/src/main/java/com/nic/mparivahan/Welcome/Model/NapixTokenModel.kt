package com.nic.mparivahan.Welcome.Model

import androidx.annotation.Keep

@Keep

data class NapixTokenModel(
    val access_token: String,
    val consented_on: Int,
    val expires_in: Int,
    val scope: String,
    val token_type: String
)