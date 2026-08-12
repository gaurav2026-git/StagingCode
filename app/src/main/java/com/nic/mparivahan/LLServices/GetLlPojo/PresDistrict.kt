package com.nic.mparivahan.LLServices.GetLlPojo

import androidx.annotation.Keep
import java.io.Serializable

@Keep
data class PresDistrict(
    val presDistCode: String,
    val presDistName: String
): Serializable