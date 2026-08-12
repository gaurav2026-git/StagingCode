package com.nic.mparivahan.LLServices.GetLlPojo

import androidx.annotation.Keep
import java.io.Serializable

@Keep
data class Covcd(
    val dschoolCovCode: String,
    val dschoolCovName: String
): Serializable