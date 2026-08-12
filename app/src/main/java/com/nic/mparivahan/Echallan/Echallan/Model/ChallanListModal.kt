package com.nic.mparivahan.Echallan.Echallan.Model

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class ChallanListModal(
    @SerializedName("status")
    val status: Int = 0,
    @SerializedName("results")
    val result: ArrayList<ChallanListResultModal> = ArrayList(),
    @SerializedName("total_challan")
    val totalChallan: Int,
    @SerializedName("message")
    val message: String = ""
)
