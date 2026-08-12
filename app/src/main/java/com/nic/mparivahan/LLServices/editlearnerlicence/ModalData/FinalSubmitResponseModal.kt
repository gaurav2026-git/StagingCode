package com.nic.mparivahan.LLServices.editlearnerlicence.ModalData

import com.google.gson.annotations.SerializedName

data class FinalSubmitResponseModal(
    @field:SerializedName("status_code")
    val status_code: String = "",
    @field:SerializedName("status_desc")
    val status_desc: String = ""
)
