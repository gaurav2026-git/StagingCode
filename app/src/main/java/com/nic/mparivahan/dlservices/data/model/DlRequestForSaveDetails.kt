package com.nic.mparivahan.dlservices.data.model

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep

data class DlRequestForSaveRequest(

    @field:SerializedName("rtoCodeDLTr")
    var rtoCodeDLTr: String? = null,

    @field:SerializedName("dlno")
    var dlno: String? = null,

    @field:SerializedName("dob")
    var dob: String? = null,

    @field:SerializedName("applcatgDLserReq")
    var applcatgDLserReq: String? = null,

    @field:SerializedName("mobileNumber")
    var mobileNumber: String? = null,

    @field:SerializedName("selectedDLSerList")
    var mDlRenewalSerList: DlRenewalSerList? = null,

    @field:SerializedName("eKYCId")
    var eKYCId: String? = null,

    @field:SerializedName("eKYCOpted")
    var eKYCOpted: String? = null,

    @field:SerializedName("eKYCapplicantPhoto")
    var eKYCapplicantPhoto: String? = null,

    @field:SerializedName("eKYCGender")
    var eKYCGender: String? = null,

    @field:SerializedName("agentId")
    var agentId: String? = null,

    @field:SerializedName("agentPwd")
    var agentPwd: String? = null,

    @field:SerializedName("agentServiceName")
    var agentServiceName: String? = null,

    @field:SerializedName("agentIpAddress")
    var agentIpAddress: String? = null

)


@Keep

data class DlRenewalSerList(

    @field:SerializedName("514")
    var jsonMember514: String? = null,

    )



