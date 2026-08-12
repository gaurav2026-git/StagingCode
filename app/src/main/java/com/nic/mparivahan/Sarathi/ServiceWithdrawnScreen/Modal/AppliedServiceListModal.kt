package com.nic.mparivahan.Sarathi.ServiceWithdrawnScreen.Modal

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
@Keep
data class AppliedServiceListModal(
    @field:SerializedName("validateService")
    val validateService : String = "",

    @field:SerializedName("status_desp")
    val statusDesp: String = "",

    @field:SerializedName("status_code")
    val statusCd: String = "",

    @field:SerializedName("applicationNumber")
    val applNo: String = "",

    @field:SerializedName("Result")
    val appliedServiceResultModal : ArrayList<AppliedServiceResultModal>? = null,
)
