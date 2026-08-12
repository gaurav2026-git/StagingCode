package com.nic.mparivahan.LLMainScreen.UpdatedFetchDetails

import androidx.annotation.Keep
import java.io.Serializable

@Keep
data class LLDetail(
    val status_code: String,
    val status_desc: String,
    val UC95_E06: String
): Serializable