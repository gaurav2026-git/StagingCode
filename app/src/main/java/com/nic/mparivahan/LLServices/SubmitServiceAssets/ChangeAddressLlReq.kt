package com.nic.mparivahan.LLServices.SubmitServiceAssets

import androidx.annotation.Keep

@Keep
data class ChangeAddressLlReq (
    var agentId: String,
    var agentPwd: String,
    var agentIpAddress: String,
    var agentServiceName: String,
    var learningLicence: String,
    var dateOfBirth: String,
    var stCd: String,
    var llservicesRTO: String,
    var addressType: String,
    var presState: String,
    var presDistrict: String,
    var presSubDistrict: String,
    var presCity: String,
    var presVillageOrTown: String,
    var presLocation: String,
    var presHouseNo: String,
    var presStreet: String,
    var presPinCode: String,
    var phoneNumber: String,
    var permState: String,
    var permDistrict: String,
    var permSubDistrict: String,
    var permCity: String,
    var permVillageOrTown: String,
    var permLocation: String,
    var permHouseNo: String,
    var permStreet: String,
    var permPinCode: String,
    var mobileNumber: String,
    var transactionType: String,

    val selectedServices: ArrayList<String>

)