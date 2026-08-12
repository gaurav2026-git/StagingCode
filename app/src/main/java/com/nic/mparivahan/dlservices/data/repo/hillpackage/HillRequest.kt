package com.nic.mparivahan.dlservices.data.repo.hillpackage

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class HillRequest(


    @field:SerializedName("dlno")
    var dlno: String? = null,

    @field:SerializedName("dob")
    var dob: String? = null,

    @field:SerializedName("rtoCodeDLTr")
    var rtoCodeDLTr: String? = null,

    @field:SerializedName("applcatgDLserReq")
    var applcatgDLserReq: String? = null,

    @field:SerializedName("dlHolderAltMobMum")
    var dlHolderAltMobMum: String? = null,

    @field:SerializedName("willtoDonateOrgans")
    var willtoDonateOrgans: String? = null,

    @field:SerializedName("mobileNumber")
    var mobileNumber: String? = null,

    @field:SerializedName("declaringcheck")
    var declaringcheck: String? = null,

    @field:SerializedName("hillcertificate")
    var hillcertificate: String? = null,

    @field:SerializedName("hillissueDate")
    var hillissueDate: String? = null,

    @field:SerializedName("hillvalidFrom")
    var hillvalidFrom: String? = null,

    @field:SerializedName("hillvalidTo")
    var hillvalidTo: String? = null,

    @field:SerializedName("hilldrivingschool")
    var hilldrivingschool: String? = null,

    @field:SerializedName("hillissby")
    var hillissby: String? = null,

    @field:SerializedName("agentId")
    var agentId: String? = null,

    @field:SerializedName("agentIpAddress")
    var agentIpAddress: String? = null,

    @field:SerializedName("agentPwd")
    var agentPwd: String? = null,

    @field:SerializedName("agentServiceName")
    var agentServiceName: String? = null,


    @field:SerializedName("selectedDLSerList")
    var selectedDLSerList: HillSelectedList? = null,

    @field:SerializedName("eKYCId")
    var eKYCId: String? = null,

    @field:SerializedName("eKYCOpted")
    var eKYCOpted: String? = null,

    @field:SerializedName("eKYCapplicantPhoto")
    var eKYCapplicantPhoto: String? = null,

    @field:SerializedName("eKYCGender")
    var eKYCGender: String? = null,

    )

@Keep
data class HillSelectedList(

    @field:SerializedName("524")
    var jsonMember513: String? = null,

    )