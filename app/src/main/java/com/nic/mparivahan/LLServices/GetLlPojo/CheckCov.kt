package com.nic.mparivahan.LLServices.GetLlPojo

import androidx.annotation.Keep
import java.io.Serializable

@Keep
data class CheckCov(
    val covAbbrDesc: String,
    val covCode: String
): Serializable