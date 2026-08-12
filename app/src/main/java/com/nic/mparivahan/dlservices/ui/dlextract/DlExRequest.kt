package com.nic.mparivahan.dlservices.ui.dlextract

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep

data class DlExRequest(

    @field:SerializedName("rtoCodeDLTr")
    var rtoCodeDLTr: String? = null,

    @field:SerializedName("willtoDonateOrgans")
    var willtoDonateOrgans: String? = null,

    @field:SerializedName("agentId")
    var agentId: String? = null,

    @field:SerializedName("agentIpAddress")
    var agentIpAddress: String? = null,

    @field:SerializedName("dleDlReasonName")
    var dupDlReasonName: String? = null,

    @field:SerializedName("agentServiceName")
    var agentServiceName: String? = null,

    @field:SerializedName("dleDlReasonCode")
    var dupDlReasonCode: Int? = null,

    @field:SerializedName("dlno")
    var dlno: String? = null,

    @field:SerializedName("dob")
    var dob: String? = null,

    @field:SerializedName("agentPwd")
    var agentPwd: String? = null,

    @field:SerializedName("selectedDLSerList")
    var selectedDLSerList: SelectedDLList? = null,

    @field:SerializedName("dlHolderAltMobMum")
    var dlHolderAltMobMum: String? = null,

    @field:SerializedName("mobileNumber")
    var mobileNumber: String? = null,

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

data class SelectedDLList(

    @field:SerializedName("523")
    var jsonMember523: String? = null
)
