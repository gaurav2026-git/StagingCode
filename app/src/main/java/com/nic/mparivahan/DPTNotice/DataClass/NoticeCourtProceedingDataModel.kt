package com.nic.mparivahan.DPTNotice.DataClass

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class NoticeCourtProceedingDataModel(

    @SerializedName("date_of_proceeding")
    val date_of_proceeding: String = "",
    @SerializedName("fine_imposed")
    val fine_imposed : String = "",
    @SerializedName("party_name")
    val party_name : String = ""
)
