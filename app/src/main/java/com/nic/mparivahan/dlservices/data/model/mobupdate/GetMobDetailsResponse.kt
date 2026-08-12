package com.nic.mparivahan.dlservices.data.model.mobupdate

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName


@Keep

data class GetMobDetailsResponse(

	@field:SerializedName("selectedRadioVal")
	val selectedRadioVal: Any? = null,

	@field:SerializedName("reason")
	val reason: Any? = null,

	@field:SerializedName("cnfMobNum")
	val cnfMobNum: Any? = null,

	@field:SerializedName("flag")
	val flag: Boolean? = null,

	@field:SerializedName("licNo")
	val licNo: Any? = null,

	@field:SerializedName("oldMobNum")
	val oldMobNum: Any? = null,

	@field:SerializedName("isVerified")
	val isVerified: Any? = null,

	@field:SerializedName("swdName")
	val swdName: String? = null,

	@field:SerializedName("licType")
	val licType: String? = null,

	@field:SerializedName("checkMobCount")
	val checkMobCount: Any? = null,

	@field:SerializedName("fullName")
	val fullName: String? = null,

	@field:SerializedName("emailId")
	val emailId: Any? = null,

	@field:SerializedName("approvDt")
	val approvDt: Any? = null,

	@field:SerializedName("rtoCode")
	val rtoCode: String? = null,

	@field:SerializedName("ipAddr")
	val ipAddr: Any? = null,

	@field:SerializedName("errorMsg")
	val errorMsg: String? = null,

	@field:SerializedName("requestedBy")
	val requestedBy: Any? = null,

	@field:SerializedName("errorcd")
	val errorcd: Int? = null,

	@field:SerializedName("licIssueDate")
	val licIssueDate: Any? = null,

	@field:SerializedName("reqStatus")
	val reqStatus: Any? = null,

	@field:SerializedName("newMobNum")
	val newMobNum: Any? = null,

	@field:SerializedName("bioId")
	val bioId: Any? = null,

	@field:SerializedName("dob")
	val dob: String? = null,

	@field:SerializedName("reqDt")
	val reqDt: Any? = null
)
