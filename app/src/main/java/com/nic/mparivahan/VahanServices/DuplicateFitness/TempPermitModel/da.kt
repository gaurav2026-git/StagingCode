package com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class PurCdsForFee(

    @SerializedName("purposeCode")
    val purposeCode: Int,

    @SerializedName("upToDate")
    val upToDate: String
)

@Keep
data class FeeModle(

    @SerializedName("applNo")
    val applNo: String,

    @SerializedName("chasiNo")
    val chasiNo: String,

    @SerializedName("regnNo")
    val regnNo: String,

    @SerializedName("purCdsForFee")
    val purCdsForFee: ArrayList<PurCdsForFee>
)
