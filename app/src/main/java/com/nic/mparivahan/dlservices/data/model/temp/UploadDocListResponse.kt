package com.nic.mparivahan.dlservices.data.model.temp

import android.net.Uri
import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
import java.util.ArrayList


@Keep

data class UploadDocListResponse(

		@field:SerializedName("responseBean")
		val responseBean: ResponseBean? = null,

		@field:SerializedName("applicationNumber")
		val applicationNumber: String? = null,

		@field:SerializedName("documentList")
		val documentList: List<DocumentListItem?>?,

		@field:SerializedName("proofList")
		val proofList: List<ProofList>? = null,

		@field:SerializedName("stateCode")
		val stateCode: String? = null,

		@field:SerializedName("dCodes")
		val dCodes: List<Int?>
)


@Keep

class DocumentListItem {

	@field:SerializedName("abbrv")
	val abbrv: String = ""

	@field:SerializedName("code")
	val code: String = ""

	@field:SerializedName("name")
	val name: String = ""

	@field:SerializedName("id")
	val id: String = ""

	var proofCode: String? = null
	var docName: String? = null
	var docseqNo: String? = null
	var docCode: String? = null
	var proofName: String? = null
	var fileNmae: String? = null
	var docURL: String? = null
	var docNo: String = ""
	var issueDate: String = ""
	var issueAuthDesg: String = ""
	var isDocInsertedStatus = false
	var isBrowseStatus = false
	var uRI: Uri? = null
	var fileToUpload: String = ""
	var application_no: String? = null
	var stateCode: String? = null
	var transationCode: String? = null
	var reuploaded: String? = null
	var verifyStatus: String? = null
	var docStatus: String? = null
	var isSelectdatestatus = false
	var isPutUpCase = false
	var remarks: String? = null
	var contactNo: String? = null
	var proofLists: ArrayList<ProofList>? = null
}

@Keep

class ProofList {
	@field:SerializedName("id")
	var id: String? = null
	@field:SerializedName("code")
	var code: String? = null
	@field:SerializedName("name")
	var name: String? = null
}

@Keep

data class ResponseBean(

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
		val statusMessage: String? = null,

		@field:SerializedName("statusCode")
		val statusCode: Int? = null
)
