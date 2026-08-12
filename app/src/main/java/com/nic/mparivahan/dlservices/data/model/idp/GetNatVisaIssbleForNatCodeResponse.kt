package com.nic.mparivahan.dlservices.data.model.idp

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName


@Keep

data class GetNatVisaIssbleForNatCodeResponse(

	@field:SerializedName("status_code")
	val statusCode: String? = null,

	@field:SerializedName("status_desc")
	val statusDesc: String? = null,

	@field:SerializedName("NationsMaster")
	val nationsMaster: List<NationsMasterItem?>? = null
)


@Keep

data class NationsMasterItem(

	@field:SerializedName("Visa-Issble-ToIndia")
	val visaIssbleToIndia: String? = null,

	@field:SerializedName("NationCode")
	val nationCode: String? = null
)
