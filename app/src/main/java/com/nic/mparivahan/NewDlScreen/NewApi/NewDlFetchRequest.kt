package com.nic.mparivahan.NewDlScreen.NewApi

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep

data class NewDlFetchRequest(

    @field:SerializedName("applNo")
    val applNo: String? = null,

    @field:SerializedName("dob")
    val dob: String? = null,

    @field:SerializedName("agentId")
    val agentId: String? = null,

    @field:SerializedName("agentPwd")
    val agentPwd: String? = null,

    @field:SerializedName("agentServiceName")
    val agentServiceName: String? = null,

    @field:SerializedName("agentIpAddress")
    val agentIpAddress: String? = null,

    @field:SerializedName("rtocd")
    val rtocd: String? = null,

    @field:SerializedName("campcd")
    val campcd: String? = null,

    @field:SerializedName("campid")
    val campid: String? = null,

    @field:SerializedName("trackcd")
    val trackcd: String? = null,

    @field:SerializedName("selcovs")
    val selcovs: String? = null,

    @field:SerializedName("sltCatgCovs")
    val sltCatgCovs: String? = null

)

