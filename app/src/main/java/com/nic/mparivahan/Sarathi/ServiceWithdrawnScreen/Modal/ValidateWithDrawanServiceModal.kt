package com.nic.mparivahan.Sarathi.ServiceWithdrawnScreen.Modal

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class ValidateWithDrawanServiceModal(
    @field:SerializedName("status_code")
    val status_code: String = "",

    @field:SerializedName("status_desc")
    val status_desc: String = "",

    @field:SerializedName("Result")
    val result: ArrayList<ValidateWithDrawnServiceResultModal>
)
