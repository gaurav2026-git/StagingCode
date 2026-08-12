package com.nic.mparivahan.NewDlScreen.Modal

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class DrivingSchoolModal(
    @field:SerializedName("status_code")
    val statusCd: String = "",

    @field:SerializedName("status_desc")
    val statusDesc: String = "",

    @field:SerializedName("StateWiseDSList")
    val stateWiseSchoolList: ArrayList<StateWiseDrivingSchoolList>? = null
)
