package com.nic.mparivahan.dlservices.data.model

import androidx.annotation.Keep
import java.io.Serializable


@Keep

data class DlRenewalResponse(
	val statusDesc: String? = null,
	val statusCode: String? = null,
	val dlresponse: Dlresponse? = null
): Serializable


@Keep

data class Dlobj(
	val enforceFromDate: Any? = null,
	val dlLicno: String? = null,
	val dlDispatchStatus: String? = null,
	val omRtoFullname: String? = null,
	val dlTokenId: Any? = null,
	val dlStateCode: Any? = null,
	val enforceRemark: String? = null,
	val dlIssueauth: String? = null,
	val stateName: String? = null,
	val dlBioId: Any? = null,
	val dlAuthNo: Any? = null,
	val dlNtValdtoDate: Any? = null,
	val dlHzValdtoDt: Any? = null,
	val dlLatestTrcode: String? = null,
	val omOfficeTownname: String? = null,
	val dlInvcrgNo: Any? = null,
	val dlIssuedt: String? = null,
	val dlAuthDt: Any? = null,
	val dlHlValdtoDate: Any? = null,
	val dlEndorseno: String? = null,
	val bioid: String? = null,
	val olacode: String? = null,
	val dlOldLicno: String? = null,
	val dlHzValdfrDt: Any? = null,
	val dlIssueDate: Any? = null,
	val enforceEndDate: Any? = null,
	val dlTrValdtoDt: String = "",
	val dlSeqno: String? = null,
	val dlRemarks: String? = null,
	val dlRecGenesis: String? = null,
	val dlNtValdfrDt: String? = null,
	val dlEndorsetime: Any? = null,
	val dlHlValdtoDt: Any? = null,
	val dlHzValdtoDate: Any? = null,
	val dlEndorseAuth: String? = null,
	val dlStatus: String? = null,
	val olaName: String? = null,
	val statecd: String? = null,
	val dlUsid: String? = null,
	val dlEndorsedt: String? = null,
	val dlAuthIssauth: Any? = null,
	val dlIssuedesig: Any? = null,
	val omRtoShortname: String? = null,
	val dlHlValdfrDt: Any? = null,
	val dlTrValdtoDate: Any? = null,
	val dlAuthCov: Any? = null,
	val dlPrintDate: String? = null,
	val dlPrintStatus: String? = null,
	val dlApplno: String? = null,
	val dlDigest: Any? = null,
	val dlTrValdfrDt: String = "",
	val dlRtoCode: String? = null,
	val dlolaCode: Any? = null,
	val dlNtValdtoDt: String? = null
): Serializable


@Keep

data class BioObj(
	val bioPermSdName: Any? = null,
	val bioDigest: Any? = null,
	val bioStayperiodPresentAddr: Any? = null,
	val bioTempPin: String? = null,
	val bioTempAdd2: String? = null,
	val bioBioidSearch: Any? = null,
	val bioTempAdd1: String? = null,
	val bioTokenId: Any? = null,
	val bioTempAdd3: String? = null,
	val bioEndorsedt: Any? = null,
	val bioSwdLname: String? = null,
	val bioRecGenesis: String? = null,
	val bioPermVillTownCd: Any? = null,
	val bioIdentityMark1: Any? = null,
	val bioUserId: String? = null,
	val bioIdentityMark2: Any? = null,
	val bioQmQualcd: String? = null,
	val bioNatName: String? = null,
	val bioNprNo: Any? = null,
	val bioAadhaarNo: Any? = null,
	val bioGender: String? = null,
	val bioPermDistCd: Any? = null,
	val bioTempDistCd: Any? = null,
	val bioPhoneNo: Any? = null,
	val bioTempVillTownCd: Any? = null,
	val bioFirstName: String? = null,
	val bioMobileNo: Any? = null,
	val bioEndorsetime: Any? = null,
	val bioPermVillTownName: Any? = null,
	val bioOrganDonor: String? = null,
	val bioTempSdName: Any? = null,
	val bioBloodGroupname: String? = null,
	val bioTempLocal: String? = null,
	val dob: Any? = null,
	val bioPermLocType: String? = null,
	val bioPermSdcode: String? = null,
	val fullAddress: String? = null,
	val bioDob: String? = null,
	val bioApplno: String? = null,
	val bioBioId: String? = null,
	val bioAadhaarName: Any? = null,
	val bioEmailId: Any? = null,
	val bioPoliceStncd: Any? = null,
	val bioPermPin: String? = null,
	val bioTempLocType: String? = null,
	val biPhoto: Any? = null,
	val bioBirthplace: Any? = null,
	val bioMiddleName: Any? = null,
	val bioPermDistName: Any? = null,
	val bioPermAdd3: String? = null,
	val bioTempVillTownName: Any? = null,
	val bioPermAdd1: String? = null,
	val bioAltMobileNo: Any? = null,
	val bioLastName: String? = null,
	val bioPermAdd2: String? = null,
	val bioGenderDesc: String? = null,
	val bioFullName: String? = null,
	val bioPerDetAadhaar: Any? = null,
	val bioSwdFname: String? = null,
	val bioTempSdcode: String? = null,
	val bioQmQualdesc: Any? = null,
	val bioEndorsementNo: Any? = null,
	val bioSwdFullName: String? = null,
	val bioTempDistName: Any? = null,
	val bioCitiZen: String? = null,
	val bioSwdMname: Any? = null,
	val bioBloodGroup: String? = null,
	val bioPermLocal: String? = null,
	val pht: Any? = null,
	val bioDlno: Any? = null,
	val bioDependentRelation: String? = null
): Serializable


@Keep

data class BioImgObj(
	val biMinutiaCapturedThumb: Any? = null,
	val biLminutia: Any? = null,
	val biDigest: Any? = null,
	val biEndorsetime: Any? = null,
	val biConfirmCapture: Any? = null,
	val biRightThumb: String? = null,
	val biEndorsementNo: Any? = null,
	val biPhoto: String? = null,
	val biLeftThumbDate: Any? = null,
	val biDlno: Any? = null,
	val biLeftThumb: Any? = null,
	val bdDevId: String? = null,
	val biBioId: String? = null,
	val biSignDate: Any? = null,
	val biLtm19794: Any? = null,
	val biRtm19794: Any? = null,
	val biSignature: String? = null,
	val biEndorsedt: Any? = null,
	val biBioCapturedDt: Any? = null,
	val biPhotoDate: Any? = null,
	val biRminutia: Any? = null,
	val biApplno: String? = null,
	val biusid: String? = null,
	val biRightThumbDate: Any? = null,
	val biTokenId: Any? = null
): Serializable


@Keep

data class DldetobjItem(
		val errorcd: String? = null,
		val bioObj: BioObj? = null,
		val dlobj: Dlobj? = null,
		val erormsg: Any? = null,
		val bioImgObj: BioImgObj? = null
): Serializable

@Keep

data class Dlresponse(
	val dldetobj: List<DldetobjItem?>? = null
): Serializable

