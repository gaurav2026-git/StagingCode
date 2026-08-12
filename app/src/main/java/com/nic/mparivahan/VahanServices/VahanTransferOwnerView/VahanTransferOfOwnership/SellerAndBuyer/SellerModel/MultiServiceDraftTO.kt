package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.SellerModel

import androidx.annotation.Keep
import com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftModel.ChanngeOfAdressDto
import com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftModel.Durcdto
import com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftModel.HpaDto
import com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftModel.HptDto
import com.nic.mparivahan.Welcome.BuyerDto

@Keep
data class MultiServiceDraftTO(
    val applNo: String?,
    val authMode: String?,
    val buyerDto: BuyerDto?,
    val mobileNo: String,
    val channgeOfAdressDto: ChanngeOfAdressDto?,
    val durcdto: Durcdto?,
    val hpaDto: HpaDto?,
    val hptDto: HptDto?,
    val officeCode: Int,
    val openDate: String?,
    val purposeCode: ArrayList<Int>,
    val regnNo: String?,
    val stateCode: String?,
    val sellerOrBuyer: String?,
    val transferOwnershipDto: com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.SellerModel.TransferOwnershipDto?,
    val addNomineeDto: AddNomineeDtoX?
    ):java.io.Serializable