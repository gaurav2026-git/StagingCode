package com.nic.mparivahan.DPTNotice.DataClass

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class NoticeCourtStatusModel(
    @SerializedName("challan_no")
    val challan_no: Int = 0,
    @SerializedName("amount")
    val amount : Int = 0,
    @SerializedName("court_name")
    val court_name : String = "",
    @SerializedName("court_address")
    val court_address : String = "",
    @SerializedName("forword_date")
    val forword_date : String = "",


)
