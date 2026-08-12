package com.nic.mparivahan.VahanServices.FancyServices.AvailableFancyModel

import androidx.annotation.Keep


@Keep
data class Data(
    val booking_fee: Int,
    val category: String,
    val number_type: String,
    val reg_no: String
)