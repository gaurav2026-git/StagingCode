package com.nic.mparivahan.dlservices.data.model.duplicatedl

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep

data class GetLastRtoDuplicateDlResponse(

	@field:SerializedName("status_code")
	val statusCode: String? = null,

	@field:SerializedName("status_desc")
	val statusDesc: String? = null,

	@field:SerializedName("ReqStatus")
	val reqStatus: String? = null,

	@field:SerializedName("Result")
	val result: List<DlDublResultItem?>? = null
)

@Keep

data class MCWG(

	@field:SerializedName("covabbrv")
	val covabbrv: String? = null,

	@field:SerializedName("olaName")
	val olaName: String? = null,

	@field:SerializedName("dcIssuedt")
	val dcIssuedt: String? = null,

	@field:SerializedName("dcCovStatus")
	val dcCovStatus: String? = null,

	@field:SerializedName("dcIssRtocode")
	val dcIssRtocode: String? = null,

	@field:SerializedName("vecatg")
	val vecatg: String? = null,

	@field:SerializedName("covIssueAuthCode")
	val covIssueAuthCode: String? = null,

	@field:SerializedName("covdesc")
	val covdesc: String? = null,

	@field:SerializedName("dcReflicNo")
	val dcReflicNo: String? = null,

	@field:SerializedName("dcCovcd")
	val dcCovcd: String? = null
)

@Keep

data class LMV(

	@field:SerializedName("covabbrv")
	val covabbrv: String? = null,

	@field:SerializedName("olaName")
	val olaName: String? = null,

	@field:SerializedName("dcIssuedt")
	val dcIssuedt: String? = null,

	@field:SerializedName("dcCovStatus")
	val dcCovStatus: String? = null,

	@field:SerializedName("dcIssRtocode")
	val dcIssRtocode: String? = null,

	@field:SerializedName("vecatg")
	val vecatg: String? = null,

	@field:SerializedName("covIssueAuthCode")
	val covIssueAuthCode: String? = null,

	@field:SerializedName("covdesc")
	val covdesc: String? = null,

	@field:SerializedName("dcReflicNo")
	val dcReflicNo: String? = null,

	@field:SerializedName("dcCovcd")
	val dcCovcd: String? = null
)

@Keep

data class DlDublResultItem(

	@field:SerializedName("relationType")
	val relationType: String? = null,

	@field:SerializedName("biSignatureBase64")
	val biSignatureBase64: String? = null,

	@field:SerializedName("gender")
	val gender: String? = null,

	@field:SerializedName("applDateOfBirth")
	val applDateOfBirth: String? = null,

	@field:SerializedName("dlno")
	val dlno: String? = null,

	@field:SerializedName("lastEndState")
	val lastEndState: String? = null,

	@field:SerializedName("dlNtValdfrDt")
	val dlNtValdfrDt: String? = null,

	@field:SerializedName("stCode")
	val stCode: String? = null,

	@field:SerializedName("rtoCode")
	val rtoCode: String? = null,

	@field:SerializedName("applFullName")
	val applFullName: String? = null,

	@field:SerializedName("relMiddleName")
	val relMiddleName: String? = null,

	@field:SerializedName("relLastName")
	val relLastName: String? = null,

	@field:SerializedName("bloodGroup")
	val bloodGroup: String? = null,

	@field:SerializedName("lastEndRTO")
	val lastEndRTO: String? = null,

	@field:SerializedName("DLCOVList")
	val dLCOVList: DLCOVList? = null,

	@field:SerializedName("dlNtValdtoDt")
	val dlNtValdtoDt: String? = null,

	@field:SerializedName("apdTempAdd2")
	val apdTempAdd2: String? = null,

	@field:SerializedName("apdTempAdd3")
	val apdTempAdd3: String? = null,

	@field:SerializedName("biPhotoBase64")
	val biPhotoBase64: String? = null,

	@field:SerializedName("apdTempAdd1")
	val apdTempAdd1: String? = null,

	@field:SerializedName("apdTempPin")
	val apdTempPin: Int? = null
)


@Keep

data class DLCOVList(

	@field:SerializedName("MCWG  ")
	val mCWG: MCWG? = null,

	@field:SerializedName("LMV   ")
	val lMV: LMV? = null
)
