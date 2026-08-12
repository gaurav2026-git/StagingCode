package com.nic.mparivahan.dlservices.data.repo.hillpackage

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
import com.nic.mparivahan.dlservices.data.model.DlSubmitResult
import java.io.Serializable


@Keep
data class HillResponse(
    @field:SerializedName("result")
    val dlSubmitresult: DlSubmitResult? = null
): Serializable
