package com.nic.mparivahan.Echallan.Echallan.Model

import android.os.Parcelable
import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Keep
@Parcelize
data class ChallanListResultModal(
    @SerializedName("accused_name")
    val accusedName: String = "",
    @SerializedName("doc_no")
    val docNo: String = "",
    @SerializedName("dl_no")
    val dlNo: String = "",
    @SerializedName("state_cd")
    val stateCd: String = "",
    @SerializedName("challan_no")
    val challanNo: String = "",
    @SerializedName("challan_date_time")
    val challanDateTime: String = "",
    @SerializedName("status")
    val status: String = "",
    @SerializedName("challan_place")
    val challanPlace: String = "",
    @SerializedName("offences")
    val offences : ArrayList<ChallanListOffenceModal> = ArrayList(),

) : Parcelable
