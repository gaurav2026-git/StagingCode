package com.nic.mparivahan.Echallan.Model

import android.os.Parcelable
import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
import com.nic.mparivahan.Echallan.Echallan.Model.ChallanListOffenceModal
import kotlinx.parcelize.Parcelize
import org.jetbrains.annotations.NotNull
import java.sql.Timestamp

@Keep
@Parcelize
data class SearchChallanResultModel (

    @NotNull
    @SerializedName("owner_name")
    val ownerName : String,
    @NotNull
    @SerializedName("amount")
    val amount : String,
    @NotNull
    @SerializedName("challan_no")
    val challanNo : String,
    @NotNull
    @SerializedName("date_time")
    val dateTime : String,
    @NotNull
    @SerializedName("doc_no")
    val docNo : String,
    @NotNull
    @SerializedName("state_cd")
    val stateCd: String,
    @NotNull
    @SerializedName("dpt_cd")
    val dptCd : String,
    @NotNull
    @SerializedName("pdf_url")
    val pdfUrl : String,
    @NotNull
    @SerializedName("rto_cd")
    val rtoCd : String = "",
    @NotNull
    @SerializedName("payment_eligible")
    val paymentEligible : Int,
    @NotNull
    @SerializedName("status_txt")
    val statusTxt : String = "",
    @NotNull
    @SerializedName("payment_date")
    val paymentDate : String = "",
    @NotNull
    @SerializedName("payment_source")
    val paymentSource : String = "",
    @NotNull
    @SerializedName("transaction_id")
    val transactionId : String = "",
    @NotNull
    @SerializedName("receipt_url")
    val receiptUrl: String = "",
    @NotNull
    @SerializedName("status")
    val challanStatus : String,
    @NotNull
    @SerializedName("vcourt_eligible")
    val vcourt_eligible : Int,
    @NotNull
    @SerializedName("court_status")
    val court_status : Int,
    @NotNull
    @SerializedName("sent_to_vcourt")
    val  sent_to_vcourt : Int,
    @NotNull
    @SerializedName("payment_gateway")
    val paymentGateway: Int,
    @SerializedName("offences")
    val offences : ArrayList<ChallanListOffenceModal> = ArrayList(),
) : Parcelable
