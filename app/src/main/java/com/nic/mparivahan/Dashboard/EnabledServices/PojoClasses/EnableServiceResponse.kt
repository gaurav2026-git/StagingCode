package com.nic.mparivahan.Dashboard.EnabledServices.PojoClasses

import androidx.annotation.Keep


@Keep
data class EnableServiceResponse(
    val enabledservice: ArrayList<Enabledservice>,
    val statusCode: String,
    val statusDesc: String
)

