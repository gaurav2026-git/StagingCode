package com.nic.mparivahan.Echallan.EchallanNew.Model

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class ChallanPdfResultModal(
    @SerializedName("pdf_url")
    val pdf_url: String,

    @SerializedName("receipt_url")
    val receipt_url: String,
)
