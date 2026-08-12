package com.nic.mparivahan.dlservices.data.model

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName


@Keep

data class DlLastRtoRequest(val requestBody: String, val param: String)

@Keep

data class DlLastRto(var dlNumber: String, var dob: String) {
    override fun toString(): String {
        return "{\"dlNumber\"=\"$dlNumber\", \"dob\"=\"$dob\" }"
    }
}

@Keep

data class DlLastRtoResponse(

        @field:SerializedName("dlLastRtoDetailsDto")
        val dlLastRtoDetailsDto: DlLastRtoDetailsDto? = null
)

@Keep

data class DlLastRtoDetailsDto(

        @field:SerializedName("status_code")
        val statusCode: String? = null,

        @field:SerializedName("status_desc")
        val statusDesc: String? = null,

        @field:SerializedName("ReqStatus")
        val reqStatus: String? = null,

        @field:SerializedName("Result")
        val result: List<DlLastRtoResultItem?>? = null
)

@Keep

data class DlLastRtoResultItem(

        @field:SerializedName("relationType")
        val relationType: String? = null,

        @field:SerializedName("gender")
        val gender: String? = null,

        @field:SerializedName("applDateOfBirth")
        val applDateOfBirth: String? = null,

        @field:SerializedName("dlno")
        val dlno: String? = null,

        @field:SerializedName("lastEndState")
        val lastEndState: String? = null,

        @field:SerializedName("relFirstName")
        val relFirstName: String? = null,

        @field:SerializedName("dlNtValdfrDt")
        val dlNtValdfrDt: String? = null,

        @field:SerializedName("stCode")
        val stCode: String? = null,

        @field:SerializedName("rtoCode")
        val rtoCode: String? = null,

        @field:SerializedName("applFullName")
        val applFullName: String? = null,

        @field:SerializedName("relMiddleName")
        val relMiddleName: Any? = null,

        @field:SerializedName("relLastName")
        val relLastName: String? = null,

        @field:SerializedName("bloodGroup")
        val bloodGroup: String? = null,

        @field:SerializedName("lastEndRTO")
        val lastEndRTO: String? = null,

        @field:SerializedName("dlNtValdtoDt")
        val dlNtValdtoDt: String? = null,

        @field:SerializedName("apdTempAdd2")
        val apdTempAdd2: Any? = null,

        @field:SerializedName("apdTempAdd3")
        val apdTempAdd3: String? = null,

        @field:SerializedName("apdTempAdd1")
        val apdTempAdd1: String? = null,

        @field:SerializedName("apdTempPin")
        val apdTempPin: Int? = null
)