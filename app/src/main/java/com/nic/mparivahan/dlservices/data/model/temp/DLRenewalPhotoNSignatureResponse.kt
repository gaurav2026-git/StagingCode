package com.nic.mparivahan.dlservices.data.model.temp

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep

data class DLRenewalPhotoNSignatureResponse(

	@field:SerializedName("photoDto")
	val photoDto: PhotoDto? = null,

	@field:SerializedName("responseMsg")
	val responseMsg: ResponseMsg? = null
)

@Keep

data class ResponseMsg(

	@field:SerializedName("developerMessage")
	val developerMessage: String? = null,

	@field:SerializedName("message")
	val message: String? = null,

	@field:SerializedName("statusCode")
	val statusCode: Int? = null
)

@Keep

data class PhotoDto(

	@field:SerializedName("status_code")
	val statusCode: String? = null,

	@field:SerializedName("status_desc")
	val statusDesc: String? = null,

	@field:SerializedName("jsonArray")
	val jsonArray: List<String?>? = null
)
