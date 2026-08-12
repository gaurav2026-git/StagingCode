package com.nic.mparivahan.dlservices.data.model.savelog

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep

data class SaveLogResponse(

	@field:SerializedName("logCount")
	val logCount: Int? = null,

	@field:SerializedName("statusDesc")
	val statusDesc: String? = null,

	@field:SerializedName("statusCode")
	val statusCode: String? = null
)
