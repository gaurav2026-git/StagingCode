package com.nic.mparivahan.dlservices.ui.newlearner.DataClass

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
@Keep
data class BloodGroupResponseModal(
    @field:SerializedName("status_code")
    val statusCode: String = "",

    @field:SerializedName("status_desc")
    val statusDesc: String = "",

    @field:SerializedName("BloodGroupMaster")
    val bloodGroupMasterData : ArrayList<BloodGroupMasterDataModal>? = null
)
