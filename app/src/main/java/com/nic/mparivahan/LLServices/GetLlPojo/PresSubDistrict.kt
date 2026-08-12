package com.nic.mparivahan.LLServices.GetLlPojo

import androidx.annotation.Keep
import java.io.Serializable

@Keep
data class PresSubDistrict(
    val presSubDistCode: String,
    val presSubDistName: String
): Serializable