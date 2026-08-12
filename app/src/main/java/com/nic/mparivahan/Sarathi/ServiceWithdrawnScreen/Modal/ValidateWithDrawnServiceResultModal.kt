package com.nic.mparivahan.Sarathi.ServiceWithdrawnScreen.Modal

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class ValidateWithDrawnServiceResultModal(
    @field:SerializedName("message")
    val message: String = "",

    @field:SerializedName("error_msg")
    val errorMsg: String = "",
)
