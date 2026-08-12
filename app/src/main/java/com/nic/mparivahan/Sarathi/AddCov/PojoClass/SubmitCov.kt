package com.nic.mparivahan.Sarathi.AddCov.PojoClass

import androidx.annotation.Keep

@Keep

data class SubmitCov(
    var agentId: String,
    var agentPwd: String,
    val agentIpAddress: String,
    var agentServiceName: String,
    var applNumber: String,
    var applDob: String,
    var stCode: String,
    val selectedCovsList: ArrayList<String>
)