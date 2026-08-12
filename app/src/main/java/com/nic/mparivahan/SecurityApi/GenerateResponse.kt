package com.nic.mparivahan.SecurityApi

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class GenerateResponse(
    @SerializedName("statusCode")
    val statusCode: String,

    @SerializedName("statusDesc")
    val statusDesc: String,

    @SerializedName("data")
    val data: String?
)
