package com.nic.mparivahan.Echallan.EchallanNew.Model

import android.os.Parcelable
import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Keep
@Parcelize
data class ChallanListResultModal(
    @SerializedName("accusedName")
    val accusedName: String = "",
    @SerializedName("challanDocNo")
    val docNo: String = "",
    @SerializedName("dlNo")
    private val _dlNo: String? = null,
    @SerializedName("stateCd")
    val stateCd: String = "",
    @SerializedName("challanNo")
    val challanNo: String = "",
    @SerializedName("challanDate")
    val challanDateTime: String = "",
    @SerializedName("paymentStatus")
    val status: String = "",
    @SerializedName("challanPlace")
    private val _challanPlace: String? = null,
    @SerializedName("offences")
    val offences: ArrayList<ChallanListOffenceModal> = ArrayList(),
    @SerializedName("amount")
    val amount: Int = 0

) : Parcelable {
    val challanPlace: String
        get() = _challanPlace ?: ""

    val dlNo: String
        get() = _dlNo ?: ""
}
