package com.nic.mparivahan.LLServices.GetLlPojo

import androidx.annotation.Keep
import java.io.Serializable

@Keep
data class CountryOfBirth(
    val countryOfBirthCode: String,
    val countryOfBirthName: String
): Serializable