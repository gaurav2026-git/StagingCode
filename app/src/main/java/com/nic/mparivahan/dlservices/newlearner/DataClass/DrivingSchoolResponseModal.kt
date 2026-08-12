package com.nic.mparivahan.dlservices.ui.newlearner.DataClass

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class DrivingSchoolResponseModal(
    @field:SerializedName("status_code")
    val statusCode: String = "",

    @field:SerializedName("status_desc")
    val statusDesc: String = "",

    @field:SerializedName("DrivingSchoolMaster")
    val drivingSchoolMasterList : ArrayList<DrivingSchoolMasterModal>? = null
)