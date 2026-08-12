package com.nic.mparivahan.LLServices.GetLlPojo

import androidx.annotation.Keep
import java.io.Serializable

@Keep
data class BloodGroup(
    val bloodGroupCode: String,
    val bloodGroupDesc: String
): Serializable