package com.nic.mparivahan.dlservices.data.model.duplicatedl

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
import com.nic.mparivahan.dlservices.data.model.DlSubmitResult
import java.io.Serializable

@Keep

data class GetAckDetForGivenDLNumberResponse(
	@field:SerializedName("result")
	val dlSubmitresult: DlSubmitResult? = null
):Serializable
