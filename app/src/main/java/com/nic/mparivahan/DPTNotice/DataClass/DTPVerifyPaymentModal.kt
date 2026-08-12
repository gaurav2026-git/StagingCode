package com.nic.mparivahan.DPTNotice.DataClass

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class DTPVerifyPaymentModal(
    @SerializedName("status")
    val status : String = "",
    @SerializedName("message")
    val message : String = "",
    @SerializedName("reason")
    val resason: String = "",
    @SerializedName("pgi_url")
    val pgiUrl : String = "",
)
