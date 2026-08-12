package com.nic.mparivahan.dlservices.ui.newlearner.DataClass

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class BloodGroupMasterDataModal(
    @field:SerializedName("bloodGroup_code")
    val bloodGroupCode: String = "",

    @field:SerializedName("bloodGroup_name")
    val bloodGroupName: String = "",

    @field:SerializedName("UC01-E232")
    val masterNotAvailable: String = "",
)
