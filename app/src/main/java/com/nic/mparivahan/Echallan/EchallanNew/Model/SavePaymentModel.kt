package com.nic.mparivahan.Echallan.EchallanNew.Model

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
import org.jetbrains.annotations.NotNull

@Keep
data class SavePaymentModel(

    @NotNull
    @SerializedName("status")
    val status: String,

    @NotNull
    @SerializedName("message")
    val message: String,

    @NotNull
    @SerializedName("reason")
    val reason: String = "",

    @NotNull
    @SerializedName("pgi_url")
    val pageUrl : String = ""

)
