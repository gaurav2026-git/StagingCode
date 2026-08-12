package com.nic.mparivahan.NewDlScreen.Modal

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class SubmittedDlDetailsModal(
    @field:SerializedName("pincode")
    var pinCd: String,
    @field:SerializedName("gender")
    var gender: String,
    @field:SerializedName("applname")
    val lastName: String,
    @field:SerializedName("applno")
    val applNo: String,
    @field:SerializedName("relation")
    val relation: String,
    @field:SerializedName("bloodGroup")
    val bloodGroup: String,
    @field:SerializedName("dob")
    val dob: String,
    @field:SerializedName("street")
    val street: String,
    @field:SerializedName("houseno")
    val houseNo: String,
    @field:SerializedName("swdname")
    val swdName: String,
    @field:SerializedName("location")
    val location: String,
    @field:SerializedName("applicationDate")
    val applDate: String,
    @field:SerializedName("transactions")
    val transactionList : ArrayList<TransactionListModal>? = null,
    @field:SerializedName("rtoAddress")
    val rtoAddressList : ArrayList<RTOAddressListModal>? = null,

    @field:SerializedName("UC01-E33")
    val idMarkError: String = "",
    @field:SerializedName("UC01-E150")
    val bloodGroupError: String,
    @field:SerializedName("UC06-E2516")
    val fullNameError: String,
    @field:SerializedName("UC32-E43")
    val mobileNumberError: String
)
