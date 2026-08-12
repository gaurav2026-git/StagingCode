package com.nic.mparivahan.dlservices.ui.slots.model

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName


@Keep

data class SlotsInstRequest(

	@field:SerializedName("rtocd")
	val rtocd: String? = null,

	@field:SerializedName("campid")
	val campid: String? = null,

	@field:SerializedName("applNo")
	val applNo: String? = null,

	@field:SerializedName("slotDate")
	val slotDate: String? = null,

	@field:SerializedName("campcd")
	val campcd: String? = null,

	@field:SerializedName("slotNo")
	val slotNo: String? = null
)
