package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName


@Keep

data class RtoNameModleItem(
    @SerializedName("dist_cd") val dist_cd: String,
    @SerializedName("email_id") val email_id: String,
    @SerializedName("landline") val landline: String,
    @SerializedName("mobile_no") val mobile_no: String,
    @SerializedName("off_add1") val off_add1: String,
    @SerializedName("off_cd") val off_cd: String,
    @SerializedName("off_name") val off_name: String,
    @SerializedName("off_type_cd") val off_type_cd: String,
    @SerializedName("off_under_cd") val off_under_cd: String,
    @SerializedName("pin_cd") val pin_cd: String,
    @SerializedName("state_cd") val state_cd: String,
    @SerializedName("taluk_cd") val taluk_cd: String,
    @SerializedName("village_cd") val village_cd: String
)
