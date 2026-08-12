package com.nic.mparivahan.Echallan.Model

import androidx.annotation.Keep

@Keep
data class VirtualChallanProceedingModel(
    val challan_no : String,
    val party_name : String,
    val date_of_proceeding : String,
    val fine_imposed : String
)
