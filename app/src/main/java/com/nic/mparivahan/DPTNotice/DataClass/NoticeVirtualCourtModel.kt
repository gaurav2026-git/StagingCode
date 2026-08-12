package com.nic.mparivahan.DPTNotice.DataClass

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class NoticeVirtualCourtModel(
    @SerializedName("code")
    val code : Int = 0,
    @SerializedName("result")
    val result : ArrayList<NoticeCourtStatusModel> = ArrayList(),
    @SerializedName("proceeding_data")
    val proceeding_data : ArrayList<NoticeCourtProceedingDataModel> = ArrayList()
)
