package com.nic.mparivahan.Echallan.EchallanNew.Model

import androidx.annotation.Keep

@Keep
data class VirtualChallanProceedingModel(
    val challanNo : String,
    val partyName : String,
    val dateOfProceeding : String,
    val fineImposed : String
)
