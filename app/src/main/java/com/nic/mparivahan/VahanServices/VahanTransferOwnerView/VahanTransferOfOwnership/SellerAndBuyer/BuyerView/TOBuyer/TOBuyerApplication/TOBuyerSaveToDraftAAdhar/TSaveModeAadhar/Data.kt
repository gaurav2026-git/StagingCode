package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOBuyer.TOBuyerApplication.TOBuyerSaveToDraftAAdhar.TOSaveToDraftModelAadhar

import androidx.annotation.Keep


@Keep
data class Data(
    val applNo: String?,
    val authMode: String?,
    val currentAddress1: String?,
    val currentAddress2: String?,
    val currentAddress3: String?,
    val currentDistrict: Int,
    val currentPinCode: Int,
    val currentState: String?,
    val fatherName: String?,
    val mobileNo: String?,
    val officeCode: Int,
    val openDate: String?,
    val ownerName: String?,
    val permanentAddress1: String?,
    val permanentAddress2: String?,
    val permanentAddress3: String?,
    val permanentDistrict: Int,
    val permanentPinCode: Int,
    val permanentState: String?,
    val purposeCode: Int,
    val regnNo: String?,
    val stateCode: String?
)