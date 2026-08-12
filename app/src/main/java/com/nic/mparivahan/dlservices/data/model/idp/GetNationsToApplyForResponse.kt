package com.nic.mparivahan.dlservices.data.model.idp

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
import com.nic.mparivahan.Account.Model.State


@Keep

data class GetNationsToApplyForResponse(

	@field:SerializedName("status_code")
	val statusCode: String? = null,

	@field:SerializedName("status_desc")
	val statusDesc: String? = null,

	@field:SerializedName("NationsMaster")
	val nationsMaster: List<GetNationsCodeItem?>? = null
)


@Keep
data class GetNationsCodeItem(

	@field:SerializedName("NationName")
	var nationName: String? = null,

	@field:SerializedName("NationCode")
	var nationCode: String? = null,

	@field:SerializedName("NatIdpIssuable")
	var natIdpIssuable: String? = null

):Comparable<GetNationsCodeItem>
{
	override fun compareTo(other: GetNationsCodeItem): Int
	{
		return nationName!!.compareTo(other.nationName!!)
	}
}
