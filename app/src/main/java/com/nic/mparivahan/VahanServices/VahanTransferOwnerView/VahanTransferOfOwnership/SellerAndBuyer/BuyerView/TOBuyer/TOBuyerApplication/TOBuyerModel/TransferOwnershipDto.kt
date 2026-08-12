package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.BuyerView.TOBuyer.TOBuyerApplication.TOBuyerModel

import androidx.annotation.Keep


@Keep
data class TransferOwnershipDto(
    val applNo: String,
    val authMode: String,
    val chassisNo: Any,
    val currentAddress1: String,
    val currentAddress2: String,
    val currentAddress3: String,
    val currentDistrict: Int,
    val currentPinCode: Int,
    val currentState: String,
    val emailId: String,
    val fatherName: String,
    val garageAddress: String,
    val isRetainSwap: Boolean,
    val mobileNo: Any,
    val movedOn: String,
    val officeCode: Int,
    val openDate: String,
    val ownerCategory: Int,
    val ownerCategoryDesc: String,
    val ownerCode: Int,
    val ownerCodeDesc: String,
    val ownerFrom: Any,
    val ownerName: String,
    val ownerSerial: Int,
    val panNo: String,
    val permanentAddress1: String,
    val permanentAddress2: String,
    val permanentAddress3: String,
    val permanentDistrict: Int,
    val permanentPinCode: Int,
    val permanentState: String,
    val purposeCode: Int,
    val reason: String,
    val regnNo: String,
    val saleAmmount: Int,
    val saleDate: String,
    val services: String,
    val stateCode: String,
    val transferDate: String
):java.io.Serializable