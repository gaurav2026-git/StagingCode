package com.nic.mparivahan.Echallan.Model

import androidx.annotation.Keep

@Keep
data class VirtualChallanResultModel(
    val challan_no : String,
    val amount : String,
    val court_name : String,
    val court_address : String,
    val forword_date : String,
    val proceeding_data : VirtualChallanProceedingModel,
    val contested_data : ContestedDataModel,
    val transferred_to_court_data: TransferredCourtDataModel
)
