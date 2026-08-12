package com.nic.mparivahan.dlservices.data.model.duplicatedl

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName


@Keep

data class ReplacementDlRequest(

	@field:SerializedName("rtoCodeDLTr")
	var rtoCodeDLTr: String? = null,

	@field:SerializedName("willtoDonateOrgans")
	var willtoDonateOrgans: String? = null,

	@field:SerializedName("agentId")
	var agentId: String? = null,

	@field:SerializedName("agentIpAddress")
	var agentIpAddress: String? = null,

	@field:SerializedName("dupDlReasonName")
	var dupDlReasonName: String? = null,

	@field:SerializedName("agentServiceName")
	var agentServiceName: String? = null,

	@field:SerializedName("dupDlReasonCode")
	var dupDlReasonCode: Int? = null,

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
	var selectedDLSerList: ReplacementSelectedDLSerList? = null,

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

data class ReplacementSelectedDLSerList(

	@field:SerializedName("516")
	var jsonMember516: String? = null
)
