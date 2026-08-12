package com.nic.mparivahan.Checkpost.CheckPostModel

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
import com.nic.mparivahan.VahanServices.ApplicationStatusModel.X1

@Keep
data class CheckPostReceiptRequestModel(
    @SerializedName("rcptNo")
    val rcptNo: String



)