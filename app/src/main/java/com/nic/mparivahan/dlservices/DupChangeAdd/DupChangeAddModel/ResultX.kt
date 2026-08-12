package com.nic.mparivahan.dlservices.DupChangeAdd.DupChangeAddModel

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
import java.io.Serializable

@Keep

data class ResultX(
    @field:SerializedName("NTValidities")
    val NTValidities: String,

    @field:SerializedName("TRValidities")
    val TRValidities: String,

    @field:SerializedName("applicantAddress")
    val applicantAddress: String,

    @field:SerializedName("applicantGender")
    val applicantGender: String,

    @field:SerializedName("applicantname")
    val applicantname: String,

    @field:SerializedName("applicationNo")
    val applicationNo: String,

    @field:SerializedName("barCode")
    val barCode: String,

    @field:SerializedName("bloodGroup")
    val bloodGroup: String,

    @field:SerializedName("dLCOVNames")
    val dLCOVNames: String,

    @field:SerializedName("dateofBirth")
    val dateofBirth: String,

    @field:SerializedName("dlno")
    val dlno: String,

    @field:SerializedName("documentaryProofsRequired")
    val documentaryProofsRequired: String,

    @field:SerializedName("fatherName")
    val fatherName: String,

    @field:SerializedName("isFaceless")
    val isFaceless: String,

    @field:SerializedName("llReqforRetestMsg")
    val llReqforRetestMsg: String,

    @field:SerializedName("note1")
    val note1: String,

    @field:SerializedName("note2")
    val note2: String,

    @field:SerializedName("note3")
    val note3: String,

    @field:SerializedName("note4")
    val note4: String,

    @field:SerializedName("referenceLink")
    val referenceLink: String,

    @field:SerializedName("rtoLocation")
    val rtoLocation: String,

    @field:SerializedName("servicesRequested")
    val servicesRequested: ServicesRequested
) : Serializable