package com.nic.mparivahan.Citizen.Models

import androidx.annotation.Keep
import java.io.Serializable


@Keep
data class ItmsStateModle(
    val `data`: ArrayList<DataX>?,
    val status: Int,
    val status_code: Int
):Serializable