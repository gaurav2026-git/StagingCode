package com.nic.mparivahan.dlservices.ui.dms.uploadmodel

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName


@Keep

data class DocUploadRequest(

    @field:SerializedName("uploadDocsBean")
    var uploadDocsBean: List<UploadDocsBeanItem?>? = null,

    // Document Upload Changes
    @field:SerializedName("agentId")
    var agentId: String? = null,

    @field:SerializedName("agentPW")
    var agentPW: String? = null

)


@Keep

data class UploadDocsBeanItem(

    @field:SerializedName("proofCode")
    var proofCode: String? = null,

    @field:SerializedName("fileName")
    var fileName: String? = null,

    @field:SerializedName("applNo")
    var applNo: String? = null,

    @field:SerializedName("fileToUpload")
    var fileToUpload: String? = null,

    @field:SerializedName("docCode")
    var docCode: String? = null,

    @field:SerializedName("docNo")
    var docNo: String? = null,

    @field:SerializedName("rtoCode")
    var rtoCode: String? = null,

    @field:SerializedName("docUpStatus")
    var docUpStatus: String? = null,

    @field:SerializedName("issuerDesg")
    var issuerDesg: String? = null,

    @field:SerializedName("savedInDMS")
    var savedInDMS: Boolean? = null,

    @field:SerializedName("isTemp")
    var isTemp: Boolean? = null,

    @field:SerializedName("forMultiple")
    var forMultiple: Boolean? = null,

    @field:SerializedName("stateCode")
    var stateCode: String? = null,

    @field:SerializedName("transCode")
    var transCode: String? = null,

    @field:SerializedName("folderName")
    var folderName: String? = null,

    @field:SerializedName("issueDate")
    var issueDate: String? = null,

    @field:SerializedName("contactNo")
    var contactNo: String? = null
)
