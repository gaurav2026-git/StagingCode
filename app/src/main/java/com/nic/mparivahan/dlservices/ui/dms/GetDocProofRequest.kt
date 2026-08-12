package com.nic.mparivahan.dlservices.ui.dms

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName


@Keep

data class GetDocProofRequest(

	@field:SerializedName("docCode")
	val docCode: String? = null,

	@field:SerializedName("stateCode")
	val stateCode: String? = null
)
