package com.nic.mparivahan.LLServices.GetLlPojo

import androidx.annotation.Keep
import java.io.Serializable

@Keep
data class GetllData(
    val LLDetails: List<LLDetail>,
    val status_code: String,
    val status_desc: String
): Serializable