package com.nic.mparivahan.dlservices.data.model

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName


@Keep

data class DlRenewalEligibilityResponse(

	@field:SerializedName("dlservicesValidationdto")
	val dlservicesValidationdto: DlservicesValidationdto? = null
)


@Keep

data class ResultItem(

		@field:SerializedName("relationType")
	val relationType: String? = null,

		@field:SerializedName("dlSeqno")
	val dlSeqno: String? = null,

		@field:SerializedName("dlDispatchStatus")
	val dlDispatchStatus: String? = null,

		@field:SerializedName("dlRemarks")
	val dlRemarks: String? = null,

		@field:SerializedName("dlRecGenesis")
	val dlRecGenesis: String? = null,

		@field:SerializedName("biPhoto")
	val biPhoto: String? = null,

		@field:SerializedName("dlNtValdfrDt")
	val dlNtValdfrDt: String? = null,

		@field:SerializedName("applFullName")
	val applFullName: String? = null,

		@field:SerializedName("haz_issueinstt_code")
	val hazIssueinsttCode: Int? = null,

		@field:SerializedName("apdPermPin")
	val apdPermPin: Int? = null,

		@field:SerializedName("dlEndorsetime")
	val dlEndorsetime: Any? = null,

		@field:SerializedName("bloodGroup")
	val bloodGroup: String? = null,

		@field:SerializedName("eligibleDLSerList")
	val eligibleDLSerList: EligibleDLSerList? = null,

		@field:SerializedName("dlEndorseAuth")
	val dlEndorseAuth: String? = null,

		@field:SerializedName("dlStatus")
	val dlStatus: String? = null,

		@field:SerializedName("dlIssueauth")
	val dlIssueauth: String? = null,

		@field:SerializedName("bioId")
	val bioId: String? = null,

		@field:SerializedName("DLCOVList")
	val dLCOVList: DLCOVList? = null,

		@field:SerializedName("apdTempAdd2")
	val apdTempAdd2: String? = null,

		@field:SerializedName("apdTempAdd3")
	val apdTempAdd3: String? = null,

		@field:SerializedName("biPhotoBase64")
	val biPhotoBase64: Any? = null,

		@field:SerializedName("apdTempAdd1")
	val apdTempAdd1: String? = null,

		@field:SerializedName("apdTempPin")
	val apdTempPin: Int? = null,

		@field:SerializedName("applEmpCatg")
	val applEmpCatg: Int? = null,

		@field:SerializedName("biSignatureBase64")
	val biSignatureBase64: Any? = null,

		@field:SerializedName("dlLatestTrcode")
	val dlLatestTrcode: Int? = null,

		@field:SerializedName("dlEndorsedt")
	val dlEndorsedt: String? = null,

		@field:SerializedName("dlno")
	val dlno: String? = null,

		@field:SerializedName("apdPermAdd3")
	val apdPermAdd3: String? = null,

		@field:SerializedName("dlIssuedt")
	val dlIssuedt: String? = null,

		@field:SerializedName("apdPermAdd2")
	val apdPermAdd2: String? = null,

		@field:SerializedName("apdPermAdd1")
	val apdPermAdd1: String? = null,

		@field:SerializedName("biSignature")
	val biSignature: String? = null,

		@field:SerializedName("relFirstName")
	val relFirstName: Any? = null,

		@field:SerializedName("apdNaturalName")
	val apdNaturalName: String? = null,

		@field:SerializedName("relLastName")
	val relLastName: Any? = null,

		@field:SerializedName("bioorgdonor")
	val bioorgdonor: Any? = null,

		@field:SerializedName("dlPrintStatus")
	val dlPrintStatus: String? = null,

		@field:SerializedName("applFirstName")
	val applFirstName: Any? = null,

		@field:SerializedName("applLastName")
	val applLastName: Any? = null,

		@field:SerializedName("applQualName")
	val applQualName: String? = null,

		@field:SerializedName("biocitizen")
	val biocitizen: String? = null,

		@field:SerializedName("dlNtValdtoDt")
	val dlNtValdtoDt: String? = null
)


@Keep

data class DlservicesValidationdto(

	@field:SerializedName("status_code")
	val statusCode: String? = null,

	@field:SerializedName("status_desc")
	val statusDesc: String? = null,

	@field:SerializedName("ReqStatus")
	val reqStatus: String? = null,

	@field:SerializedName("Result")
	val result: List<ResultItem?>? = null
)

@Keep

data class EligibleDLSerList(

	@field:SerializedName("514")
	val jsonMember514: String? = null
)


@Keep

data class MCWG(

	@field:SerializedName("psvBadgeElg")
	val psvBadgeElg: String? = null,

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

	@field:SerializedName("dcCovcd")
	val dcCovcd: String? = null
)


@Keep

data class LMV(

	@field:SerializedName("psvBadgeElg")
	val psvBadgeElg: String? = null,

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

	@field:SerializedName("dcCovcd")
	val dcCovcd: String? = null
)


@Keep

data class DLCOVList(

		@field:SerializedName("MCWG  ")
	val mCWG: MCWG? = null,

		@field:SerializedName("LMV   ")
	val lMV: LMV? = null
)
