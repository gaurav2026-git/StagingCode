package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep


@Keep
data class PendingTransRegNoDataModel(
    val offCD : String,
    val transactionID: String,
    val transactionDesc: String,
    val regnNo: String,
    val stateCD : String,
    val purCD: String,
    val transactionAMT: String,
    val transactionDate: String,
    val chassisNo:String?
)
