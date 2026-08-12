package com.nic.mparivahan.DLServicesAuth.Model.CustomState

import androidx.annotation.Keep


@Keep

data class CustomState(
    val customSt: ArrayList<CustomSt>,
    val status_code: String,
    val status_desc: String
)