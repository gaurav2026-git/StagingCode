package com.nic.mparivahan.dlservices.newlearner.DataClass

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class CampResponseModal(
    @field:SerializedName("status_code")
    val status_code: String = "",

    @field:SerializedName("status_desc")
    val status_desc: String = "",

    @field:SerializedName("CampDetails")
    val CampDetails : List<CampDetailsResponseModal> = ArrayList()
)
