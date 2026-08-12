package com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftModel

import androidx.annotation.Keep

@Keep
data class MultiServiceDraft(
    val applNo: String?,
    val channgeOfAdressDto: ChanngeOfAdressDto?,
    val durcdto: Durcdto?,
    val hpaDto: HpaDto?,
    val hptDto: HptDto?,
    val officeCode: Int,
    val openDate: String?,
    val purposeCode: ArrayList<Int>,
    val regnNo: String?,
    val stateCode: String?,
    val transferOwnershipDto: com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.SellerModel.TransferOwnershipDto?
):java.io.Serializable