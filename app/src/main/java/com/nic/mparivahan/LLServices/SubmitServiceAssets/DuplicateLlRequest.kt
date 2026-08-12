package com.nic.mparivahan.LLServices.SubmitServiceAssets

import androidx.annotation.Keep

@Keep
data class DuplicateLlRequest(

    var agentId: String?,
    var agentPwd: String?,
    var agentIpAddress: String?,
    var agentServiceName: String,
    var learningLicence: String,
    var dateOfBirth: String,
    val stCd: String,
    var llservicesRTO: String,
    val transactionType: String,
    var reasonForDuplicate: String,
    val selectedServices: ArrayList<String>
)
