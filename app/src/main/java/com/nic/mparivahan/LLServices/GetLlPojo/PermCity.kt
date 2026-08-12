package com.nic.mparivahan.LLServices.GetLlPojo

import androidx.annotation.Keep
import java.io.Serializable

@Keep
data class PermCity(
    val permVillCode: String,
    val permVillName: String
): Serializable