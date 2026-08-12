package com.nic.mparivahan.Echallan.Echallan.Model

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class ChallanPdfDataModal(
    @SerializedName("status")
    val status: Int,

    @SerializedName("message")
    val message: String = "",

    @SerializedName("results")
    val results: ChallanPdfResultModal,
)
