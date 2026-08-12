package com.nic.mparivahan.Echallan.EchallanNew.Model

import androidx.annotation.Keep

@Keep
data class VirtualChallanResultModel(
    val challanNo : String,
    val amount : String,
    val courtName : String,
    val courtAddress : String,
    val forwordDate : String,
    val proceedingData : VirtualChallanProceedingModel,
    val contestedData : ContestedDataModel,
    val transferredToCourtData: TransferredCourtDataModel
)
