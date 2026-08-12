package com.nic.mparivahan.LLServices.GetLlPojo

import androidx.annotation.Keep
import java.io.Serializable

@Keep
data class PermDistrict(
    val permDistCode: String,
    val permDistName: String
): Serializable