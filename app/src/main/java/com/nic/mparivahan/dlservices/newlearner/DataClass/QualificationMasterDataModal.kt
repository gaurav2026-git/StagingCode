package com.nic.mparivahan.dlservices.ui.newlearner.DataClass

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
@Keep
data class QualificationMasterDataModal(
    @field:SerializedName("qualification_name")
    val qualificationName: String = "",

    @field:SerializedName("qualification_code")
    val qualificationCode: String = "",
)
