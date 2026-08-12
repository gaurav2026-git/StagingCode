package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.SellerModel

import androidx.annotation.Keep

@Keep
data class AddNomineeDtoX(
    val applNo: String?,
    val nominationDt: String?,
    val nomineeName: String?,
    val offCd: Int,
    val opdt: String?,
    val purCd: Int,
    val regnNo: String?,
    val relation: Int,
    val stateCd: String?
):java.io.Serializable