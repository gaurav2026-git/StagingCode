package com.nic.mparivahan.dlservices.ui.newlearner.DataClass

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
@Keep
data class DrivingSchoolMasterModal(
    @field:SerializedName("drivingSchool_name")
    val drivingSchoolName: String = "",

    @field:SerializedName("drivingSchool_code")
    val drivingSchoolCode: String = "",
)
