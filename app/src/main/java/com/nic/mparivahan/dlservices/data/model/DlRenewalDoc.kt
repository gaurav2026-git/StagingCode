package com.nic.mparivahan.dlservices.data.model

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
import java.io.Serializable


@Keep

data class DlStatusDoc(val applicationNumber: String, val dateOfBirth: String)


@Keep

data class DlStatusDocResponse(
    @field:SerializedName("isvalid")
    val isvalid: Boolean?,
    @field:SerializedName("isekyc")
    val isekyc: Boolean?,
    @field:SerializedName("uploadAcStatus")
    val uploadAcStatus: Any?,

    @field:SerializedName("message")
    val message: ResponseMsg? = null
): Serializable

