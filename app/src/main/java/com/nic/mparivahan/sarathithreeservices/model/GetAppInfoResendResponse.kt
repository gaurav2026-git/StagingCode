package com.nic.mparivahan.Sarathithreeservices.model

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep

data class GetAppInfoResendResponse(

	@field:SerializedName("statusDesc")
	val statusDesc: String? = null,

	@field:SerializedName("param")
	val param: String? = null,

	@field:SerializedName("statusCode")
	val statusCode: String? = null
)
