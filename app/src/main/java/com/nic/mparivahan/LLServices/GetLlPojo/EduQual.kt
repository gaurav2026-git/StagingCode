package com.nic.mparivahan.LLServices.GetLlPojo

import androidx.annotation.Keep
import java.io.Serializable

@Keep
data class EduQual(
    val qualCode: String,
    val qualDesc: String
): Serializable