package com.nic.mparivahan.LLServices.GetLlPojo

import androidx.annotation.Keep
import java.io.Serializable

@Keep
data class DsName(
    val dschoolCode: String,
    val dschoolName: String
): Serializable