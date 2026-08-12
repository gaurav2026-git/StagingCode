package com.nic.mparivahan.LLServices.editlearnerlicence.ModalData

import com.google.gson.annotations.SerializedName

data class EditInfoModal(
    @field:SerializedName("status_code")
    val statusCode: String = "",

    @field:SerializedName("status_desc")
    val statusDesc : String = "",

    @field:SerializedName("Result")
    val result: ArrayList<EditInfoResultModal>? =  null
)
