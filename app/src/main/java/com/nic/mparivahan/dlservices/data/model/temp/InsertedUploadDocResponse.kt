package com.nic.mparivahan.dlservices.data.model.temp

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName


@Keep

data class InsertedUploadDocResponse(

	@field:SerializedName("applicationNumber")
	val applicationNumber: Any? = null,

	@field:SerializedName("insertedDocBean")
	val insertedDocBean: List<InsertedDocBeanItem?>? = null,

	@field:SerializedName("putUpCase")
	val putUpCase: Boolean? = null,

	@field:SerializedName("responseMessage")
	val responseMessage: InsertedUploadResponseMessage? = null
)


@Keep

data class InsertedDocBeanItem(

	@field:SerializedName("proofCode")
	val proofCode: Int? = null,

	@field:SerializedName("docCode")
	val docCode: Int? = null,

	@field:SerializedName("docNo")
	val docNo: String = "",

	@field:SerializedName("docName")
	val docName: String? = null,

	@field:SerializedName("docStatus")
	val docStatus: String? = null,

	@field:SerializedName("verifyStatus")
	val verifyStatus: String? = null,

	@field:SerializedName("docseqNo")
	val docseqNo: Int? = null,

	@field:SerializedName("docURL")
	val docURL: String? = null,

	@field:SerializedName("proofName")
	val proofName: String? = null,

	@field:SerializedName("fileNmae")
	val fileNmae: String? = null,

	@field:SerializedName("row")
	val row: Any? = null,

	@field:SerializedName("issueDate")
	val issueDate: String = "",

	@field:SerializedName("putUpCase")
	var putUpCase: Boolean = false,

	@field:SerializedName("remarks")
	val remarks: String? = null,

	@field:SerializedName("contactNo")
	val contactNo: String? = null,

	@field:SerializedName("issueAuthDesg")
	val issueAuthDesg: String = "",

	@field:SerializedName("reuploaded")
	val reuploaded: String? = null
)


@Keep

data class InsertedUploadResponseMessage(

	@field:SerializedName("nextSeqNo")
	val nextSeqNo: Any? = null,

	@field:SerializedName("developerMessage")
	val developerMessage: String? = null,

	@field:SerializedName("errorCode")
	val errorCode: Any? = null,

	@field:SerializedName("messageParam")
	val messageParam: Any? = null,

	@field:SerializedName("message")
	val message: String? = null,

	@field:SerializedName("statusMessage")
	val statusMessage: Any? = null,

	@field:SerializedName("statusCode")
	val statusCode: Int? = null
)
