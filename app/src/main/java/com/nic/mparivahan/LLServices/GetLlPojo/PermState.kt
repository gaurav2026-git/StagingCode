package com.nic.mparivahan.LLServices.GetLlPojo

import androidx.annotation.Keep
import java.io.Serializable

@Keep
data class PermState(
    val permStateCode: String,
    val permStateName: String
): Serializable