package com.nic.mparivahan.dlservices.data.model

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep

data class CustomStateResponse(

		@field:SerializedName("stateCustomDetailsDto")
	val stateCustomDetailsDto: StateCustomDetailsDto? = null,

		@field:SerializedName("responseMsg")
	val responseMsg: CustomStateResponseMsg? = null
)


@Keep

data class CustomStateResponseMsg(

		@field:SerializedName("developerMessage")
		val developerMessage: String? = null,

		@field:SerializedName("message")
		val message: String? = null,

		@field:SerializedName("statusCode")
		val statusCode: Int? = null
)


@Keep

data class StateCustomDetailsDto(

		@field:SerializedName("status_code")
		val statusCode: String? = null,

		@field:SerializedName("customSt")
		val customSt: List<CustomStItem?>? = null,

		@field:SerializedName("status_desc")
		val statusDesc: String? = null
)

@Keep

data class CustomStItem(

	@field:SerializedName("isOtpMandForApplnCancel")
	val isOtpMandForApplnCancel: String? = null,

	@field:SerializedName("isLlAedlSametime")
	val isLlAedlSametime: String? = null,

	@field:SerializedName("lltestPasswordAtstall")
	val lltestPasswordAtstall: String? = null,

	@field:SerializedName("applAdharAuthenticateReqd")
	val applAdharAuthenticateReqd: Int? = null,

	@field:SerializedName("showPendingPolic")
	val showPendingPolic: String? = null,

	@field:SerializedName("isbadgetest")
	val isbadgetest: Int? = null,

	@field:SerializedName("iseditAppldataRto")
	val iseditAppldataRto: String? = null,

	@field:SerializedName("dispType")
	val dispType: Int? = null,

	@field:SerializedName("photoCapttype")
	val photoCapttype: String? = null,

	@field:SerializedName("state_name")
	val stateName: String? = null,

	@field:SerializedName("allowFrom7Dwnld")
	val allowFrom7Dwnld: Int? = null,

	@field:SerializedName("linkAadhaar")
	val linkAadhaar: Int? = null,

	@field:SerializedName("allowLlbacklog")
	val allowLlbacklog: Int? = null,

	@field:SerializedName("PersonReqSrutiny")
	val personReqSrutiny: String? = null,

	@field:SerializedName("isRedirectSpecificCntr")
	val isRedirectSpecificCntr: String? = null,

	@field:SerializedName("legCoveditAllow")
	val legCoveditAllow: Int? = null,

	@field:SerializedName("tokenId")
	val tokenId: Int? = null,

	@field:SerializedName("isDistrOncovsReqd")
	val isDistrOncovsReqd: String? = null,

	@field:SerializedName("allowDlbacklog")
	val allowDlbacklog: Any? = null,

	@field:SerializedName("isLltestAbsentPaytestfee")
	val isLltestAbsentPaytestfee: String? = null,

	@field:SerializedName("allowPrintAfterPhotoUpload")
	val allowPrintAfterPhotoUpload: String? = null,

	@field:SerializedName("isApsubStgsInorder")
	val isApsubStgsInorder: String? = null,

	@field:SerializedName("allowForm3Dwnld")
	val allowForm3Dwnld: Any? = null,

	@field:SerializedName("maxBadges")
	val maxBadges: Int? = null,

	@field:SerializedName("onlineApplicantReq")
	val onlineApplicantReq: String? = null,

	@field:SerializedName("isDispLtrReq")
	val isDispLtrReq: String? = null,

	@field:SerializedName("psvbadgeMustAtAedl")
	val psvbadgeMustAtAedl: Int? = null,

	@field:SerializedName("is4covsAutomatic")
	val is4covsAutomatic: String? = null,

	@field:SerializedName("showPendencyOnLogin")
	val showPendencyOnLogin: String? = null,

	@field:SerializedName("disableMenuOnFcfs")
	val disableMenuOnFcfs: String? = null,

	@field:SerializedName("dlrenewPrematureDays")
	val dlrenewPrematureDays: Int? = null,

	@field:SerializedName("covMappingImplDt")
	val covMappingImplDt: String? = null,

	@field:SerializedName("samebadgenoForallcovs")
	val samebadgenoForallcovs: String? = null,

	@field:SerializedName("approvalOnverif")
	val approvalOnverif: String? = null,

	@field:SerializedName("fcfsMode")
	val fcfsMode: Int? = null,

	@field:SerializedName("esignOnForm2")
	val esignOnForm2: String? = null,

	@field:SerializedName("recaptureBioAedl")
	val recaptureBioAedl: String? = null,

	@field:SerializedName("rtopinMappingReqd")
	val rtopinMappingReqd: String? = null,

	@field:SerializedName("sameproof")
	val sameproof: String? = null,

	@field:SerializedName("faceAuthenticationReq")
	val faceAuthenticationReq: String? = null,

	@field:SerializedName("paymentType")
	val paymentType: String? = null,

	@field:SerializedName("isthumbReq")
	val isthumbReq: Int? = null,

	@field:SerializedName("applValidMonths")
	val applValidMonths: Int? = null,

	@field:SerializedName("isfeeForBadgeretest")
	val isfeeForBadgeretest: Int? = null,

	@field:SerializedName("renewalfeeExemptOnsurrender")
	val renewalfeeExemptOnsurrender: String? = null,

	@field:SerializedName("nocFromOtherOffice")
	val nocFromOtherOffice: String? = null,

	@field:SerializedName("confirmationForServiceWithdraw")
	val confirmationForServiceWithdraw: String? = null,

	@field:SerializedName("isEditAppldata")
	val isEditAppldata: Any? = null,

	@field:SerializedName("allowDlBacklogAnyoffice")
	val allowDlBacklogAnyoffice: Int? = null,

	@field:SerializedName("isDobChangeReqd")
	val isDobChangeReqd: String? = null,

	@field:SerializedName("approveLlWithThumb")
	val approveLlWithThumb: String? = null,

	@field:SerializedName("isfeeForLlretest")
	val isfeeForLlretest: Int? = null,

	@field:SerializedName("firstaidcertForbadge")
	val firstaidcertForbadge: Int? = null,

	@field:SerializedName("coaMandForIdpWithinState")
	val coaMandForIdpWithinState: String? = null,

	@field:SerializedName("criteriaDlvaldtycheeck")
	val criteriaDlvaldtycheeck: String? = null,

	@field:SerializedName("userId")
	val userId: Int? = null,

	@field:SerializedName("autoschedDltest")
	val autoschedDltest: String? = null,

	@field:SerializedName("form1Required")
	val form1Required: String? = null,

	@field:SerializedName("idpprntFormat")
	val idpprntFormat: Int? = null,

	@field:SerializedName("isDltestOnSlotDt")
	val isDltestOnSlotDt: String? = null,

	@field:SerializedName("recaptureBioRenewal")
	val recaptureBioRenewal: String? = null,

	@field:SerializedName("smsToApplicantStg")
	val smsToApplicantStg: String? = null,

	@field:SerializedName("llreqdForeignDl")
	val llreqdForeignDl: String? = null,

	@field:SerializedName("isApprovAtLltest")
	val isApprovAtLltest: Int? = null,

	@field:SerializedName("isrefrcoursereqBadge")
	val isrefrcoursereqBadge: String? = null,

	@field:SerializedName("allowcancelafterfeepaid")
	val allowcancelafterfeepaid: String? = null,

	@field:SerializedName("llThumbVerifyState")
	val llThumbVerifyState: Int? = null,

	@field:SerializedName("whetherCmv2019ApplicableType")
	val whetherCmv2019ApplicableType: String? = null,

	@field:SerializedName("clMinAge")
	val clMinAge: Int? = null,

	@field:SerializedName("allowAddrAppl")
	val allowAddrAppl: String? = null,

	@field:SerializedName("isFcfsReq")
	val isFcfsReq: String? = null,

	@field:SerializedName("fcfsLastndays")
	val fcfsLastndays: String? = null,

	@field:SerializedName("issignReq")
	val issignReq: Int? = null,

	@field:SerializedName("signCapttype")
	val signCapttype: String? = null,

	@field:SerializedName("clValidityYrs")
	val clValidityYrs: Int? = null,

	@field:SerializedName("allowCancelAfterDltest")
	val allowCancelAfterDltest: Int? = null,

	@field:SerializedName("lldlSameTime")
	val lldlSameTime: Int? = null,

	@field:SerializedName("covlistType")
	val covlistType: String? = null,

	@field:SerializedName("allowChangeRtoAfterFee")
	val allowChangeRtoAfterFee: String? = null,

	@field:SerializedName("coaMandOtherRtos")
	val coaMandOtherRtos: String? = null,

	@field:SerializedName("isDispatchHandReqd")
	val isDispatchHandReqd: String? = null,

	@field:SerializedName("skipApplflowsDlbkg")
	val skipApplflowsDlbkg: String? = null,

	@field:SerializedName("dlThumbVerifyStage")
	val dlThumbVerifyStage: Int? = null,

	@field:SerializedName("llreqdRenewRetest")
	val llreqdRenewRetest: String? = null,

	@field:SerializedName("newaddrReq")
	val newaddrReq: String? = null,

	@field:SerializedName("tr1yrCutoffDt")
	val tr1yrCutoffDt: String? = null,

	@field:SerializedName("isUsrLoginFrmOtherRtoip")
	val isUsrLoginFrmOtherRtoip: String? = null,

	@field:SerializedName("multicovLl")
	val multicovLl: Int? = null,

	@field:SerializedName("feercptValidityMonth")
	val feercptValidityMonth: Int? = null,

	@field:SerializedName("pushAppldataTo")
	val pushAppldataTo: Int? = null,

	@field:SerializedName("dlclubEffectiveValidityDates")
	val dlclubEffectiveValidityDates: String? = null,

	@field:SerializedName("isvisadetMandator")
	val isvisadetMandator: String? = null,

	@field:SerializedName("allowDlClubExpiredLicence")
	val allowDlClubExpiredLicence: String? = null,

	@field:SerializedName("dlprntFormat")
	val dlprntFormat: Int? = null,

	@field:SerializedName("isRecordDltestAbsent")
	val isRecordDltestAbsent: Int? = null,

	@field:SerializedName("isSeatApplicable")
	val isSeatApplicable: String? = null,

	@field:SerializedName("state_code")
	val stateCode: String? = null,

	@field:SerializedName("dlReprintAllowedDays")
	val dlReprintAllowedDays: Int? = null,

	@field:SerializedName("dleditAllowedNumtrans")
	val dleditAllowedNumtrans: Int? = null,

	@field:SerializedName("licenceEffectiveDt")
	val licenceEffectiveDt: String? = null,

	@field:SerializedName("form1aRequired")
	val form1aRequired: String? = null,

	@field:SerializedName("isOthoffDlEditable")
	val isOthoffDlEditable: String? = null,

	@field:SerializedName("isappmntForLlretest")
	val isappmntForLlretest: Int? = null,

	@field:SerializedName("approveDlWithThumb")
	val approveDlWithThumb: String? = null,

	@field:SerializedName("effappldtForrenewal")
	val effappldtForrenewal: String? = null,

	@field:SerializedName("badgeNumberFormat")
	val badgeNumberFormat: String? = null,

	@field:SerializedName("allowOtherstateLl")
	val allowOtherstateLl: String? = null,

	@field:SerializedName("dleditAllowedDays")
	val dleditAllowedDays: Int? = null,

	@field:SerializedName("skipappmntRtoDltest")
	val skipappmntRtoDltest: String? = null,

	@field:SerializedName("allowClBacklogAnyoffice")
	val allowClBacklogAnyoffice: String? = null,

	@field:SerializedName("isS1s2bioconsiderable")
	val isS1s2bioconsiderable: String? = null,

	@field:SerializedName("isfeeForClretest")
	val isfeeForClretest: Int? = null,

	@field:SerializedName("allowApplLlbkgApprPend")
	val allowApplLlbkgApprPend: String? = null,

	@field:SerializedName("allowLlBacklogAnyoffice")
	val allowLlBacklogAnyoffice: Int? = null,

	@field:SerializedName("restrictDlspCamplistTousr")
	val restrictDlspCamplistTousr: String? = null,

	@field:SerializedName("isphotoReq")
	val isphotoReq: Int? = null,

	@field:SerializedName("skipRtoSelectionAtlogin")
	val skipRtoSelectionAtlogin: String? = null,

	@field:SerializedName("DslAttendanceAuthentication")
	val dslAttendanceAuthentication: Int? = null,

	@field:SerializedName("isImplicitLlapprovalReqd")
	val isImplicitLlapprovalReqd: Int? = null,

	@field:SerializedName("captbioNewdl")
	val captbioNewdl: String? = null,

	@field:SerializedName("expLmvtrExmptRenewal")
	val expLmvtrExmptRenewal: String? = null,

	@field:SerializedName("clRenewalPeriodAdv")
	val clRenewalPeriodAdv: Int? = null,

	@field:SerializedName("doclistType")
	val doclistType: String? = null,

	@field:SerializedName("ispvreqforbadge")
	val ispvreqforbadge: String? = null,

	@field:SerializedName("campOnHolidays")
	val campOnHolidays: String? = null,

	@field:SerializedName("isIpBindingAllowed")
	val isIpBindingAllowed: String? = null,

	@field:SerializedName("maxDledits")
	val maxDledits: Int? = null,

	@field:SerializedName("allowClbacklog")
	val allowClbacklog: Any? = null,

	@field:SerializedName("insLlsByColleges")
	val insLlsByColleges: Int? = null,

	@field:SerializedName("smsOnDlApproval")
	val smsOnDlApproval: String? = null,

	@field:SerializedName("isDltestAbsentPaytestfee")
	val isDltestAbsentPaytestfee: Int? = null,

	@field:SerializedName("isfeeForLltest")
	val isfeeForLltest: Int? = null,

	@field:SerializedName("allowAddrChangeAtDlservReqst")
	val allowAddrChangeAtDlservReqst: String? = null,

	@field:SerializedName("allowApplDlbkgApprPend")
	val allowApplDlbkgApprPend: String? = null,

	@field:SerializedName("captbioDltrans")
	val captbioDltrans: String? = null,

	@field:SerializedName("loginAuthMode")
	val loginAuthMode: String? = null,

	@field:SerializedName("allowApplClbkgApprPend")
	val allowApplClbkgApprPend: String? = null
)
