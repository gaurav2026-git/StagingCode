package com.nic.mparivahan.dlservices.data.model

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
import java.io.Serializable


@Keep

data class DlStatusFinalReqeust(val requestBody: String, val param: String)

@Keep

data class DlStatusRequest(var applNumber: String?, var applDob: String?) {
    /*override fun toString(): String {
        return "{\"applNumber\"=\"$applNumber\", \"dob\"=\"$dob\" }"
    }*/
}


@Keep

data class DlStatusResponse(val responseBody: String?, val param: String?)
@Keep

data class DlStatusDycptResponse(

    @field:SerializedName("dlApplStatusDto")
    val dlApplStatusDto: DlApplStatusDto? = null,

    @field:SerializedName("responseMsg")
    val responseMsg: ResponseMsg? = null
): Serializable


@Keep

data class DlApplStatusDto(

    @field:SerializedName("status_code")
    val statusCode: String? = null,

    @field:SerializedName("status_desc")
    val statusDesc: String? = null,

    @field:SerializedName("ApplStatus_Details")
    val applStatusDetails: List<ApplStatusDetailsItem?>? = null
): Serializable


@Keep

data class ResponseMsg(

    @field:SerializedName("developerMessage")
    val developerMessage: String? = null,

    @field:SerializedName("message")
    val message: String? = null,

    @field:SerializedName("statusCode")
    val statusCode: Int? = null
): Serializable


@Keep

data class ApplFlowStatusListItem(

    @field:SerializedName("trName")
    val trName: String? = null,

    @field:SerializedName("trCd")
    val trCd: Int? = null,

    @field:SerializedName("acDesc")
    val acDesc: String? = null,

    @field:SerializedName("acCd")
    val acCd: Int? = null,

    @field:SerializedName("status")
    val status: String? = null,

    @field:SerializedName("flowSlno")
    val flowSlno: Int? = null
): Serializable


@Keep

data class ApplStatusDetailsItem(

    @field:SerializedName("rtoName")
    val rtoName: String? = null,

    @field:SerializedName("reqObjlst")
    val reqObjlst: Array<Array<String>> = arrayOf<Array<String>>(),

    @field:SerializedName("rtoCd")
    val rtoCd: String? = null,

    @field:SerializedName("gender")
    val gender: String? = null,

    @field:SerializedName("dob")
    val dob: String? = null,

    @field:SerializedName("applName")
    val applName: String? = null,

    @field:SerializedName("applno")
    val applno: String? = null,

    @field:SerializedName("swdName")
    val swdName: String? = null,

    @field:SerializedName("applFlowStatusList")
    val applFlowStatusList: List<ApplFlowStatusListItem?>? = null,

    @field:SerializedName("applpendStatus")
    val applpendStatus: String? = null,

    @field:SerializedName("isApsubStgsInorder")
    val isApsubStgsInorder: String? = null
): Serializable
