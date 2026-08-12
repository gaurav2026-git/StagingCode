package com.nic.mparivahan.dlservices.ui.dobChange.Repository

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class ChangeDobRequest(

	@field:SerializedName("rtoCodeDLTr")
	var rtoCodeDLTr: String? = null,

	@field:SerializedName("willtoDonateOrgans")
	var willtoDonateOrgans: String? = null,

	@field:SerializedName("agentId")
	var agentId: String? = null,

	@field:SerializedName("agentIpAddress")
	var agentIpAddress: String? = null,

	@field:SerializedName("agentServiceName")
	var agentServiceName: String? = null,

	@field:SerializedName("dlno")
	var dlno: String? = null,

	@field:SerializedName("dob")
	var dob: String? = null,

	@field:SerializedName("agentPwd")
	var agentPwd: String? = null,

	@field:SerializedName("dlHolderAltMobMum")
	var dlHolderAltMobMum: String? = null,

	@field:SerializedName("mobileNumber")
	var mobileNumber: String? = null,

	@field:SerializedName("selectedDLSerList")
	var selectedDLSerList: ChangeOfDobSelectedServiceList? = null,

	@field:SerializedName("applcatgDLserReq")
	var applcatgDLserReq: String? = null,

	@field:SerializedName("applDateOfBirth")
	var applDateOfBirth: String? = null,

	@field:SerializedName("codobDlReasonName")
	var codobDlReasonName: String? = null,

	@field:SerializedName("codobDlReasonCode")
	var codobDlReasonCode : String? = null,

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
data class ChangeOfDobSelectedServiceList(

	@field:SerializedName("548")
	var jsonMember513: String? = null,

)
