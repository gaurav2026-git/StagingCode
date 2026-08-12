package com.nic.mparivahan.dlservices.data.model.idp
import androidx.annotation.Keep

@Keep
data class IdpSubmitRequest(
        var dlno: String,
        var dob: String,
        val rtoCodeDLTr: String,
        var selectedDLSerList: selectDLlist,
        var pofbirth: String,
        val country: String,
        var passno: String,
        val passvaltill: String,
        var visano: String,
        var visavaltill: String,
        val cov_req: ArrayList<String>,
        var tovisit: String,
        var iscountryrestricted: String,
        val countryRestrictedReason: String,
        var isDlSerdisqualified: String,
        val dlSerdisqualifiedReason: String,
        val forAdd1: String?,
        var forAdd2: String?,
        var forAdd3: String?,
        val forAddPinCode: String?,
        var forNationMobNum: String?,
        var emailID: String?,
        var appliedIdpfromIndEmb: String?,
        var indEmbName: String?,
        val embPlace: String?,
        var dateOfVerifEmb: String?,
        var embEndorseNo: String?,
        var idpcountryapplyfrom: String?,
        var agentId: String?,
        var agentPwd: String?,
        var agentIpAddress: String?,
        var agentServiceName: String,
        var mobileNumber: String,
        var eKYCId: String,
        var eKYCOpted: String,
        var eKYCGender: String,
        var eKYCapplicantPhoto: String

)

@Keep
data class IdpSubmitRequestStaging(
        var dlno: String,
        var dob: String,
        val rtoCodeDLTr: String,
        var selectedDLSerList: selectDLlist,
        var pofbirth: String,
        val country: String,
        var passno: String,
        val passvaltill: String,
        var visano: String,
        var visavaltill: String,
        val cov_req: ArrayList<String>,
        var tovisit: String,
        var iscountryrestricted: String,
        val countryRestrictedReason: String,
        var isDlSerdisqualified: String,
        val dlSerdisqualifiedReason: String,
        val forAdd1: String?,
        var forAdd2: String?,
        var forAdd3: String?,
        val forAddPinCode: String?,
        var forNationMobNum: String?,
        var emailID: String?,
        var appliedIdpfromIndEmb: String?,
        var indEmbName: String?,
        val embPlace: String?,
        var dateOfVerifEmb: String?,
        var embEndorseNo: String?,
        var idpcountryapplyfrom: String?,
        var agentId: String?,
        var agentPwd: String?,
        var agentIpAddress: String?,
        var agentServiceName: String,
        var mobileNumber: String,
        var eKYCId: String,
        var eKYCOpted: String,
        var eKYCGender: String,
        var eKYCapplicantPhoto: String
)

/*
data class IdpSubmitRequest(

	@field:SerializedName("dlSerdisqualifiedReason")
	var dlSerdisqualifiedReason: String? = null,

	@field:SerializedName("rtoCodeDLTr")
	var rtoCodeDLTr: String? = null,

	@field:SerializedName("country")
	var country: String? = null,

	@field:SerializedName("agentId")
	var agentId: String? = null,

	@field:SerializedName("selectedDLSerList")
	var selectedDLSerList: SelectedDLSerList? = null,

	@field:SerializedName("embEndorseNo")
	var embEndorseNo: String? = null,

	@field:SerializedName("forAdd3")
	var forAdd3: String? = null,

	@field:SerializedName("forAdd2")
	var forAdd2: String? = null,

	@field:SerializedName("visavaltill")
	var visavaltill: String? = null,

	@field:SerializedName("indEmbName")
	var indEmbName: String? = null,

	@field:SerializedName("forAdd1")
	var forAdd1: String? = null,

	@field:SerializedName("agentServiceName")
	var agentServiceName: String? = null,

	@field:SerializedName("visano")
	var visano: String? = null,

	@field:SerializedName("tovisit")
	var tovisit: String? = null,

	@field:SerializedName("forAddPinCode")
	var forAddPinCode: String? = null,

	@field:SerializedName("embPlace")
	var embPlace: String? = null,

	@field:SerializedName("pofbirth")
	var pofbirth: String? = null,

	@field:SerializedName("dlno")
	var : String? = null,

	@field:SerializedName("iscountryrestricted")
	var iscountryrestricted: String? = null,

	@field:SerializedName("agentPwd")
	var agentPwd: String? = null,

	@field:SerializedName("emailID")
	var emailID: String? = null,

	@field:SerializedName("passvaltill")
	var passvaltill: String? = null,

	@field:SerializedName("agentIpAddress")
	var agentIpAddress: String? = null,

	@field:SerializedName("dob")
	var dob: String? = null,

	@field:SerializedName("dateOfVerifEmb")
	var dateOfVerifEmb: String? = null,

	@field:SerializedName("cov_req")
	var covReq: JSONArray? = null,

	@field:SerializedName("appliedIdpfromIndEmb")
	var appliedIdpfromIndEmb: String? = null,

	@field:SerializedName("passno")
	var passno: String? = null,

	@field:SerializedName("forNationMobNum")
	var forNationMobNum: String? = null
)

data class SelectedDLSerList(

	@field:SerializedName("525")
	var jsonMember525: String? = null
)*/

