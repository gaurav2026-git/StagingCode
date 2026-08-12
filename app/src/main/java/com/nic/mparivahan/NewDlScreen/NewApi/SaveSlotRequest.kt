package com.nic.mparivahan.NewDlScreen.NewApi

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class SaveSlotRequest(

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

//    @field:SerializedName("agentIpAddress")
//    val agentIpAddress: String? = null,

    @field:SerializedName("rtocd")
    val rtocd: String? = null,

    @field:SerializedName("campcd")
    val campcd: String? = null,

    @field:SerializedName("campid")
    val campid: String? = null,

    @field:SerializedName("trackcd")
    val trackcd: String? = null,

    @field:SerializedName("slotDate")
    val slotDate: String? = null,

    @field:SerializedName("ipAddress")
    val ipAddress: String? = null,

    @field:SerializedName("bookslotstr")
    val bookslotstr: String? = null,

    @field:SerializedName("subOfcCd")
    val subOfcCd: String? = null,

    )
