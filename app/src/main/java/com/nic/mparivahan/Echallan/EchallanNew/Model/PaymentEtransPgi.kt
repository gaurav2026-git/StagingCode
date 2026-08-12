package com.nic.mparivahan.Echallan.EchallanNew.Model

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class PaymentEtransPgi(

    @SerializedName("status")
    val status: Int,

    @SerializedName("type")
    val type: String = "",

    @SerializedName("vurl")
    val vurl: String = "",

    @SerializedName("venData")
    val venData:String = "",

    @SerializedName("message")
    val message: String = "",

    @SerializedName("reason")
    val reason: String = "",

)
