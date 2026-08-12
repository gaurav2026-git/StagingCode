package com.nic.mparivahan.dlservices.data.RenewalServicesFilesCoa

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class DuplicateDlCoaReq(

        @field:SerializedName("dlno")
        var dlno: String? = null,

        @field:SerializedName("dob")
        var dob: String? = null,

        @field:SerializedName("rtoCodeDLTr")
        var rtoCodeDLTr: String? = null,

        @field:SerializedName("dlHolderAltMobMum")
        var dlHolderAltMobMum: String? = null,

        @field:SerializedName("willtoDonateOrgans")
        var willtoDonateOrgans: String? = null,

        @field:SerializedName("changeOfAddReq")
        var changeOfAddReq: String? = null,

        @field:SerializedName("dupDlReasonCode")
        var dupDlReasonCode: String? = null,

        @field:SerializedName("dupDlReasonName")
        var dupDlReasonName: String? = null,

        @field:SerializedName("perHouseNo")
        var perHouseNo: String? = null,

        @field:SerializedName("perStreet")
        var perStreet: String? = null,

        @field:SerializedName("perLocation")
        var perLocation: String? = null,

        @field:SerializedName("permVillageOrTown")
        var permVillageOrTown: String? = null,

        @field:SerializedName("perSubDistrict")
        var perSubDistrict: String? = null,

        @field:SerializedName("perDistrict")
        var perDistrict: String? = null,

        @field:SerializedName("perState")
        var perState: String? = null,

        @field:SerializedName("perPinCode")
        var perPinCode: String? = null,

        @field:SerializedName("presHouseNo")
        var presHouseNo: String? = null,

        @field:SerializedName("presStreet")
        var presStreet: String? = null,

        @field:SerializedName("presLocation")
        var presLocation: String? = null,

        @field:SerializedName("presVillageOrTown")
        var presVillageOrTown: String? = null,

        @field:SerializedName("presSubDistrict")
        var presSubDistrict: String? = null,

        @field:SerializedName("presDistrict")
        var presDistrict: String? = null,

        @field:SerializedName("presState")
        var presState: String? = null,

        @field:SerializedName("presPincode")
        var presPincode: String? = null,

        @field:SerializedName("mobileNumber")
        var mobileNumber: String? = null,

        @field:SerializedName("eKYCId")
        var eKYCId: String? = null,

        @field:SerializedName("eKYCOpted")
        var eKYCOpted: String? = null,

        @field:SerializedName("eKYCGender")
        var eKYCGender: String? = null,

        @field:SerializedName("eKYCapplicantPhoto")
        var eKYCapplicantPhoto: String? = null,

        @field:SerializedName("agentServiceName")
        var agentServiceName: String? = null,

        @field:SerializedName("agentIpAddress")
        var agentIpAddress: String? = null,

        @field:SerializedName("agentPwd")
        var agentPwd: String? = null,

        @field:SerializedName("agentId")
        var agentId: String? = null,

        @field:SerializedName("applcatgDLserReq")
        var applcatgDLserReq: String? = null,

        @field:SerializedName("selectedDLSerList")
        var selectedDLSerList: DuplicateDlCoaList? = null
)

@Keep

data class DuplicateDlCoaList(

        @field:SerializedName("513")
        var jsonMember513: String? = null,

        @field:SerializedName("515")
        var jsonMember515: String? = null
)
