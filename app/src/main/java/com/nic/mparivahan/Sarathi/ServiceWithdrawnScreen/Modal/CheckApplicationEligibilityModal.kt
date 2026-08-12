package com.nic.mparivahan.Sarathi.ServiceWithdrawnScreen.Modal

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class CheckApplicationEligibilityModal(

    @field:SerializedName("status_code")
    val statusCd: String = "",

    @field:SerializedName("status")
    val status: String = "",

    @field:SerializedName("Result")
    val result : ArrayList<ApplicationEligilityResultModal>? = null
)
