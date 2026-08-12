package com.nic.mparivahan.LLServices.GetLlPojo

import androidx.annotation.Keep
import java.io.Serializable

@Keep
data class PresCity(
    val presVillCode: String,
    val presVillName: String
): Serializable