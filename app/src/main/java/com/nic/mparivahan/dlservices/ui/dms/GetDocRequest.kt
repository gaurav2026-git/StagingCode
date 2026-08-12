package com.nic.mparivahan.dlservices.ui.dms

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep

data class GetDocRequest(

	/*		@field:SerializedName("servicecode")
            val servicecode: String? = null,

            @field:SerializedName("applNo")
            val applNo: String? = null,

            @field:SerializedName("stateCode")
            val stateCode: String? = null,

            @field:SerializedName("applicantCategory")
            val applicantCategory: String? = null*/

	// Document Upload Changes
	@field:SerializedName("serviceCode")
	val serviceCode: List<Int>? = null,

	@field:SerializedName("applNo")
	val applNo: String? = null,

	@field:SerializedName("stateCode")
	val stateCode: String? = null,

	@field:SerializedName("applicantCatg")
	val applicantCatg: String? = null,

	@field:SerializedName("agentId")
	val agentId: String? = null,

	@field:SerializedName("agentPW")
	val agentPW: String? = null

)

// Staging Production Changes
@Keep

data class GetDocRequestStaging(

	@field:SerializedName("servicecode")
	val servicecode: String? = null,

	@field:SerializedName("applNo")
	val applNo: String? = null,

	@field:SerializedName("stateCode")
	val stateCode: String? = null,

	@field:SerializedName("applicantCategory")
	val applicantCategory: String? = null,

	@field:SerializedName("agentId")
	val agentId: String? = null,

	@field:SerializedName("agentPW")
	val agentPW: String? = null

)
