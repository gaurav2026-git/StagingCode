package com.nic.mparivahan.Echallan.EchallanNew

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
import org.jetbrains.annotations.NotNull

@Keep
data class UpdateChallanPaymentModel(
        @NotNull
        @SerializedName("status")
        var status: String,

        @NotNull
        @SerializedName("message")
        var message: String,

        @NotNull
        @SerializedName("reason")
        var reason: String,

        @NotNull
        @SerializedName("receipt_url")
        var receiptUrl: String = "",
)


