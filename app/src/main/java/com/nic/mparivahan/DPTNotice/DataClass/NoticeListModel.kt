package com.nic.mparivahan.DPTNotice.DataClass

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class NoticeListModel(
    @SerializedName("code")
    val code: String = "",
    @SerializedName("total_challan")
    val total_challan: Int = 0,
    @SerializedName("data")
    val data: ArrayList<DPTNoticeDataModel> = ArrayList()
)
