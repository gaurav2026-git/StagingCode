package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep

@Keep

data class VahanValidateError(
    val errorcode: Int,
    val errorDesc: String
)
