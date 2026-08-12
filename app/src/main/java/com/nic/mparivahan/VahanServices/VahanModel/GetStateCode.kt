package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep


@Keep

data class GetStateCode(
    val offCd: Int,
    val stateCd: String,
    val errorcode: String?,
    val errorDesc: String?
    )