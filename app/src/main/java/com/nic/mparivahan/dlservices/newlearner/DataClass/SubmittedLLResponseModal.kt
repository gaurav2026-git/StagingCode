package com.nic.mparivahan.dlservices.newlearner.DataClass

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
@Keep
data class SubmittedLLResponseModal(
    @field:SerializedName("status_code")
    var status_code: String = "",

    @field:SerializedName("status_desc")
    val status_desc : String = "",

    @field:SerializedName("NewLLAcknowledgement")
    val NewLLAcknowledgement : ArrayList<NewLLAcknowledgement>? = null
)
