package com.nic.mparivahan.Sarathithreeservices.model

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
import java.io.Serializable

@Keep

data class GetApplInfoResponse(

	@field:SerializedName("responseBody")
	val responseBody: ResponseBody? = null,

	@field:SerializedName("docuUploadState")
	val docuUploadState: Boolean? = null,

	@field:SerializedName("responseMessage")
	val responseMessage: ResponseMessage? = null,

	@field:SerializedName("applcntAge")
	val applcntAge: String? = null
): Serializable

@Keep

data class GenderIndicators(

	@field:SerializedName("giGenderIndicator")
	val giGenderIndicator: Int? = null,

	@field:SerializedName("giGenderDescription")
	val giGenderDescription: String? = null,

	@field:SerializedName("giCheckUsertoken")
	val giCheckUsertoken: Any? = null,

	@field:SerializedName("giOwner")
	val giOwner: String? = null,

	@field:SerializedName("giTokenId")
	val giTokenId: Any? = null,

	@field:SerializedName("giUserId")
	val giUserId: Int? = null
): Serializable

@Keep

data class TransReqItem(

	@field:SerializedName("trRefLicvalidDt")
	val trRefLicvalidDt: String? = null,

	@field:SerializedName("trLlNo")
	val trLlNo: Any? = null,

	@field:SerializedName("trCheckUsertoken")
	val trCheckUsertoken: Any? = null,

	@field:SerializedName("trSlNo")
	val trSlNo: Int? = null,

	@field:SerializedName("trEntrydt")
	val trEntrydt: String? = null,

	@field:SerializedName("trTokenId")
	val trTokenId: Int? = null,

	@field:SerializedName("trRefLictype")
	val trRefLictype: String? = null,

	@field:SerializedName("trStatus")
	val trStatus: Any? = null,

	@field:SerializedName("trApplno")
	val trApplno: Any? = null,

	@field:SerializedName("trDigest")
	val trDigest: String? = null,

	@field:SerializedName("reasonMast")
	val reasonMast: ReasonMast? = null,

	@field:SerializedName("trRefLicno")
	val trRefLicno: String? = null,

	@field:SerializedName("veclass")
	val veclass: Veclass? = null,

	@field:SerializedName("trServiceWitdraw")
	val trServiceWitdraw: Any? = null,

	@field:SerializedName("trUserId")
	val trUserId: Int? = null,

	@field:SerializedName("trVehRegNo")
	val trVehRegNo: Any? = null,

	@field:SerializedName("trTrCd")
	val trTrCd: Int? = null,

	@field:SerializedName("trVisitNo")
	val trVisitNo: Int? = null,

	@field:SerializedName("trans")
	val trans: Trans? = null
): Serializable


@Keep

data class Qualmast(

	@field:SerializedName("qmQualdesc")
	val qmQualdesc: String? = null,

	@field:SerializedName("qmCheckUsertoken")
	val qmCheckUsertoken: Any? = null,

	@field:SerializedName("qmTokenId")
	val qmTokenId: Any? = null,

	@field:SerializedName("qmUserId")
	val qmUserId: Int? = null,

	@field:SerializedName("qmQualcd")
	val qmQualcd: Int? = null
): Serializable


@Keep

data class ReasonMast(

	@field:SerializedName("rmReasonCode")
	val rmReasonCode: Int? = null,

	@field:SerializedName("rmCheckUsertoken")
	val rmCheckUsertoken: Any? = null,

	@field:SerializedName("rmReasonDesc")
	val rmReasonDesc: String? = null,

	@field:SerializedName("rmTokenId")
	val rmTokenId: Any? = null,

	@field:SerializedName("rmUserId")
	val rmUserId: Int? = null
): Serializable

@Keep

data class ResponseBody(

	@field:SerializedName("genderIndicators")
	val genderIndicators: GenderIndicators? = null,

	@field:SerializedName("apdPermVillTownCd")
	val apdPermVillTownCd: Int? = null,

	@field:SerializedName("apdReasons")
	val apdReasons: String? = null,

	@field:SerializedName("apdPermSdcode")
	val apdPermSdcode: Int? = null,

	@field:SerializedName("qualmast")
	val qualmast: Qualmast? = null,

	@field:SerializedName("apdNprNo")
	val apdNprNo: Any? = null,

	@field:SerializedName("apdOptFaceless")
	val apdOptFaceless: String? = null,

	@field:SerializedName("apdAadhaarName")
	val apdAadhaarName: Any? = null,

	@field:SerializedName("transReq")
	val transReq: List<TransReqItem?>? = null,

	@field:SerializedName("apdPhoneNo")
	val apdPhoneNo: Any? = null,

	@field:SerializedName("apdNewaddrReq")
	val apdNewaddrReq: String? = null,

	@field:SerializedName("apdEffectDate")
	val apdEffectDate: Any? = null,

	@field:SerializedName("apdOrganDonor")
	val apdOrganDonor: Boolean? = null,

	@field:SerializedName("apdAppldt")
	val apdAppldt: String? = null,

	@field:SerializedName("apdTempLocType")
	val apdTempLocType: String? = null,

	@field:SerializedName("apdSwdLname")
	val apdSwdLname: String? = null,

	@field:SerializedName("apdTempPin")
	val apdTempPin: Int? = null,

	@field:SerializedName("apdTempSdcode")
	val apdTempSdcode: Int? = null,

	@field:SerializedName("apdRefLicNo")
	val apdRefLicNo: String? = null,

	@field:SerializedName("olaMast")
	val olaMast: OlaMast? = null,

	@field:SerializedName("apdStateCd")
	val apdStateCd: String? = null,

	@field:SerializedName("apdJuris")
	val apdJuris: Int? = null,

	@field:SerializedName("apdBloodGrp")
	val apdBloodGrp: String? = null,

	@field:SerializedName("apdPermAdd3")
	val apdPermAdd3: String? = "",

	@field:SerializedName("apdLastName")
	val apdLastName: String? = null,

	@field:SerializedName("apdPermAdd2")
	val apdPermAdd2: Any? = "",

	@field:SerializedName("apdPermAdd1")
	val apdPermAdd1: String? = "",

	@field:SerializedName("apdFirstName")
	val apdFirstName: String? = null,

	@field:SerializedName("apdNaturalName")
	val apdNaturalName: String? = null,

	@field:SerializedName("apdSwdMname")
	val apdSwdMname: Any? = null,

	@field:SerializedName("apdCitizen")
	val apdCitizen: String? = null,

	@field:SerializedName("apdRecvdMode")
	val apdRecvdMode: String? = null,

	@field:SerializedName("apdCommunityCd")
	val apdCommunityCd: Any? = null,

	@field:SerializedName("apdSwdFname")
	val apdSwdFname: String? = null,

	@field:SerializedName("apdDob")
	val apdDob: String? = null,

	@field:SerializedName("apdEsignReqd")
	val apdEsignReqd: String? = null,

	@field:SerializedName("apdBirthplace")
	val apdBirthplace: Any? = null,

	@field:SerializedName("apdBiometricMand")
	val apdBiometricMand: String? = null,

	@field:SerializedName("apdStayperiod")
	val apdStayperiod: Int? = null,

	@field:SerializedName("apdDependentRelation")
	val apdDependentRelation: String? = null,

	@field:SerializedName("apdApplno")
	val Any: Any? = null,

	@field:SerializedName("apdUserId")
	val apdUserId: Int? = null,

	@field:SerializedName("apdPermPin")
	val apdPermPin: Int? = null,

	@field:SerializedName("apdRefLicType")
	val apdRefLicType: String? = null,

	@field:SerializedName("apdEmailId")
	val apdEmailId: Any? = null,

	@field:SerializedName("apdekycopted")
	val apdekycopted: Any? = null,

	@field:SerializedName("apdIdentityMark2")
	val apdIdentityMark2: Any? = null,

	@field:SerializedName("apdAadhaarNo")
	val apdAadhaarNo: Any? = null,

	@field:SerializedName("apdIdentityMark1")
	val apdIdentityMark1: Any? = null,

	@field:SerializedName("apdPermDistCd")
	val apdPermDistCd: Int? = null,

	@field:SerializedName("apdAddclm3")
	val apdAddclm3: Any? = null,

	@field:SerializedName("apdApplicantCatg")
	val apdApplicantCatg: String? = null,

	@field:SerializedName("apdAddclm2")
	val apdAddclm2: Any? = null,

	@field:SerializedName("apdTempVillTownCd")
	val apdTempVillTownCd: Int? = null,

	@field:SerializedName("apdAddclm1")
	val apdAddclm1: Any? = null,

	@field:SerializedName("apdDigest")
	val apdDigest: String? = null,

	@field:SerializedName("apdTransType")
	val apdTransType: Any? = null,

	@field:SerializedName("apdTempAdd2")
	val apdTempAdd2: Any? = null,

	@field:SerializedName("apdFullName")
	val apdFullName: String? = null,

	@field:SerializedName("apdTempAdd3")
	val apdTempAdd3: String? = null,

	@field:SerializedName("apdTokenId")
	val apdTokenId: Int? = null,

	@field:SerializedName("apdTempAdd1")
	val apdTempAdd1: String? = null,

	@field:SerializedName("apdPermLocType")
	val apdPermLocType: String? = null,

	@field:SerializedName("apdCheckUsertoken")
	val apdCheckUsertoken: String? = null,

	@field:SerializedName("apdAltMobileNo")
	val apdAltMobileNo: Any? = null,

	@field:SerializedName("apdReasonCd")
	val apdReasonCd: Int? = null,

	@field:SerializedName("apdLltestMand")
	val apdLltestMand: String? = null,

	@field:SerializedName("apdMiddleName")
	val apdMiddleName: String? = null,

	@field:SerializedName("apdSwdFullName")
	val apdSwdFullName: String? = null,

	@field:SerializedName("apdBioidSearch")
	val apdBioidSearch: String? = null,

	@field:SerializedName("apdTempDistCd")
	val apdTempDistCd: Int? = null,

	@field:SerializedName("apdPerDetAadhaar")
	val apdPerDetAadhaar: String? = null,

	@field:SerializedName("apdMobileNo")
	val apdMobileNo: Any? = null
): Serializable

@Keep

data class ResponseMessage(

	@field:SerializedName("developerMessage")
	val developerMessage: String? = null,

	@field:SerializedName("errorCode")
	val errorCode: Any? = null,

	@field:SerializedName("messageParam")
	val messageParam: Any? = null,

	@field:SerializedName("message")
	val message: String? = null,

	@field:SerializedName("statusCode")
	val statusCode: Int? = null
): Serializable

@Keep

data class Veclass(

	@field:SerializedName("veMinAgeLl")
	val veMinAgeLl: Any? = null,

	@field:SerializedName("veBadgeIssue")
	val veBadgeIssue: Any? = null,

	@field:SerializedName("veCovcd")
	val veCovcd: Int? = null,

	@field:SerializedName("veIdpcovgrdCd")
	val veIdpcovgrdCd: Any? = null,

	@field:SerializedName("veProirity")
	val veProirity: Any? = null,

	@field:SerializedName("veShortdesc")
	val veShortdesc: String? = null,

	@field:SerializedName("veRelaxMinLl")
	val veRelaxMinLl: Any? = null,

	@field:SerializedName("veRelaxMaxDl")
	val veRelaxMaxDl: Any? = null,

	@field:SerializedName("veUserId")
	val veUserId: Int? = null,

	@field:SerializedName("veDisplayOrder")
	val veDisplayOrder: Any? = null,

	@field:SerializedName("veMaxAgeDl")
	val veMaxAgeDl: Any? = null,

	@field:SerializedName("veCatg")
	val veCatg: Any? = null,

	@field:SerializedName("veRelaxMinDl")
	val veRelaxMinDl: Any? = null,

	@field:SerializedName("veRelaxMaxLl")
	val veRelaxMaxLl: Any? = null,

	@field:SerializedName("veDlIssueable")
	val veDlIssueable: Any? = null,

	@field:SerializedName("veNoWheels")
	val veNoWheels: Any? = null,

	@field:SerializedName("veTokenId")
	val veTokenId: Any? = null,

	@field:SerializedName("veMaxAgeLl")
	val veMaxAgeLl: Any? = null,

	@field:SerializedName("veLlIssueable")
	val veLlIssueable: Any? = null,

	@field:SerializedName("veCheckUsertoken")
	val veCheckUsertoken: Any? = null,

	@field:SerializedName("veCovdesc")
	val veCovdesc: String? = null,

	@field:SerializedName("veCovabbrv")
	val veCovabbrv: String? = null,

	@field:SerializedName("veMinAgeDl")
	val veMinAgeDl: Any? = null
): Serializable

@Keep

data class Trans(

	@field:SerializedName("trEndcd")
	val trEndcd: String? = null,

	@field:SerializedName("trActionType")
	val trActionType: String? = null,

	@field:SerializedName("trTokenId")
	val trTokenId: Any? = null,

	@field:SerializedName("trCd")
	val Any: Any? = null,

	@field:SerializedName("trCovapplicable")
	val trCovapplicable: String? = null,

	@field:SerializedName("trLicType")
	val trLicType: String? = null,

	@field:SerializedName("trHoa")
	val trHoa: String? = null,

	@field:SerializedName("trScope")
	val trScope: String? = null,

	@field:SerializedName("trPrntSeperate")
	val trPrntSeperate: String? = null,

	@field:SerializedName("feeCovwise")
	val feeCovwise: String? = null,

	@field:SerializedName("trName")
	val trName: String? = null,

	@field:SerializedName("trEndtype")
	val trEndtype: String? = null,

	@field:SerializedName("trAbbrv")
	val trAbbrv: String? = null,

	@field:SerializedName("servicable")
	val servicable: String? = null,

	@field:SerializedName("trUserId")
	val trUserId: Int? = null,

	@field:SerializedName("trCdNr")
	val trCdNr: Int? = null,

	@field:SerializedName("trFlowApplicable")
	val trFlowApplicable: String? = null
): Serializable

@Keep

data class OlaMast(

	@field:SerializedName("omDistCode")
	val omDistCode: Int? = null,

	@field:SerializedName("omRtoFullname")
	val omRtoFullname: String? = null,

	@field:SerializedName("omFax")
	val omFax: String? = null,

	@field:SerializedName("omOffCdNum")
	val omOffCdNum: Any? = null,

	@field:SerializedName("omInstalloffice")
	val omInstalloffice: Any? = null,

	@field:SerializedName("omPostaladd4")
	val omPostaladd4: String? = null,

	@field:SerializedName("olaScope")
	val olaScope: String? = null,

	@field:SerializedName("olaCat")
	val olaCat: String? = null,

	@field:SerializedName("omEmailid")
	val omEmailid: String? = null,

	@field:SerializedName("omPostaladd1")
	val omPostaladd1: String? = null,

	@field:SerializedName("omPhone")
	val omPhone: String? = null,

	@field:SerializedName("omPostaladd3")
	val omPostaladd3: String? = null,

	@field:SerializedName("omPostaladd2")
	val omPostaladd2: String? = null,

	@field:SerializedName("omStCode")
	val omStCode: String? = null,

	@field:SerializedName("omTokenId")
	val omTokenId: Any? = null,

	@field:SerializedName("omOfficeTownname")
	val omOfficeTownname: String? = null,

	@field:SerializedName("omOfficecd")
	val omOfficecd: String? = null,

	@field:SerializedName("omCheckUsertoken")
	val omCheckUsertoken: Any? = null,

	@field:SerializedName("omOffType")
	val omOffType: String? = null,

	@field:SerializedName("omOfficename")
	val omOfficename: String? = null,

	@field:SerializedName("omRtoShortname")
	val omRtoShortname: String? = null,

	@field:SerializedName("omPincodeCov")
	val omPincodeCov: String? = null,

	@field:SerializedName("omOffdesig")
	val omOffdesig: String? = null,

	@field:SerializedName("omMaplink")
	val omMaplink: Any? = null,

	@field:SerializedName("omRepOffice")
	val omRepOffice: Any? = null,

	@field:SerializedName("omUserId")
	val omUserId: Int? = null
): Serializable
