package com.nic.mparivahan.CheckFormOne.SubmitFormOne.Other
import androidx.annotation.Keep

@Keep
data class SubmitRequest(

    var agentId: String?,
    var agentPwd: String?,
    var agentIpAddress: String?,
    var agentServiceName: String,

    var stCode: String,
    var applicantCategory: String,
    var dlnum: String,
    val llnum: String,
    var scopea: String,
    var scopeb: String,
    var scopec: String,
    var scoped: String,
    var scopee: String,
    var scopef: String,
    var scopeg: String,
    var declaringcheck: String,
    val selectedCovsList: ArrayList<String>
)
