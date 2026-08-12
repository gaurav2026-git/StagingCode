package com.nic.mparivahan.LLServices.GetLlPojo

import androidx.annotation.Keep
import java.io.Serializable

@Keep
data class RelationType(
    val relationCode: String,
    val relationDesc: String
): Serializable