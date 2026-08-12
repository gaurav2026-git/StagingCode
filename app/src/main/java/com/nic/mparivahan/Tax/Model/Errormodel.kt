package com.nic.mparivahan.Tax.Model

import androidx.annotation.Keep

@Keep
data class Errormodel(
    val errorDesc: String,
    val errorcode: Int
)