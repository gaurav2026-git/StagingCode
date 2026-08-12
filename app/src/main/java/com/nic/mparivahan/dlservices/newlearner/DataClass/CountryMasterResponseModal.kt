package com.nic.mparivahan.dlservices.ui.newlearner.DataClass

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
@Keep
data class CountryMasterResponseModal(

    @field:SerializedName("country_name")
    val countryName: String = "",

    @field:SerializedName("country_code")
    val countryCode: String = "",
)
