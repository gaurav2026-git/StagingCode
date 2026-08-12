package com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftResponse

import androidx.annotation.Keep


@Keep
data class Data(
    val applNo: String?,
    val channgeOfAdressDto: com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftModel.ChanngeOfAdressDto?,
    val durcdto: com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftModel.Durcdto?,
    val hpaDto:com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftModel. HpaDto?,
    val hptDto: com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftModel.HptDto?,
    val officeCode: Int,
    val openDate: Any?,
    val purposeCode: ArrayList<Int>,
    val regnNo: String?,
    val stateCode: String?,
    val transferOwnershipDto: com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftModel.TransferOwnershipDto?
)