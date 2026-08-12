package com.nic.mparivahan.LLServices.editlearnerlicence.ModalData

import com.google.gson.annotations.SerializedName

data class EditInfoResultModal(

    @field:SerializedName("reference")
    val reference : String,

    @field:SerializedName("applicationNumber")
    val applicationNumber: String,

    @field:SerializedName("mobileNumber")
    val mobileNumber: String,

    @field:SerializedName("fullName")
    val fullName: String,

    @field:SerializedName("transactionCode")
    val transactionCode: String,

    @field:SerializedName("fatherFullName")
    val fatherFullName: String,

    @field:SerializedName("rtoCode")
    val rtoCode: String,

    @field:SerializedName("error_msg")
    val errorMsg: String = ""
)
