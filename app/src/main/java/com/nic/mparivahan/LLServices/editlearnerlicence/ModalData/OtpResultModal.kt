package com.nic.mparivahan.LLServices.editlearnerlicence.ModalData

import com.google.gson.annotations.SerializedName

data class OtpResultModal(
    @field:SerializedName("applicationNumber")
    val applicationNumber: String = "",

    @field:SerializedName("mobileNumber")
    val mobileNumber: String = "",

    @field:SerializedName("generatedOTP")
    val generatedOTP: String = "",

    @field:SerializedName("fullName")
    val fullName : String = "",

    @field:SerializedName("error_msg")
    val error_msg : String = ""
)
