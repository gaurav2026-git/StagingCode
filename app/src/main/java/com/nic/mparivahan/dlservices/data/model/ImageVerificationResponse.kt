package com.nic.mparivahan.dlservices.data.model

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep

data class ImageVerificationResponse(

	@field:SerializedName("responseMsg")
	val responseMsg: ImgResponseMsg? = null
)

@Keep

data class ImgResponseMsg(

	@field:SerializedName("developerMessage")
	val developerMessage: String? = null,

	@field:SerializedName("message")
	val message: String? = null,

	@field:SerializedName("statusCode")
	val statusCode: Int? = null
)
