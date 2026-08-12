package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.SellerModel.ErrorRes

import androidx.annotation.Keep


@Keep
data class Data(
    val applNo: String?,
    val officeCode: Int,
    val openDate: Long,
    val purposeCode: Int,
    val regnNo: String?,
    val stateCode: String?
)