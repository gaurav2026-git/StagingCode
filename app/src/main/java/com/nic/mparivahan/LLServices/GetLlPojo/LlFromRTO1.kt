package com.nic.mparivahan.LLServices.GetLlPojo

import androidx.annotation.Keep
import java.io.Serializable

@Keep
data class LlFromRTO1(
    val rtoCode: String,
    val rtoName: String
): Serializable