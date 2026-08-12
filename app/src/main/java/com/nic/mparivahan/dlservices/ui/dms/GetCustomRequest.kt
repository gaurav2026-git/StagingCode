package com.nic.mparivahan.dlservices.ui.dms

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName


@Keep

data class GetCustomRequest(

	@field:SerializedName("applNo")
	val applNo: String? = null,

	@field:SerializedName("stateCode")
	val stateCode: String? = null,

	@field:SerializedName("transCode")
	val transCode: List<Int?>? = null,

	// Document Upload Changes
	@field:SerializedName("agentId")
	val agentId: String? = null,

	@field:SerializedName("agentPW")
	val agentPW: String? = null
)
