package com.nic.mparivahan.dlservices.ui.changeName

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName


@Keep
data class ChangeOfNameRequest(

    @field:SerializedName("applcatgDLserReq")
    var applcatgDLserReq: String? = null,

    @field:SerializedName("dlHolderAltMobMum")
    var dlHolderAltMobMum: String? = null,

    @field:SerializedName("dlno")
    var dlno: String? = null,

    @field:SerializedName("dob")
    var dob: String? = null,

    @field:SerializedName("rtoCodeDLTr")
    var rtoCodeDLTr: String? = null,

    @field:SerializedName("willtoDonateOrgans")
    var willtoDonateOrgans: String? = null,

    @field:SerializedName("relationType")
    var relationType: String? = null,

    @field:SerializedName("conDlReasonCode")
    var conDlReasonCode: Int? = null,

    @field:SerializedName("conDlReasonName")
    var conDlReasonName: String? = null,

    @field:SerializedName("dlHolderNaturalName")
    var dlHolderNaturalName: String? = null,

    @field:SerializedName("conEffdate")
    var conEffdate: String? = null,

    @field:SerializedName("applFirstName")
    var applFirstName: String? = null,

    @field:SerializedName("applLastName")
    var applLastName: String? = null,

    @field:SerializedName("relFirstName")
    var relFirstName: String? = null,

    @field:SerializedName("relLastName")
    var relLastName: String? = null,

    @field:SerializedName("mobileNumber")
    var mobileNumber: String? = null,

    @field:SerializedName("agentId")
    var agentId: String? = null,

    @field:SerializedName("agentPwd")
    var agentPwd: String? = null,

    @field:SerializedName("agentIpAddress")
    var agentIpAddress: String? = null,

    @field:SerializedName("agentServiceName")
    var agentServiceName: String? = null,


    @field:SerializedName("selectedDLSerList")
    var selectedDLSerList: ChangeNameDLSerList? = null,

    @field:SerializedName("eKYCId")
    var eKYCId: String? = null,

    @field:SerializedName("eKYCOpted")
    var eKYCOpted: String? = null,

    @field:SerializedName("eKYCapplicantPhoto")
    var eKYCapplicantPhoto: String? = null,

    @field:SerializedName("eKYCGender")
    var eKYCGender: String? = null

)

@Keep
data class ChangeNameDLSerList(
    @field:SerializedName("526")
    var jsonMember526: String? = null,
)
