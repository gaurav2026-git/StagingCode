package com.nic.mparivahan.dlservices.data.model

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
import java.io.Serializable


@Keep

data class DlSubmitResponse(

    @field:SerializedName("saveApplDto")
    val saveApplDto: SaveApplDto? = null,

    @field:SerializedName("responseMsg")
    val responseMsg: ResponseMsgSubmit? = null
) : Serializable


@Keep

data class DlSubmitResult(

    @field:SerializedName("status_code")
    val statusCode: String? = null,

    @field:SerializedName("status_desc")
    val statusDesc: String? = null,

    @field:SerializedName("Result")
    val Result: List<ResultItemSubmit?>? = null,

    @field:SerializedName("ReqStatus")
    val ReqStatus: String? = null

) : Serializable


@Keep

data class ServicesRequested(

    @field:SerializedName("514")
    val jsonMember514: String? = null,

    @field:SerializedName("513")
    val jsonMember513: String? = null,

    @field:SerializedName("515")
    val jsonMember515: String? = null,

    @field:SerializedName("516")
    val jsonMember516: String? = null,

    @field:SerializedName("523")
    val jsonMember523: String? = null,

    @field:SerializedName("524")
    val jsonMember524: String? = null,

    @field:SerializedName("548")
    val jsonMember548: String? = null,

    @field:SerializedName("525")
    val jsonMember525: String? = null,

    @field:SerializedName("537")
    val jsonMember537: String? = null,

    @field:SerializedName("526")
    val jsonMember526: String? = null,

    @field:SerializedName("528")
    val jsonMember528: String? = null

) : Serializable


@Keep

data class ResultItemSubmit(

    @field:SerializedName("fatherName")
    val fatherName: String = "",

    @field:SerializedName("dateofBirth")
    val dateofBirth: String = "",

    @field:SerializedName("note2")
    val note2: String? = null,

    @field:SerializedName("NTValidities")
    val nTValidities: String = "",

    @field:SerializedName("note3")
    val note3: String? = null,

    @field:SerializedName("note4")
    val note4: String? = null,

    @field:SerializedName("applicationNo")
    val applicationNo: String? = null,

    @field:SerializedName("applicantAddress")
    val applicantAddress: String? = null,

    @field:SerializedName("dlno")
    val dlno: String? = null,

    @field:SerializedName("referenceLink")
    val referenceLink: String? = null,

    @field:SerializedName("barCode")
    val barCode: String? = null,

    @field:SerializedName("applicantGender")
    val applicantGender: String = "",

    @field:SerializedName("servicesRequested")
    val servicesRequested: ServicesRequested? = null,

    @field:SerializedName("dLCOVNames")
    val dLCOVNames: String? = null,

    @field:SerializedName("documentaryProofsRequired")
    val documentaryProofsRequired: String? = null,

    @field:SerializedName("rtoLocation")
    val rtoLocation: String? = null,

    @field:SerializedName("applicantname")
    val applicantname: String = "",

    @field:SerializedName("note1")
    val note1: String? = null,

    @field:SerializedName("TRValidities")
    val tRValidities: String = "",

    @field:SerializedName("smsConfirmation")
    val smsConfirmation: String = "",

    @field:SerializedName("bioBloodGroupname")
    val bioBloodGroupname: String = "",

    @field:SerializedName("bloodGroup")
    val bloodGroup: String = "",

    @field:SerializedName("applicationDate")
    val applicationDate: String = "",

    @field:SerializedName("isFaceless")
    val isFaceless: String? = null,

    @field:SerializedName("llReqforRetestMsg")
    val llReqforRetestMsg: String? = null
) : Serializable

@Keep

data class SaveApplDto(

    @field:SerializedName("dlRenewalSaveDto")
    val dlRenewalSaveDto: DlRenewalSaveDto? = null,

    @field:SerializedName("dldetobj")
    val dldetobj: Any? = null
) : Serializable


@Keep

data class DlRenewalSaveDto(

    @field:SerializedName("result")
    val result: DlSubmitResult? = null,

    @field:SerializedName("failure")
    val failure: Any? = null
) : Serializable


@Keep

data class ResponseMsgSubmit(

    @field:SerializedName("developerMessage")
    val developerMessage: String? = null,

    @field:SerializedName("message")
    val message: String? = null,

    @field:SerializedName("statusCode")
    val statusCode: Int? = null
) : Serializable
