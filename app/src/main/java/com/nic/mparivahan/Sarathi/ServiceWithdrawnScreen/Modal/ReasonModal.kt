package com.nic.mparivahan.Sarathi.ServiceWithdrawnScreen.Modal

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class ReasonModal(
    @field:SerializedName("status_code")
    val statusCd: String = "",

    @field:SerializedName("status_desc")
    val statusDesc : String = "",

    @field:SerializedName("Result")
    val result: ArrayList<ReasonResultModal>? = null
)
