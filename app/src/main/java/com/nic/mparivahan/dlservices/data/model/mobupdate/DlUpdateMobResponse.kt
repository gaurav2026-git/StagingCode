package com.nic.mparivahan.dlservices.data.model.mobupdate

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName


@Keep

data class DlUpdateMobResponse(

	@field:SerializedName("errcnt")
	val errcnt: Int? = null,

	@field:SerializedName("errno")
	val errno: Int? = null,

	@field:SerializedName("errmsg")
	val errmsg: String? = null,

	@field:SerializedName("iserrflag")
	val iserrflag: Boolean? = null
)
