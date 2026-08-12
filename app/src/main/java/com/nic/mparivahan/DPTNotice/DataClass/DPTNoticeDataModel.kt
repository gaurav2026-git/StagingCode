package com.nic.mparivahan.DPTNotice.DataClass

import android.os.Parcelable
import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Keep
@Parcelize
data class DPTNoticeDataModel(
    @SerializedName("offence_name")
    val offence_name: String = "",
    @SerializedName("amount")
    val amount : Int = 0,
    @SerializedName("challan_no")
    val challan_no: Int = 0,
    @SerializedName("status")
    val status: String = "",
    @SerializedName("date_time")
    val date_time : String = "",
    @SerializedName("doc_no")
    val doc_no : String = "",
    @SerializedName("state_cd")
    val state_cd : String = "",
    @SerializedName("rto_cd")
    val rto_cd : Int ,
    @SerializedName("vcourt_eligible")
    val vcourt_eligible : Int,
    @SerializedName("area_name")
    val area_name: String = "",
    @SerializedName("payment_eligible")
    val payment_eligible : Int = 0,
    @SerializedName("status_txt")
    val status_txt : String = "",
    @SerializedName("pdf_url")
    val pdf_url : String = "",
    @SerializedName("owner_name")
    val owner_name: String = "",
) : Parcelable
