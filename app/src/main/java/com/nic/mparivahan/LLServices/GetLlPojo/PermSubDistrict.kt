package com.nic.mparivahan.LLServices.GetLlPojo

import androidx.annotation.Keep
import java.io.Serializable

@Keep
data class PermSubDistrict(
    val permSubDistCode: String,
    val permSubDistName: String
): Serializable