package com.nic.mparivahan.LLServices.GetLlPojo

import androidx.annotation.Keep
import java.io.Serializable

@Keep
data class PresState(
    val presStateCode: String,
    val presStateName: String
): Serializable