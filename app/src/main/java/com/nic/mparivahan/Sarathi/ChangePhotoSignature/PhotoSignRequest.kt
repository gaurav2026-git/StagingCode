package com.nic.mparivahan.Sarathi.ChangePhotoSignature

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class PhotoSignRequest(

    @field:SerializedName("rtoCodeDLTr")
    var rtoCodeDLTr: String? = null,

    @field:SerializedName("agentId")
    var agentId: String? = null,

    @field:SerializedName("agentIpAddress")
    var agentIpAddress: String? = null,

    @field:SerializedName("agentServiceName")
    var agentServiceName: String? = null,

    @field:SerializedName("agentPwd")
    var agentPwd: String? = null,

    @field:SerializedName("cobDlReasonCode")
    var cobDlReasonCode: String? = null,

    @field:SerializedName("cobDlReasonName")
    var cobDlReasonName: String? = null,

    @field:SerializedName("dlno")
    var dlno: String? = null,

    @field:SerializedName("dob")
    var dob: String? = null,

    @field:SerializedName("selectedDLSerList")
    var selectedDLSerList: PhotoSignSerList? = null

)

@Keep
data class PhotoSignSerList(

    @field:SerializedName("528")
    var jsonMember528: String? = null,

    )