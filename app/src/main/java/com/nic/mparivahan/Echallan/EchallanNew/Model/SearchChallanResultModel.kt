package com.nic.mparivahan.Echallan.EchallanNew.Model

import android.os.Parcelable
import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
import com.nic.mparivahan.Echallan.Echallan.Model.ChallanListOffenceModal
import kotlinx.parcelize.Parcelize

@Keep
@Parcelize
data class SearchChallanResultModel (

    @SerializedName("accusedName")
    val ownerName : String = "",
    @SerializedName("amount")
    val amount : String = "",
    @SerializedName("challanNo")
    val challanNo : String = "",
    @SerializedName("challanDate")
    val dateTime : String = "",
    @SerializedName("challanDocNo")
    val docNo : String = "",
    @SerializedName("stateCd")
    val stateCd: String = "",
    @SerializedName("officeCode")
    val dptCd : String = "",
    @SerializedName("pdfUrl")
    val pdfUrl : String? = "",
    @SerializedName("userRtoId")
    val rtoCd : String = "",
    /*@SerializedName("payment_eligible")
    val paymentEligible : Int,*/
    @SerializedName("statusTxt")
    val statusTxt : String = "",
    @SerializedName("paymentDate")
    private val _paymentDate: String? = null,
    /*@SerializedName("payment_date")
    val paymentDate : String = "",*/
    /*@SerializedName("payment_source")
    val paymentSource : String = "",*/
    /*@SerializedName("transaction_id")
    val transactionId : String = "",*/
    /*@SerializedName("receipt_url")
    val receiptUrl: String = "",*/
    @SerializedName("paymentStatus")
    val challanStatus : String = "",
    @SerializedName("vcourtEligibleBtn")
    val vcourt_eligible : Int,
    /*@SerializedName("court_status")
    val court_status : Int,*/
    @SerializedName("sentToVcourt")
    val  sent_to_vcourt : Int,
    /*@SerializedName("payment_gateway")
    val paymentGateway: Int,*/
    @SerializedName("offences")
    val offences : ArrayList<ChallanListOffenceModal> = ArrayList(),
    @SerializedName("paymentEligibility")
    val paymentEligibility: ChallanPaymentEligibilityModal,
    @SerializedName("offCd")
    val offCd: Int,
    @SerializedName("trafficPolice")
    val trafficPolice: String,
    @SerializedName("isContested")
    val isContested: Boolean,
) : Parcelable {
    val paymentDate: String
        get() = _paymentDate ?: ""

}
