package com.nic.mparivahan.dlservices.ui.appcancel.Pojo

import androidx.annotation.Keep

@Keep
data class CancelAppPojo(
    val Slot_Details: ArrayList<SlotDetail>,
    val status_code: String,
    val status_desc: String
)