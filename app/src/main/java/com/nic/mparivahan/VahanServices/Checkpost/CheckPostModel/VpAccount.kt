package com.nic.mparivahan.Checkpost.CheckPostModel

import androidx.annotation.Keep

@Keep

data class VpAccount(
    val fees: Double,
    val fine: Double,
    val purCd: Int,
    val purCdName: String
)