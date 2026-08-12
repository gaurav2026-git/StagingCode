package com.nic.mparivahan.dlservices.data.model.idp

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName


@Keep

data class GetIdpCovGradesResponse(

	@field:SerializedName("status_code")
	val statusCode: String? = null,

	@field:SerializedName("status_desc")
	val statusDesc: String? = null,

	@field:SerializedName("Idpcovgrades")
	val idpcovgrades: List<IdpcovgradesItem?>? = null
)


@Keep

data class IdpcovgradesItem(

	@field:SerializedName("IdpCovgrdCd")
	val idpCovgrdCd: String? = null,
	@field:SerializedName("IdpcovgrdDesc")
	val idpcovgrdDesc: String? = null,
	val status: Boolean = false
)
