package com.nic.mparivahan.NewDlScreen.NewApi

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep

data class NewDlApplicantRequest(

    @field:SerializedName("dob")
    val dob: String? = null,

    @field:SerializedName("applNo")
    val applNo: String? = null,

    @field:SerializedName("agentId")
    val agentId: String? = null,

    @field:SerializedName("agentPwd")
    val agentPwd: String? = null,

    @field:SerializedName("agentServiceName")
    val agentServiceName: String? = null,

    @field:SerializedName("agentIpAddress")
    val agentIpAddress: String? = null
)