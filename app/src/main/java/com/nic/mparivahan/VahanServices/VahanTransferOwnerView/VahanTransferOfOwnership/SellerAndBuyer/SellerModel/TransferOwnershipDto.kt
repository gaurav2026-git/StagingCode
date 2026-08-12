package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.SellerModel

import androidx.annotation.Keep


@Keep
data class TransferOwnershipDto(
    val applNo: String?,
    val authMode: String?,
    val chassisNo: String?,
    val currentAddress1: String?,
    val currentAddress2: String?,
    val currentAddress3: String?,
    val currentDistrict: Int,
    val currentPinCode: Int,
    val currentState: String?,
    val emailId: String?,
    val fatherName: String?,
    val garageAddress: String?,
    val isRetainSwap: Boolean,
    val mobileNo: String?,
    val movedOn: String?,
    val officeCode: Int,
    val openDate: String?,
    val ownerCategory: Int,
    val ownerCategoryDesc: String?,
    val ownerCode: Int,
    val ownerCodeDesc: String?,
    val ownerFrom: String?,
    val ownerName: String?,
    val ownerSerial: Int,
    val panNo: String?,
    val permanentAddress1: String?,
    val permanentAddress2: String?,
    val permanentAddress3: String?,
    val permanentDistrict: Int,
    val permanentPinCode: Int,
    val permanentState: String?,
    val purposeCode: Int,
    val reason: String?,
    val regnNo: String?,
    val saleAmmount: Long,
    val saleDate: String?,
    val services: String?,
    val stateCode: String?,
    val transferDate: String?
):java.io.Serializable