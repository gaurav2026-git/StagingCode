package com.nic.mparivahan.NewDlScreen.Modal

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class StateWiseDrivingSchoolList(
    @field:SerializedName("drivingSchool_name")
    val name: String = "",

    @field:SerializedName("drivingSchool_code")
    val code: String = ""
)
