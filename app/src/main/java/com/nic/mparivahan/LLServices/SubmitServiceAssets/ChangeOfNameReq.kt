package com.nic.mparivahan.LLServices.SubmitServiceAssets

import androidx.annotation.Keep

@Keep
data class ChangeOfNameReq(
    var agentId: String,
    var agentPwd: String,
    var agentIpAddress: String,
    var agentServiceName: String,
    var learningLicence: String,
    var dateOfBirth: String,
    var stCd: String,
    var llservicesRTO: String,
    var aadharNumber: String,
    var fullNameEntry: String,
    var fname: String,
    var mname: String,
    var lname: String,
    var relationTypeEntry: String,
    var swdfName: String,
    var swdmName: String,
    var swdlName: String,
    var reason: String,
    var effectDate: String,
    var transactionType: String,
    val selectedServices: ArrayList<String>

)