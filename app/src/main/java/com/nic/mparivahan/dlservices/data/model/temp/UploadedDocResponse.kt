package com.nic.mparivahan.dlservices.data.model.temp

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName


@Keep

data class UploadedDocResponse(

	@field:SerializedName("responses")
	val responses: List<ResponsesItem?>? = null,

	@field:SerializedName("statusMessage")
	val statusMessage: String? = null,

	@field:SerializedName("statusCode")
	val statusCode: Int? = null
)

@Keep

data class ResponsesItem(

	@field:SerializedName("nextSeqNo")
	val nextSeqNo: Any? = null,

	@field:SerializedName("developerMessage")
	val developerMessage: String? = null,

	@field:SerializedName("errorCode")
	val errorCode: Any? = null,

	@field:SerializedName("messageParam")
	val messageParam: Any? = null,

	@field:SerializedName("message")
	val message: String? = null,

	@field:SerializedName("statusMessage")
	val statusMessage: Any? = null,

	@field:SerializedName("statusCode")
	val statusCode: Int? = null
)
