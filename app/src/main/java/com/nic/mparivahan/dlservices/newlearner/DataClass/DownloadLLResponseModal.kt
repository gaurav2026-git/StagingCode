package com.nic.mparivahan.dlservices.newlearner.DataClass

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
@Keep
data class DownloadLLResponseModal(
    @field:SerializedName("status_code")
    val status_code: String = "",

    @field:SerializedName("status_desc")
    val status_desc: String = "",

    @field:SerializedName("LLPrintStatus")
    val LLPrintStatus: String = ""
)
