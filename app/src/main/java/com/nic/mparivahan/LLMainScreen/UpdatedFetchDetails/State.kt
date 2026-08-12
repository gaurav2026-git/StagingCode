package com.nic.mparivahan.LLMainScreen.UpdatedFetchDetails

import androidx.annotation.Keep
import java.io.Serializable


@Keep
data class State(
    val StateName: String,
    val stCd: String
): Serializable