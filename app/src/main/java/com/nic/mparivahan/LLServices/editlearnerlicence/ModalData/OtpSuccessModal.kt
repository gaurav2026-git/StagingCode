package com.nic.mparivahan.LLServices.editlearnerlicence.ModalData

import com.google.gson.annotations.SerializedName

data class OtpSuccessModal(

    @field:SerializedName("status_code")
    val statusCode: String = "",

    @field:SerializedName("status_desc")
    val statusDesc : String = "",

    @field:SerializedName("Result")
    val result: ArrayList<OtpResultModal>? =  null
)
