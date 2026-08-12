package com.nic.mparivahan.Sarathi.ServiceWithdrawnScreen.Modal

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class AppliedServiceResultModal(

    @field:SerializedName("Previous Withdrawn ")
    val previousWithDrawn: String = "",

    @field:SerializedName("Applied Service")
    val appliedService: String = "",

    @field:SerializedName("Applied Cov")
    val appliedCov: String = "",

    @field:SerializedName("status")
    val status: String = ""
)
