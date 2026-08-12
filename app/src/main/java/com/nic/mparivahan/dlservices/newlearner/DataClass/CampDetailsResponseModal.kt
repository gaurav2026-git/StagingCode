package com.nic.mparivahan.dlservices.newlearner.DataClass

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class CampDetailsResponseModal(
    @field:SerializedName("cmSuboffcd")
    val cmSuboffcd: String = "",

    @field:SerializedName("cmCampAbbrv")
    val cmCampAbbrv: String = "",

    @field:SerializedName("cmType")
    val cmType: String = "",

    @field:SerializedName("cmRtoCode")
    val cmRtoCode: String = "",

    @field:SerializedName("cmCampCode")
    val cmCampCode: String = "",

    @field:SerializedName("cmServType")
    val cmServType: String = "",

    @field:SerializedName("cmInstituteCode")
    val cmInstituteCode: String = "",

    @field:SerializedName("cmCampDesc")
    val cmCampDesc: String = "",

    @field:SerializedName("cmAddress")
    val cmAddress : String = "",
)
