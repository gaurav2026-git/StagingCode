package com.nic.mparivahan.Echallan.EchallanNew.Model

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class AfterPaymentResponseModal(
    @SerializedName("statusCode")
    val statusCode: String = "",

    @SerializedName("statusDesc")
    val statusDesc: String = "",

    @SerializedName("challanNo")
    val challanNo: String = "",

    @SerializedName("regnNo")
    val regnNo: String = "",

    @SerializedName("transId")
    val transId: String = "",

    @SerializedName("paymentId")
    val paymentId: String = "",

    @SerializedName("amount")
    val amount: String = "",

    @SerializedName("paymentStatus")
    val paymentStatus: String = "",

    @SerializedName("bankRefNo")
    val bankRefNo: String = "",

    @SerializedName("paymentDt")
    val paymentDt: String = "",

    @SerializedName("stateCd")
    val stateCd: String = "",

    @SerializedName("deptType")
    val deptType: Int = 0
)
