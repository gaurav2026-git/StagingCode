package com.nic.mparivahan.LLMainScreen.UpdatedFetchDetails

import androidx.annotation.Keep
import java.io.Serializable

@Keep
data class RTO(
    val RTOCd: String,
    val RTOName: String
): Serializable