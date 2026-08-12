package com.nic.mparivahan.dlservices.data.model.duplicatedl

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName


@Keep

data class GetReasonsTransWiseResponse(

	@field:SerializedName("status_code")
	val statusCode: String? = null,

	@field:SerializedName("status_desc")
	val statusDesc: String? = null,

	@field:SerializedName("ReasonsMaster")
	val reasonsMaster: List<ReasonsMasterItem?>? = null
)


@Keep

data class ReasonsMasterItem(

	@field:SerializedName("ReasonCode")
	val reasonCode: Int? = null,

	@field:SerializedName("ReasonName")
	val reasonName: String? = null
)
