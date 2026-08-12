package com.nic.mparivahan.Echallan.EchallanNew.Model

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class ChallanPdfDataModal(
    /*@SerializedName("status")
    val status: Int,

    @SerializedName("message")
    val message: String = "",

    @SerializedName("results")
    val results: ChallanPdfResultModal,*/

    @SerializedName("statusDesc")
    val statusDesc: String = "",

    @SerializedName("statusCode")
    val statusCode: String = "",

    @SerializedName("challanPrintUrl")
    val challanPrintUrl: String = "",

    @SerializedName("receiptPrintUrl")
    val receiptPrintUrl: String = ""
)
