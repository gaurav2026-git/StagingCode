package com.nic.mparivahan.dlservices.ui.slots.model

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName


@Keep

data class SlotsDetRequest(

	@field:SerializedName("rtocd")
	val rtocd: String? = null,

	@field:SerializedName("campid")
	val campid: String? = null,

	@field:SerializedName("campcd")
	val campcd: String? = null
)
