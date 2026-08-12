package com.nic.mparivahan.Echallan.EchallanNew.Model

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class InitiatePaymentResponseModal(

    @SerializedName("statusCode")
    val statusCode: String = "",

    @SerializedName("type")
    val type: String = "",

    @SerializedName("vurl")
    val vurl: String = "",

    @SerializedName("encData")
    val encData: String = "",

    @SerializedName("statusDesc")
    val statusDesc: String = "",

    @SerializedName("pgi_url")
    val pgi_url: String = ""
)
