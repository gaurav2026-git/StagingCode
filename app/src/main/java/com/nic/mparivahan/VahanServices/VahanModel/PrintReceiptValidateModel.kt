package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep


@Keep

data class PrintReceiptValidateModel(
    val errorDesc: String,
    val errorcode: Int
)