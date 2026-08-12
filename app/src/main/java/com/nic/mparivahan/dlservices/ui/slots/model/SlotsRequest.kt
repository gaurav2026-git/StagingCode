package com.nic.mparivahan.dlservices.ui.slots.model

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName


@Keep

data class SlotsRequest(

	@field:SerializedName("dob")
	val dob: String? = null,

	@field:SerializedName("applNo")
	val applNo: String? = null
)
