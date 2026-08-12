package com.nic.mparivahan.NewDlScreen.Modal

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class SubmitDlResponseModal(
    @field:SerializedName("status_code")
    val statusCd: String,
    @field:SerializedName("status_desc")
    val statusDesc: String,
    @field:SerializedName("msg")
    val msg: String,
    @field:SerializedName("DLDetails")
    val submittedDlDetails : ArrayList<SubmittedDlDetailsModal>? = null
)
