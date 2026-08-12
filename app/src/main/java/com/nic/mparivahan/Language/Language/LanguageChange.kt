package com.nic.mparivahan.Conts

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Paint
import android.text.SpannableString
import android.text.style.UnderlineSpan
import android.util.Log
import android.view.View
import android.widget.TextView
import androidx.appcompat.widget.AppCompatButton
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.databinding.AadhaarToAddressBinding
import com.nic.mparivahan.databinding.AccidentDashboardBinding
import com.nic.mparivahan.databinding.ActivityAccidentDashboardBinding
import com.nic.mparivahan.databinding.ActivityAccidentFeedbackBinding
import com.nic.mparivahan.databinding.ActivityAccidentHistoryBinding
import com.nic.mparivahan.databinding.ActivityAccidentReportBinding
import com.nic.mparivahan.databinding.ActivityAddContactScreenBinding
import com.nic.mparivahan.databinding.ActivityAllocateStatusDetailsBinding
import com.nic.mparivahan.databinding.ActivityAllotmentLetterBinding
import com.nic.mparivahan.databinding.ActivityAllotmentLetterDetailsBinding
import com.nic.mparivahan.databinding.ActivityAppDetailsScreenBinding
import com.nic.mparivahan.databinding.ActivityAppNumberScreenBinding
import com.nic.mparivahan.databinding.ActivityApplCancelVerifyMobileBinding
import com.nic.mparivahan.databinding.ActivityApplicationCancelBinding
import com.nic.mparivahan.databinding.ActivityApplicationDetailsBinding
import com.nic.mparivahan.databinding.ActivityApplicationStatusBinding
import com.nic.mparivahan.databinding.ActivityAuctionStatusBinding
import com.nic.mparivahan.databinding.ActivityAvailableFancyNumberListBinding
import com.nic.mparivahan.databinding.ActivityAvailableFancyNumberStatusBinding
import com.nic.mparivahan.databinding.ActivityChallanTransactionBinding
import com.nic.mparivahan.databinding.ActivityChangeAddressLlBinding
import com.nic.mparivahan.databinding.ActivityChangeNameClBinding
import com.nic.mparivahan.databinding.ActivityChangeNameLlBinding
import com.nic.mparivahan.databinding.ActivityChangeOfAddressBinding
import com.nic.mparivahan.databinding.ActivityChangeOfAddressClBinding
import com.nic.mparivahan.databinding.ActivityChangeOfAddressConfirmationBinding
import com.nic.mparivahan.databinding.ActivityChangeOfAddressTooBinding
import com.nic.mparivahan.databinding.ActivityChangeOfNameBinding
import com.nic.mparivahan.databinding.ActivityCheckPostReceiptDetailsBinding
import com.nic.mparivahan.databinding.ActivityCheckPostReceiptStatusBinding
import com.nic.mparivahan.databinding.ActivityCheckPostSearchListBinding
import com.nic.mparivahan.databinding.ActivityClDetailsBinding
import com.nic.mparivahan.databinding.ActivityClDetailsTopBinding
import com.nic.mparivahan.databinding.ActivityClDocumentsUploadBinding
import com.nic.mparivahan.databinding.ActivityClPhotoSignatureBinding
import com.nic.mparivahan.databinding.ActivityClRtoSelectBinding
import com.nic.mparivahan.databinding.ActivityClServicesMsBinding
import com.nic.mparivahan.databinding.ActivityClSotsBinding
import com.nic.mparivahan.databinding.ActivityClSubmitScreenBinding
import com.nic.mparivahan.databinding.ActivityComplaintBinding
import com.nic.mparivahan.databinding.ActivityCompoundingFee2Binding
import com.nic.mparivahan.databinding.ActivityConfirmMobNoBinding
import com.nic.mparivahan.databinding.ActivityContactUsBinding
import com.nic.mparivahan.databinding.ActivityCovApplicationBinding
import com.nic.mparivahan.databinding.ActivityCovDetailsBinding
import com.nic.mparivahan.databinding.ActivityCovListBinding
import com.nic.mparivahan.databinding.ActivityDLServiceHomeBinding
import com.nic.mparivahan.databinding.ActivityDLVirtualRcScreenBinding
import com.nic.mparivahan.databinding.ActivityDeleteAccountBinding
import com.nic.mparivahan.databinding.ActivityDlAddressDetailsBinding
import com.nic.mparivahan.databinding.ActivityDlAppBinding
import com.nic.mparivahan.databinding.ActivityDlCovBinding
import com.nic.mparivahan.databinding.ActivityDlDashboardNewBinding
import com.nic.mparivahan.databinding.ActivityDlDrivingSchoolBinding
import com.nic.mparivahan.databinding.ActivityDlExtractBinding
import com.nic.mparivahan.databinding.ActivityDlMobUpdateOtpBinding
import com.nic.mparivahan.databinding.ActivityDlPersonalDetailsBinding
import com.nic.mparivahan.databinding.ActivityDlRenewalBinding
import com.nic.mparivahan.databinding.ActivityDlRenewalSlotsBinding
import com.nic.mparivahan.databinding.ActivityDlReplacementBinding
import com.nic.mparivahan.databinding.ActivityDlServciesMainViewScreenBinding
import com.nic.mparivahan.databinding.ActivityDlServiceAcknowBinding
import com.nic.mparivahan.databinding.ActivityDlSlotsAcknowBinding
import com.nic.mparivahan.databinding.ActivityDlStatusDocumentsBinding
import com.nic.mparivahan.databinding.ActivityDlStatusPhotoSignBinding
import com.nic.mparivahan.databinding.ActivityDlTransactionBinding
import com.nic.mparivahan.databinding.ActivityDownloadCheckPostReceipt2Binding
import com.nic.mparivahan.databinding.ActivityDownloadCheckpostTaxReceiptListBinding
import com.nic.mparivahan.databinding.ActivityDownloadFormsBinding
import com.nic.mparivahan.databinding.ActivityDownloadReceiptBinding
import com.nic.mparivahan.databinding.ActivityDuplicateClBinding
import com.nic.mparivahan.databinding.ActivityDuplicateDlBinding
import com.nic.mparivahan.databinding.ActivityDuplicateFitnessCertificateBinding
import com.nic.mparivahan.databinding.ActivityDuplicateLlBinding
import com.nic.mparivahan.databinding.ActivityEchallanVirtualCourtBinding
import com.nic.mparivahan.databinding.ActivityEditAppOtpBinding
import com.nic.mparivahan.databinding.ActivityEditAppPersonalDetailsBinding
import com.nic.mparivahan.databinding.ActivityEditApplAddressBinding
import com.nic.mparivahan.databinding.ActivityEditLearnerApplBinding
import com.nic.mparivahan.databinding.ActivityFancyFeeReceiptBinding
import com.nic.mparivahan.databinding.ActivityFeesDetailsScreenBinding
import com.nic.mparivahan.databinding.ActivityFeetAfterPaymentBinding
import com.nic.mparivahan.databinding.ActivityGroDetailsBinding
import com.nic.mparivahan.databinding.ActivityHillReligionBinding
import com.nic.mparivahan.databinding.ActivityIssueInternationalPermitBinding
import com.nic.mparivahan.databinding.ActivityLearnerLicenceAadharBinding
import com.nic.mparivahan.databinding.ActivityLearnerLicenceAddressBinding
import com.nic.mparivahan.databinding.ActivityLlAppDetailsBinding
import com.nic.mparivahan.databinding.ActivityLlApplicationNumberBinding
import com.nic.mparivahan.databinding.ActivityLlAppointmentBinding
import com.nic.mparivahan.databinding.ActivityLlBinding
import com.nic.mparivahan.databinding.ActivityLlDetailsBinding
import com.nic.mparivahan.databinding.ActivityLlDocumentUploadBinding
import com.nic.mparivahan.databinding.ActivityLlMobileOtpBinding
import com.nic.mparivahan.databinding.ActivityLlPhotoSignatureBinding
import com.nic.mparivahan.databinding.ActivityLlRtoBinding
import com.nic.mparivahan.databinding.ActivityLlStoltsAckBinding
import com.nic.mparivahan.databinding.ActivityMainBinding
import com.nic.mparivahan.databinding.ActivityMiscellaneousFeePaymentBinding
import com.nic.mparivahan.databinding.ActivityMobSearchBinding
import com.nic.mparivahan.databinding.ActivityMobUpdateAdharBinding
import com.nic.mparivahan.databinding.ActivityMobileOtpScreenBinding
import com.nic.mparivahan.databinding.ActivityNearByPlacesBinding
import com.nic.mparivahan.databinding.ActivityNewClOneBinding
import com.nic.mparivahan.databinding.ActivityNewClSubmitScreenBinding
import com.nic.mparivahan.databinding.ActivityNewClThreeBinding
import com.nic.mparivahan.databinding.ActivityNewClTwoBinding
import com.nic.mparivahan.databinding.ActivityNewDlSearchBinding
import com.nic.mparivahan.databinding.ActivityNewLearnerPersonalDetailsBinding
import com.nic.mparivahan.databinding.ActivityNewLearnerTrainingBinding
import com.nic.mparivahan.databinding.ActivityNomineeAndInsuranceDetailBinding
import com.nic.mparivahan.databinding.ActivityPaymentChallanBinding
import com.nic.mparivahan.databinding.ActivityPucccertificateDownloadBinding
import com.nic.mparivahan.databinding.ActivityRcDashboardBinding
import com.nic.mparivahan.databinding.ActivityRcreleaseBinding
import com.nic.mparivahan.databinding.ActivityRenewalClBinding
import com.nic.mparivahan.databinding.ActivityRenewalOfNpauthorizationPermitBinding
import com.nic.mparivahan.databinding.ActivityRenewalOfPermitBinding
import com.nic.mparivahan.databinding.ActivityRenewalOfPermitMainScreenBinding
import com.nic.mparivahan.databinding.ActivityReportTrafficBinding
import com.nic.mparivahan.databinding.ActivityReportedHistoryBinding
import com.nic.mparivahan.databinding.ActivityRunningAuctionBinding
import com.nic.mparivahan.databinding.ActivitySarathiMobileUpdateBinding
import com.nic.mparivahan.databinding.ActivitySarthiDobChangeBinding
import com.nic.mparivahan.databinding.ActivitySearchChallanBinding
import com.nic.mparivahan.databinding.ActivitySearchChallanListBinding
import com.nic.mparivahan.databinding.ActivitySearchChallanOnlineBinding
import com.nic.mparivahan.databinding.ActivitySearchDashboardBinding
import com.nic.mparivahan.databinding.ActivitySearchDlBinding
import com.nic.mparivahan.databinding.ActivitySearchNumberBinding
import com.nic.mparivahan.databinding.ActivitySearchPrintChallanBinding
import com.nic.mparivahan.databinding.ActivitySearchPrintChallanListBinding
import com.nic.mparivahan.databinding.ActivitySearchRcBinding
import com.nic.mparivahan.databinding.ActivitySharedRcScreenBinding
import com.nic.mparivahan.databinding.ActivitySosHomeScreenBinding
import com.nic.mparivahan.databinding.ActivityTaxCalculateBinding
import com.nic.mparivahan.databinding.ActivityTmsStatusBinding
import com.nic.mparivahan.databinding.ActivityTrafficDashboardBinding
import com.nic.mparivahan.databinding.ActivityTrafficFragmentBinding
import com.nic.mparivahan.databinding.ActivityTrafficHistoryBinding
import com.nic.mparivahan.databinding.ActivityTrafficHomehistoryBinding
import com.nic.mparivahan.databinding.ActivityUserDetailsBinding
import com.nic.mparivahan.databinding.ActivityVahanAlterationOfVehicleBinding
import com.nic.mparivahan.databinding.ActivityVahanChangeOfAddressBinding
import com.nic.mparivahan.databinding.ActivityVahanConfirmUpdateMobileBinding
import com.nic.mparivahan.databinding.ActivityVahanDuplicatePermitActivityBinding
import com.nic.mparivahan.databinding.ActivityVahanGenerateOTPScreenBinding
import com.nic.mparivahan.databinding.ActivityVahanMainViewScreenBinding
import com.nic.mparivahan.databinding.ActivityVahanPaymentStatusScreenBinding
import com.nic.mparivahan.databinding.ActivityVahanProcessWithAdharBinding
import com.nic.mparivahan.databinding.ActivityVahanRcSurrenderBinding
import com.nic.mparivahan.databinding.ActivityVahanSelectServiceScreenBinding
import com.nic.mparivahan.databinding.ActivityVahanUpdateMobileBinding
import com.nic.mparivahan.databinding.ActivityVehicleTranscationBinding
import com.nic.mparivahan.databinding.ActivityVerifyMobileNumberUserRegisterBinding
import com.nic.mparivahan.databinding.ActivityVerifyPaymentChallanListBinding
import com.nic.mparivahan.databinding.ActivityVerifyPendingTransactionBinding
import com.nic.mparivahan.databinding.ActivityViewAccidentDetailsBinding
import com.nic.mparivahan.databinding.ActivityViewComplaintDetailsBinding
import com.nic.mparivahan.databinding.ActivityViewDocScreenBinding
import com.nic.mparivahan.databinding.ActivityVirtualRcScreenBinding
import com.nic.mparivahan.databinding.ApplicationStatusNewBinding
import com.nic.mparivahan.databinding.ChallanDemoResponsePaymentBinding
import com.nic.mparivahan.databinding.ChallanPaymentWebviewBinding
import com.nic.mparivahan.databinding.ChangeMpinBinding
import com.nic.mparivahan.databinding.ChangeofaddressMultiBinding
import com.nic.mparivahan.databinding.CitizenSentinelFragementBinding
import com.nic.mparivahan.databinding.ConfirmPop1Binding
import com.nic.mparivahan.databinding.CreaterRcAlertsBinding
import com.nic.mparivahan.databinding.DashboardAlertsBinding
import com.nic.mparivahan.databinding.DashboardBottomSheetDialogBinding
import com.nic.mparivahan.databinding.DlServiceViewDetailsBinding
import com.nic.mparivahan.databinding.DlServices11Binding
import com.nic.mparivahan.databinding.DlVirtualscreenBinding
import com.nic.mparivahan.databinding.DownloadFormsLieraBinding
import com.nic.mparivahan.databinding.EchallanPaymentReprintReceiptActivityBinding
import com.nic.mparivahan.databinding.EchallanPaymentTranscationActivityBinding
import com.nic.mparivahan.databinding.EditApplSelectedCovDetailsBinding
import com.nic.mparivahan.databinding.EvidenceVideoPlayBinding
import com.nic.mparivahan.databinding.FetchVahanTransactionsBinding
import com.nic.mparivahan.databinding.FragmentAccidentReportDetailBinding
import com.nic.mparivahan.databinding.FragmentAccidentReportListBinding
import com.nic.mparivahan.databinding.FragmentComplaintListBinding
import com.nic.mparivahan.databinding.FragmentComplaintReportDetailBinding
import com.nic.mparivahan.databinding.FragmentFeedbackBinding
import com.nic.mparivahan.databinding.FragmentReportAccidentBinding
import com.nic.mparivahan.databinding.FragmentReportTrafficViolationBinding
import com.nic.mparivahan.databinding.FragmentVehicleDetailsBinding
import com.nic.mparivahan.databinding.HptterminationMultiServiceBinding
import com.nic.mparivahan.databinding.HypoContinustionMultiBinding
import com.nic.mparivahan.databinding.HyptadditionMultiBinding
import com.nic.mparivahan.databinding.IssueofduplicateRcMultiBinding
import com.nic.mparivahan.databinding.LayoutAplicationTransactionStatusBinding
import com.nic.mparivahan.databinding.LayoutApplicationVehicleServicesBinding
import com.nic.mparivahan.databinding.MsgDialogBinding
import com.nic.mparivahan.databinding.MultiserviceConfirmationBinding
import com.nic.mparivahan.databinding.MultiserviceFeelayoutBinding
import com.nic.mparivahan.databinding.MultiservicelayoutBinding
import com.nic.mparivahan.databinding.MvvmForgetPinBinding
import com.nic.mparivahan.databinding.MvvmNewPinBinding
import com.nic.mparivahan.databinding.MvvmSignInBinding
import com.nic.mparivahan.databinding.MvvmSignOptionBinding
import com.nic.mparivahan.databinding.MvvmSignUpBinding
import com.nic.mparivahan.databinding.NewMyDocActivityBinding
import com.nic.mparivahan.databinding.NomineeLayoutBinding
import com.nic.mparivahan.databinding.NominesLayoutBinding
import com.nic.mparivahan.databinding.RcPartucalarLayoutBinding
import com.nic.mparivahan.databinding.RccanceltionBinding
import com.nic.mparivahan.databinding.SarthiAdharLayoutBinding
import com.nic.mparivahan.databinding.Screen7MainBinding
import com.nic.mparivahan.databinding.SearchChallanDetailsBinding
import com.nic.mparivahan.databinding.SearchChallanStatusLayoutBinding
import com.nic.mparivahan.databinding.SelectedWithdrawnListBinding
import com.nic.mparivahan.databinding.SellerBuyerSelectionActivityBinding
import com.nic.mparivahan.databinding.ServiceWithdrawnApplDetailsBinding
import com.nic.mparivahan.databinding.ServiceWithdrawnOtpVerifyBinding
import com.nic.mparivahan.databinding.SettingActivityBinding
import com.nic.mparivahan.databinding.TemporaryPermitActivityBinding
import com.nic.mparivahan.databinding.TrafficDashboardBinding
import com.nic.mparivahan.databinding.TranferOfOwnerShipConfirmationSellerBinding
import com.nic.mparivahan.databinding.TransferOfOwnershipSellerBinding
import com.nic.mparivahan.databinding.VahanConfirmationFacelessBinding
import com.nic.mparivahan.databinding.VahanDmsActivityBinding
import com.nic.mparivahan.databinding.VahanDuplicateRcBinding
import com.nic.mparivahan.databinding.VahanHypothecationAdditionBinding
import com.nic.mparivahan.databinding.VahanHypothecationContinuationBinding
import com.nic.mparivahan.databinding.VahanHypothecationTerminationBinding
import com.nic.mparivahan.databinding.VahanMultiServiceDmsBinding
import com.nic.mparivahan.databinding.VahanNocBinding
import com.nic.mparivahan.databinding.VahanSlotBookingBinding
import com.nic.mparivahan.databinding.VahanSlotSuccessBookedBinding
import com.nic.mparivahan.databinding.VahanTransferOwnershipBinding
import com.nic.mparivahan.databinding.ValidateotpBinding
import com.nic.mparivahan.databinding.ViewRcChallanBinding
import com.nic.mparivahan.databinding.VirtualDocumentLayoutBinding

class LanguageChange {

    companion object {

        fun AccidentDashboardClass(context: Context, binding: ActivityAccidentDashboardBinding) {

            var languageSession = LanguageKeySession(context)

            binding.logoRegAccRepo.text = languageSession.getPrefsData(
                LanguageConstants.cs_repAccdntReport, context.getString(R.string.register_report)
            )

            binding.logoDashboard.text = languageSession.getPrefsData(
                LanguageConstants.cs_dashboard,
                context.getString(R.string.dashboard)
            )

            binding.logoRepoAccHist.text = languageSession.getPrefsData(
                LanguageConstants.cs_repAccdnt_regaccHistory,
                "Reported Accident History"
            )

            binding.tvLastAccRepo.text = languageSession.getPrefsData(
                LanguageConstants.cs_repAccdnt_lastRepAccdnt,
                "Last Accident Report"
            )
            binding.tvAccId.text = languageSession.getPrefsData(
                LanguageConstants.cs_repAccdnt_AccdntID,
                "Accident ID"
            )

            binding.tvVehicleNo.text = languageSession.getPrefsData(
                LanguageConstants.VEHICLE_NUMBER,
                context.getString(R.string.vehicle_number)
            )

            binding.tvViolaDate.text = languageSession.getPrefsData(
                LanguageConstants.cs_DateTime,
                "Date &amp; Time"
            )

            binding.tvStatus.text = languageSession.getPrefsData(
                LanguageConstants.BTN_CHALLAN_STATUS,
                context.getString(R.string.status)
            )

            binding.tvLocation.text = languageSession.getPrefsData(
                LanguageConstants.cs_Location,
                context.getString(R.string.location_txt)
            )

            binding.txtViewDetails.text = languageSession.getPrefsData(
                LanguageConstants.view_details,
                "View Details"
            )
        }

        fun AccidentFeedbackClass(context: Context, binding: ActivityAccidentFeedbackBinding) {

            var languageSession = LanguageKeySession(context)

            binding.tvName.text = languageSession.getPrefsData(
                LanguageConstants.Name_text, context.getString(R.string.name)
            )

            binding.tvEmailId.text = languageSession.getPrefsData(
                LanguageConstants.Email_id,
                context.getString(R.string.email_id)
            )

            binding.tvDescription.text = languageSession.getPrefsData(
                LanguageConstants.cs_FeedbackDesc,
                "Description ( Max 250 Characters )"
            )

            binding.editTextTextMultiLine.hint = languageSession.getPrefsData(
                LanguageConstants.help_support_write,
                "Enter feedback ( Minimum 30 Characters )"
            )
            binding.btnFeedback.text = languageSession.getPrefsData(
                LanguageConstants.cs_EnterFeedback,
                "Send Feedback"
            )
        }

        fun AccidentHistoryClass(context: Context, binding: ActivityAccidentHistoryBinding) {

            var languageSession = LanguageKeySession(context)

            binding.logoRegAccRepo.text = languageSession.getPrefsData(
                LanguageConstants.cs_repAccdntReport, context.getString(R.string.register_report)
            )

            binding.logoDashboard.text = languageSession.getPrefsData(
                LanguageConstants.cs_dashboard,
                context.getString(R.string.dashboard)
            )

            binding.logoRepoAccHist.text = languageSession.getPrefsData(
                LanguageConstants.reported_acc_history,
                "Reported Accident History"
            )

            binding.tvAccRepoHist.text = languageSession.getPrefsData(
                LanguageConstants.cs_repAccdnt_History,
                "Accident Report History"
            )
            binding.evStartDate.hint = languageSession.getPrefsData(
                LanguageConstants.cs_repAccdnt_His_StartDate,
                "Start Date"
            )

            binding.evEndDate.hint = languageSession.getPrefsData(
                LanguageConstants.cs_repAccdnt_His_EndDate,
                "End Date"
            )

            binding.txtViewDetails.hint = languageSession.getPrefsData(
                LanguageConstants.cs_show,
                "Show"
            )
        }

        fun AccidentReportClass(context: Context, binding: ActivityAccidentReportBinding) {

            var languageSession = LanguageKeySession(context)

            binding.logoRegAccRepo.text = languageSession.getPrefsData(
                LanguageConstants.cs_repAccdntReport, context.getString(R.string.register_report)
            )

            binding.logoDashboard.text = languageSession.getPrefsData(
                LanguageConstants.cs_dashboard,
                context.getString(R.string.dashboard)
            )

            binding.logoRepoAccHist.text = languageSession.getPrefsData(
                LanguageConstants.reported_acc_history,
                "Reported Accident History"
            )

            binding.tvNote.text = languageSession.getPrefsData(
                LanguageConstants.cs_note,
                "Note: Video size must be equal or less than 8 MB"
            )
            binding.tvVehicleNo.text = languageSession.getPrefsData(
                LanguageConstants.cs_repAccdnt_vehicleNo,
                "Vehicle No. (Max. 10 Characters)"
            )

            binding.tvLocation.text = languageSession.getPrefsData(
                LanguageConstants.cs_repAccdnt_acdntLocation,
                "Accident Location (Max. 250 Characters)"
            )
            binding.tvDate.text = languageSession.getPrefsData(
                LanguageConstants.cs_date,
                "Date"
            )
            binding.tvTime.text = languageSession.getPrefsData(
                LanguageConstants.cs_time,
                "Time"
            )
            binding.tvState.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_STATE,
                "State"
            )

            binding.tvComment.text = languageSession.getPrefsData(
                LanguageConstants.cs_repAccdnt_comment,
                "Comment (Max. 500 Characters)"
            )

            binding.submitAccReport.text = languageSession.getPrefsData(
                LanguageConstants.cs_regBtnTitle,
                "Register"
            )

        }

        fun TrafficDashboardClass(context: Context, binding: ActivityTrafficDashboardBinding) {

            var languageSession = LanguageKeySession(context)

            binding.logoRegCompln.text = languageSession.getPrefsData(
                LanguageConstants.cs_TrafficReport, "Register Complaint"
            )

            binding.logoDashboard.text = languageSession.getPrefsData(
                LanguageConstants.cs_dashboard,
                context.getString(R.string.dashboard)
            )

            binding.logoComplHist.text = languageSession.getPrefsData(
                LanguageConstants.cs_TrafficReportCompHistory,
                context.getString(R.string.comp_history)
            )

            binding.titleReportViolation.text = languageSession.getPrefsData(
                LanguageConstants.cs_trafficReport_lastRepViolation,
                "Last Reported Violation"
            )
            binding.titleViolationid.text = languageSession.getPrefsData(
                LanguageConstants.cs_repAccdnt_AccdntID,
                "Violation ID"
            )

            binding.titleVehicleno.text = languageSession.getPrefsData(
                LanguageConstants.VEHICLE_NUMBER,
                context.getString(R.string.vehicle_number)
            )

            binding.titleViolationDate.text = languageSession.getPrefsData(
                LanguageConstants.cs_DateTime,
                "Date & Time"
            )

            binding.titleStatus.text = languageSession.getPrefsData(
                LanguageConstants.BTN_CHALLAN_STATUS,
                context.getString(R.string.status)
            )

            binding.titleLocation.text = languageSession.getPrefsData(
                LanguageConstants.cs_Location,
                context.getString(R.string.location_txt)
            )

            binding.txtViewDetails.text = languageSession.getPrefsData(
                LanguageConstants.view_details,
                "View Details"
            )

            binding.titleStatistics.text = languageSession.getPrefsData(
                LanguageConstants.Statistics,
                "Statistics"
            )

        }

        fun TrafficFeedbackClass(context: Context, binding: ActivityTrafficFragmentBinding) {

            var languageSession = LanguageKeySession(context)

            binding.tvName.text = languageSession.getPrefsData(
                LanguageConstants.Name_text, context.getString(R.string.name)
            )

            binding.tvEmailId.text = languageSession.getPrefsData(
                LanguageConstants.Email_id,
                context.getString(R.string.email_id)
            )

            binding.tvDescription.text = languageSession.getPrefsData(
                LanguageConstants.cs_FeedbackDesc,
                "Description ( Max 250 Characters )"
            )

            /*
                        binding.editTextTextMultiLine.hint = languageSession.getPrefsData(
                            LanguageConstants.cs_EnterFeedback,
                            "Enter feedback ( Minimum 30 Characters )"
                        )
            */
            binding.btnFeedback.text = languageSession.getPrefsData(
                LanguageConstants.cs_sendFeedback,
                "Send Feedback"
            )
        }

        fun TrafficHistoryClass(context: Context, binding: ActivityTrafficHistoryBinding) {

            var languageSession = LanguageKeySession(context)
            binding.logoRegCompln.text = languageSession.getPrefsData(
                LanguageConstants.cs_TrafficReport, "Register Complaint"
            )
            binding.logoDashboard.text = languageSession.getPrefsData(
                LanguageConstants.cs_dashboard,
                context.getString(R.string.dashboard)
            )

            binding.logoComplHist.text = languageSession.getPrefsData(
                LanguageConstants.cs_TrafficReportCompHistory,
                context.getString(R.string.comp_history)
            )

            binding.titleCompnHist.text = languageSession.getPrefsData(
                LanguageConstants.cs_TrafficReportCompHistory,
                "Complaint History"
            )
            binding.evStartDate.hint = languageSession.getPrefsData(
                LanguageConstants.cs_repAccdnt_His_StartDate,
                "Start Date"
            )

            binding.evEndDate.hint = languageSession.getPrefsData(
                LanguageConstants.cs_repAccdnt_His_EndDate,
                "End Date"
            )

            binding.txtViewDetails.text = languageSession.getPrefsData(
                LanguageConstants.cs_show,
                "Show"
            )
        }


        fun TrafficHistoryHomeClass(context: Context, binding: ActivityTrafficHomehistoryBinding) {
            var languageSession = LanguageKeySession(context)
            binding.logoRegCompln.text = languageSession.getPrefsData(
                LanguageConstants.cs_TrafficReport, "Register Complaint"
            )
            binding.logoDashboard.text = languageSession.getPrefsData(
                LanguageConstants.cs_dashboard,
                context.getString(R.string.dashboard)
            )

            binding.logoComplHist.text = languageSession.getPrefsData(
                LanguageConstants.cs_TrafficReportCompHistory,
                context.getString(R.string.comp_history)
            )

            binding.titleCompnHist.text = languageSession.getPrefsData(
                LanguageConstants.cs_TrafficReportCompHistory,
                "Complaint History"
            )
            binding.evStartDate.hint = languageSession.getPrefsData(
                LanguageConstants.cs_repAccdnt_His_StartDate,
                "Start Date"
            )

            binding.evEndDate.hint = languageSession.getPrefsData(
                LanguageConstants.cs_repAccdnt_His_EndDate,
                "End Date"
            )

            binding.txtViewDetails.text = languageSession.getPrefsData(
                LanguageConstants.cs_show,
                "Show"
            )
        }

        fun TrafficReportVioClass(context: Context, binding: ActivityReportTrafficBinding) {

            var languageSession = LanguageKeySession(context)

            binding.logoRegCompln.text = languageSession.getPrefsData(
                LanguageConstants.cs_TrafficReport, "Register Complaint"
            )
            binding.logoDashboard.text = languageSession.getPrefsData(
                LanguageConstants.cs_dashboard,
                context.getString(R.string.dashboard)
            )

            binding.logoComplHist.text = languageSession.getPrefsData(
                LanguageConstants.cs_TrafficReportCompHistory,
                context.getString(R.string.comp_history)
            )

            binding.tvNote.text = languageSession.getPrefsData(
                LanguageConstants.cs_note,
                "Note: Video size must be equal or less than 8 MB"
            )
            binding.tvVehicleNo.text = languageSession.getPrefsData(
                LanguageConstants.cs_repAccdnt_vehicleNo,
                "Vehicle No. (Max. 10 Characters)"
            )

            binding.tvLocation.text = languageSession.getPrefsData(
                LanguageConstants.cs_tr_OffenceLocation,
                "Offence Location"
            )
            binding.tvDate.text = languageSession.getPrefsData(
                LanguageConstants.cs_date,
                "Date"
            )
            binding.tvTime.text = languageSession.getPrefsData(
                LanguageConstants.cs_time,
                "Time"
            )
            binding.tvState.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_STATE,
                "State"
            )

            binding.tvComment.text = languageSession.getPrefsData(
                LanguageConstants.cs_repAccdnt_comment,
                "Comment (Max. 500 Characters)"
            )

            binding.complainReg.text = languageSession.getPrefsData(
                LanguageConstants.cs_regBtnTitle,
                "Register"
            )

            binding.tvViolationType.text = languageSession.getPrefsData(
                LanguageConstants.cs_TrfReportViolType,
                "Violation Type"
            )

        }

        fun ViewAccidentDetailsClass(
            context: Context,
            binding: ActivityViewAccidentDetailsBinding
        ) {

            var languageSession = LanguageKeySession(context)

            binding.tvVehicleNo.text = languageSession.getPrefsData(
                LanguageConstants.VEHICLE_NO, context.getString(R.string.vehicle_no)
            )

            binding.tvStatus.text = languageSession.getPrefsData(
                LanguageConstants.BTN_CHALLAN_STATUS,
                context.getString(R.string.status)
            )

            binding.tvLocation.text = languageSession.getPrefsData(
                LanguageConstants.cs_Location,
                context.getString(R.string.location_txt)
            )

            binding.bOkButton.text = languageSession.getPrefsData(
                LanguageConstants.cs_sendFeedback,
                "Send Feedback"
            )


        }

        fun ViewAComplaintDetailsClass(
            context: Context,
            binding: ActivityViewComplaintDetailsBinding
        ) {

            var languageSession = LanguageKeySession(context)

            binding.tvVehicleNo.text = languageSession.getPrefsData(
                LanguageConstants.VEHICLE_NO, context.getString(R.string.vehicle_no)
            )

            binding.tvStatus.text = languageSession.getPrefsData(
                LanguageConstants.BTN_CHALLAN_STATUS,
                context.getString(R.string.status)
            )

            binding.tvLocation.text = languageSession.getPrefsData(
                LanguageConstants.cs_Location,
                context.getString(R.string.location_txt)
            )

            binding.bOkButton.text = languageSession.getPrefsData(
                LanguageConstants.cs_sendFeedback,
                "Send Feedback"
            )
        }

        fun llsubmitscreen(
            context: Context,
            clsl: ActivityLlApplicationNumberBinding
        ) {

            var langSession = LanguageKeySession(context)

            clsl.saveScreen.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_SAVE_IMAGE,
                context.getString(R.string.save_as_image)
            )
            clsl.saveContinueToNext.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_NEXT,
                context.getString(R.string.next)
            )

        }

        fun clsubmitscreen(
            context: Context,
            clsl: ActivityClSubmitScreenBinding
        ) {

            var langSession = LanguageKeySession(context)

            clsl.saveScreen.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_SAVE_IMAGE,
                context.getString(R.string.save_as_image)
            )
            clsl.saveContinueToNext.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_NEXT,
                context.getString(R.string.next)
            )

        }


        fun contactUs(context: Context, binding: ActivityContactUsBinding) {
            var languageSession = LanguageKeySession(context)

            binding.topheader.serviceLabel.text = languageSession.getPrefsData(
                LanguageConstants.help_support,
                "Help & Support"
            )

            binding.textDesc.text = languageSession.getPrefsData(
                LanguageConstants.help_support_query,
                "For any query regarding NextGen mParivahan app, Please contact us."
            )

            binding.textView4.text = languageSession.getPrefsData(
                LanguageConstants.help_support_call,
                "Please call us at"
            )

            binding.text1.text = languageSession.getPrefsData(
                LanguageConstants.help_support_write,
                "Write to us at"
            )
            binding.textRaise.text = languageSession.getPrefsData(
                LanguageConstants.raise_complain,
                "Raise a complaint"
            )
        }

        fun create_account_screen_language(context: Context, binding: MvvmSignUpBinding) {
            var languageSession = LanguageKeySession(context)
            binding.tvCreateAccount.text = languageSession.getPrefsData(
                LanguageConstants.TITLE_CREATE_NEW,
                context.getString(R.string.create_account)
            )
            binding.tvFastEasy.text = languageSession.getPrefsData(
                LanguageConstants.TITLE_FAST_EASY,
                context.getString(R.string.fast_easy)
            )
            binding.fullName.hint = languageSession.getPrefsData(
                LanguageConstants.EDIT_FULL_NAME,
                context.getString(R.string.full_name)
            )
            binding.mobileNumber.hint = languageSession.getPrefsData(
                LanguageConstants.EDIT_MOBILE_NO,
                context.getString(R.string.mobile_no)
            )
            binding.mpin.hint = languageSession.getPrefsData(
                LanguageConstants.edit_securityMpin,
                context.getString(R.string.set_six_pin)
            )
            binding.tvSubmit.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )
            binding.tvAlreadyAccount.text = languageSession.getPrefsData(
                LanguageConstants.LABEL_ALREADY_ACCOUNT,
                context.getString(R.string.already_have_account)
            )
            binding.signIn.text = languageSession.getPrefsData(
                LanguageConstants.LABEL_SIGNIN,
                context.getString(R.string.sign_in)
            )
            binding.signUpTermCond.text = languageSession.getPrefsData(
                LanguageConstants.LABEL_PRIVACY_POLICY,
                context.getString(R.string.agree_terms)
            )
        }


        fun create_new_mpin_language(context: Context, binding: MvvmNewPinBinding) {
            var languageSession = LanguageKeySession(context)
            binding.tvCreateNew.text = languageSession.getPrefsData(
                LanguageConstants.TITLE_CREATE_NEW,
                context.getString(R.string.create_new)
            )
            binding.tvSecMpin.text = languageSession.getPrefsData(
                LanguageConstants.TITLE_SECU_MPIN,
                context.getString(R.string.sec_pin_)
            )
            binding.mpinEditText.hint = languageSession.getPrefsData(
                LanguageConstants.edit_security_mpin,
                context.getString(R.string.six_pin)
            )
            binding.confirmMpinEt.hint = languageSession.getPrefsData(
                LanguageConstants.confirm_security_mpin,
                context.getString(R.string.confirm_six_pin)
            )

            binding.tvEnterMpin.text = languageSession.getPrefsData(
                LanguageConstants.EDIT_ENTER_MPIN,
                context.getString(R.string.please_enter_pin)
            )
            binding.tvSubmit.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )
        }


        fun sign_in_dash_board(context: Context, binding: MvvmSignOptionBinding) {
            var languageSession = LanguageKeySession(context)
            binding.tvSignIn.text = languageSession.getPrefsData(
                LanguageConstants.TITLE_SIGN_IN_TO,
                context.getString(R.string.sing_in_into)
            )
            binding.tvYourAccount.text = languageSession.getPrefsData(
                LanguageConstants.TITLE_YOUR_ACCOUNT,
                context.getString(R.string.your_account)
            )
            binding.tvDisc.text = languageSession.getPrefsData(
                LanguageConstants.TITLE_SIGN_DESC,
                context.getString(R.string.sign_in_txt)
            )
            binding.btnSignIn.text = languageSession.getPrefsData(
                LanguageConstants.LABEL_SIGNIN,
                context.getString(R.string.sing_in)
            )
            binding.tvNewMpariv.text = languageSession.getPrefsData(
                LanguageConstants.BTN_NEW_MPARIVAHAN,
                context.getString(R.string.new_to_app)
            )
            binding.createAccount.text = languageSession.getPrefsData(
                LanguageConstants.TITLE_CREATE_ACCOUNT,
                context.getString(R.string.creat_acc)
            )
        }

        fun sign_in_screen(context: Context, binding: MvvmSignInBinding) {
            var languageSession = LanguageKeySession(context)

            binding.loginWithFace.text = getStringLang(context)

            binding.tvSignInto.text = languageSession.getPrefsData(
                LanguageConstants.TITLE_SIGN_IN_TO,
                context.getString(R.string.sing_in_into)
            )

            binding.mpinEditText.hint = languageSession.getPrefsData(
                LanguageConstants.edit_security_mpin,
                context.getString(R.string.six_pin)
            )

            binding.tvSignInOtp.text = languageSession.getPrefsData(
                LanguageConstants.btn_generate_mpin,
                "Generate MPIN"
            )

            binding.mobileNumber.hint = languageSession.getPrefsData(
                LanguageConstants.LABEL_LOG_ENTR_MOB_NO,
                "Enter the Mobile Number"
            )

            binding.tvYourAccount.text = languageSession.getPrefsData(
                LanguageConstants.TITLE_YOUR_ACCOUNT,
                context.getString(R.string.your_account)
            )
            binding.changeAccount.text = languageSession.getPrefsData(
                LanguageConstants.LABEL_ANOTHER_ACCOUNT,
                context.getString(R.string.use_another)
            )
            binding.forgotmpin.text = languageSession.getPrefsData(
                LanguageConstants.LABEL_FORGOT_MPIN,
                context.getString(R.string.forgot_pin)
            )
            binding.tvSignInMpin.text = languageSession.getPrefsData(
                LanguageConstants.BTN_SIGNIN_MPIN,
                context.getString(R.string.sign_in_pin)
            )
            binding.tvDontAccount.text = languageSession.getPrefsData(
                LanguageConstants.LABEL_DONT_ACCOUNT,
                context.getString(R.string.dont_have_account)
            )
            binding.signUpText.text = languageSession.getPrefsData(
                LanguageConstants.LABEL_SIGNUP,
                context.getString(R.string.sign_up)
            )
        }

        fun getStringLang(context: Context): String {
            var languageSession = LanguageKeySession(context)

            if (languageSession.getlangCode().equals("gujarati")) {
                return "બાયોમેટ્રિક સાથે લોગિન કરો"
            }
            if (languageSession.getlangCode().equals("bengali")) {
                return "বায়োমেট্রিক দিয়ে লগইন করুন"
            }

            if (languageSession.getlangCode().equals("hindi")) {
                return "बायोमेट्रिक से लॉगिन करें"

            }
            if (languageSession.getlangCode().equals("tamil")) {
                return "பயோமெட்ரிக் மூலம் உள்நுழைக"

            }
            if (languageSession.getlangCode().equals("malayalam")) {
                return "ബയോമെട്രിക് ഉപയോഗിച്ച് ലോഗിൻ ചെയ്യുക"

            }

            return "Login with Biometric"

        }

        fun challan_payment_web_view(binding: ChallanPaymentWebviewBinding) {

        }

        fun echallan_virtual_court_activity(binding: ActivityEchallanVirtualCourtBinding) {

        }

        fun payment_search_challan(binding: ActivitySearchChallanBinding) {

        }

        fun payment_search_challan_details(binding: ActivityPaymentChallanBinding) {

        }

        fun payment_search_challan_list(binding: ActivitySearchChallanListBinding) {

        }

        fun repeint_receipt_activity(binding: EchallanPaymentReprintReceiptActivityBinding) {

        }

        fun response_payment_activity(binding: ChallanDemoResponsePaymentBinding) {

        }

        fun search_challan_details(binding: SearchChallanDetailsBinding) {

        }

        fun search_challan_list_activity(binding: SearchChallanStatusLayoutBinding) {

        }

        fun search_challan_online_activity(binding: ActivitySearchChallanOnlineBinding) {

        }

        fun search_print_challan_activity(binding: ActivitySearchPrintChallanBinding) {

        }

        fun search_print_challan_list_activity(binding: ActivitySearchPrintChallanListBinding) {

        }

        fun search_print_receipt_activity(binding: ActivitySearchPrintChallanBinding) {

        }

        fun search_print_receipt_list_activity(binding: ActivitySearchPrintChallanListBinding) {

        }

        fun transaction_status_activity(binding: EchallanPaymentTranscationActivityBinding) {

        }

        fun verifiy_payment_challan(binding: ActivitySearchChallanBinding) {

        }

        fun verifiy_payment_challan_details(binding: ActivityPaymentChallanBinding) {

        }

        fun verifiy_payment_challan_list(binding: ActivityVerifyPaymentChallanListBinding) {

        }

        fun verify_pending_challan_web_view(binding: ChallanPaymentWebviewBinding) {

        }

        // Ravi
        fun create_rc_alert_screen(context: Context, binding: CreaterRcAlertsBinding) {
            var languageSession = LanguageKeySession(context)
            binding.vahanServiceLable.text = languageSession.getPrefsData(
                LanguageConstants.create_vir_rc,
                context.getString(R.string.create_virtual_rc)
            )
            binding.tvVehicleNo.text = languageSession.getPrefsData(
                LanguageConstants.VEHICLE_NO2,
                context.getString(R.string.vehicle_no)
            )
            binding.etSearchRc.hint = languageSession.getPrefsData(
                LanguageConstants.ENTER_RC_NO_FOR_PENDING_TRANSACTION,
                context.getString(R.string.enter_rc_no_for_pending_transaction)
            )
            binding.tvChassiNo.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_CHASSIS_NO_LAST_FIVE,
                context.getString(R.string.chassis_no_last_5_digits)
            )
            binding.chassisNoEt.hint = languageSession.getPrefsData(
                LanguageConstants.ENTER_LAST_FIVE_DIGITS,
                context.getString(R.string.enter_last_five_digits)
            )
            binding.tvEnginNo.text = languageSession.getPrefsData(
                LanguageConstants.ENGINE_NO_LAST_5_DIGITS,
                context.getString(R.string.engine_no_last_5_digits)
            )
            binding.enginNo.hint = languageSession.getPrefsData(
                LanguageConstants.ENTER_LAST_FIVE_DIGITS,
                context.getString(R.string.enter_last_five_digits)
            )
            binding.createvirtualrc.text = languageSession.getPrefsData(
                LanguageConstants.ADD_MY_VEHICLE_S,
                context.getString(R.string.add_my_vehicle_s)
            )
            binding.tvMyVehicleList.text = languageSession.getPrefsData(
                LanguageConstants.MY_VIRTUAL_RC_S,
                context.getString(R.string.my_virtual_rc_s)
            )
            binding.tvAlertList.text = languageSession.getPrefsData(
                LanguageConstants.ALERT,
                context.getString(R.string.alert)
            )
        }

        fun rc_dash_board(context: Context, binding: ActivityRcDashboardBinding) {
            var languageSession = LanguageKeySession(context)
            binding.tvVirtRegtCert.text = languageSession.getPrefsData(
                LanguageConstants.VIRTUAL_REGISTRATION_CERTIFICATE,
                context.getString(R.string.virtual_registration_certificate)
            )
            binding.dashBoard.text = languageSession.getPrefsData(
                LanguageConstants.MY_RC,
                context.getString(R.string.my_rc)
            )
            binding.sharedRcText.text = languageSession.getPrefsData(
                LanguageConstants.LABEL_SHARED_RC,
                context.getString(R.string.shared_rc)
            )
            binding.recivedRcText.text = languageSession.getPrefsData(
                LanguageConstants.LABEL_DL_SEARCH,
                context.getString(R.string.received_rc)
            )


        }

        fun search_rc(context: Context, binding: ActivitySearchRcBinding) {
            var languageSession = LanguageKeySession(context)
            binding.txtVehicleImpound.text = languageSession.getPrefsData(
                LanguageConstants.VEHICLE_IMPOUND,
                context.getString(R.string.vehicle_impound)
            )

            binding.txtSeizureImpound.text = languageSession.getPrefsData(
                LanguageConstants.sez_doc_details,
                context.getString(R.string.seizure_doc_details)
            )

            //htp -->
            binding.hptTxt.text = languageSession.getPrefsData(
                LanguageConstants.hpt,
                context.getString(R.string.hpt)
            )
            binding.vahanServiceLable.text = languageSession.getPrefsData(
                LanguageConstants.vehicle_search, "Vehicle Search"
            )
            binding.tvVehicleNo.text = languageSession.getPrefsData(
                LanguageConstants.RADIO_BTN_VEHICLE_NO, "Vehicle Number"
            )

            binding.tvOwnerName.text = languageSession.getPrefsData(
                EchallanLanguageConstants.LABEL_CHALLAN_OWNER_NAME, "Owner Name"
            )

            binding.registeringAuthTitle.text = languageSession.getPrefsData(
                LanguageConstants.Registering_Authority, "Registering Authority"
            )

            binding.vehicleClassTitle.text = languageSession.getPrefsData(
                LanguageConstants.vehicle_class, "Vehicle Class"
            )

            binding.makerTitle.text = languageSession.getPrefsData(
                LanguageConstants.FUEL_TYPE, "Fuel Type"
            )

            binding.registrationDtTitle.text = languageSession.getPrefsData(
                LanguageConstants.VEHICLE_AGE, "Vehicle Age"
            )

            binding.txtRcStatus.text = languageSession.getPrefsData(
                LanguageConstants.VEHICLE_STATUS, "Vehicle Status"
            )

            binding.txtCheckImpound.text = languageSession.getPrefsData(
                LanguageConstants.vehicle_impound_status,
                "Tap to Check the Vehicle Impound and Seizure Document Status"
            )

            binding.vehicleAgeTitle.text = languageSession.getPrefsData(
                LanguageConstants.REGISTRATION_DATE, "Registration Date"
            )

            binding.fitnessTitle.text = languageSession.getPrefsData(
                LanguageConstants.FITNESS_VALID_UPTO, "Fitness Valid Upto"
            )

            binding.taxTitle.text = languageSession.getPrefsData(
                LanguageConstants.TAX_VALID_UPTO, "Tax Valid Upto"
            )

            binding.insuranceTitle.text = languageSession.getPrefsData(
                LanguageConstants.INSURANCE_VALID_UPTO, "Insurance Valid UpTo"
            )

            binding.puccTitle.text = languageSession.getPrefsData(
                LanguageConstants.PUCC_VALID_UPTO, "PUCC Valid UpTo"
            )

            binding.permitValidTextview.text = languageSession.getPrefsData(
                LanguageConstants.PERMIT_VALID_UPTO, "Permit Valid UpTo"
            )

            binding.nationalPermitTextview.text = languageSession.getPrefsData(
                LanguageConstants.NATIONAL_PERMIT_NO, "National Permit No."
            )

            binding.nationalPermitNoValidUpto.text = languageSession.getPrefsData(
                LanguageConstants.NATIONAL_PERMIT_VALID_UPTO, "National Permit Valid Upto."
            )

            binding.btnCreVirtRc.text = languageSession.getPrefsData(
                LanguageConstants.create_vir_rc, "Create Virtual RC"
            )

            binding.btnViewChallan.text = languageSession.getPrefsData(
                LanguageConstants.label_view_challan, "View Challan"
            )
            binding.rcNormsDec.text = languageSession.getPrefsData(
                LanguageConstants.emmission_norm_lbl, "Emission Norm"
            )

            binding.tvBlackList.text = languageSession.getPrefsData(
                LanguageConstants.BLACK_LIST_STATUS,
                context.getString(R.string.black_list_status)
            )

            binding.aitpPermitNumberValidTextview.text = languageSession.getPrefsData(
                LanguageConstants.aitpnumber,
                context.getString(R.string.aitpPermitno)
            )

            binding.aitpPermitValidTextview.text = languageSession.getPrefsData(
                LanguageConstants.aitpValidUpTo,
                context.getString(R.string.aitpPermit)
            )


            /*
                        binding.tvBlackList.text = languageSession.getPrefsData(
                            LanguageConstants.BLACK_LIST_STATUS,
                            "Locked Status")
            */

        }

        fun shared_rc_screen(context: Context, binding: ActivitySharedRcScreenBinding) {
            var languageSession = LanguageKeySession(context)

            binding.vahanServiceLable.text = languageSession.getPrefsData(
                LanguageConstants.LABEL_SHARED_RC,
                context.getString(R.string.shared_rc)
            )
            binding.mobileNumber.hint = languageSession.getPrefsData(
                LanguageConstants.ENTER_THE_MOBILE_NUMBER,
                context.getString(R.string.enter_the_mobile_number)
            )
            binding.sharedButton.text = languageSession.getPrefsData(
                LanguageConstants.LABEL_SHARED_RC,
                context.getString(R.string.shared_rc)
            )
        }

        fun show_shared_rc_screen(context: Context, binding: ActivityVirtualRcScreenBinding) {
            //    binding.sharedButton.text=languageSession.getPrefsData(LanguageConstants.LABEL_SHARED_RC,context.getString(R.string.shared_rc))
            // var languageSession = LanguageKeySession(context)
            //   binding.tvVirtRc.text=languageSession.getPrefsData(LanguageConstants.LABEL_VIRTUAL_RC,context.getString(R.string.virtual_rc))

        }

        fun view_rc_challan_Activity(context: Context, binding: ViewRcChallanBinding) {
            var languageSession = LanguageKeySession(context)
            binding.topHolder.vahanServiceLable.text = languageSession.getPrefsData(
                LanguageConstants.label_view_challan,
                context.getString(R.string.view_challan)
            )
            binding.noChallanFoundTv.text = languageSession.getPrefsData(
                LanguageConstants.LABEL_NO_CHALLAN_FOUND,
                context.getString(R.string.no_challan_found)
            )
//            binding.tvViewChallan.text = languageSession.getPrefsData(
//                LanguageConstants.VIEW_CHALLAN,
//                context.getString(R.string.view_challan)
//            )
        }


        fun virtual_rc_screen(context: Context, binding: ActivityVirtualRcScreenBinding) {
            var languageSession = LanguageKeySession(context)
            binding.tvName.text = languageSession.getPrefsData(
                LanguageConstants.Name_text,
                context.getString(R.string.name)
            )
            binding.chassisNoBadge.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_CHASSIS_NO,
                "Chassis No."
            )

            binding.engineNoBadge.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_ENGINE_NO,
                "Engine No."
            )

            binding.rcModelbed.text = languageSession.getPrefsData(
                LanguageConstants.model_name,
                "Model Name"
            )

            binding.vehicleDescBadge.text = languageSession.getPrefsData(
                LanguageConstants.vehicle_Description,
                "Vehicle Description"
            )

            binding.colorBadge.text = languageSession.getPrefsData(
                LanguageConstants.COLOR,
                "Color"
            )

            binding.seatingCapacityBadge.text = languageSession.getPrefsData(
                LanguageConstants.Seat_Capacity,
                "Seat Capacity"
            )

            binding.standingCapacityBadge.text = languageSession.getPrefsData(
                LanguageConstants.standing_Capacity,
                "Standing Capacity"
            )

            binding.financierBadge.text = languageSession.getPrefsData(
                LanguageConstants.financier_Capacity,
                "Financier"
            )

            binding.insuranceCompany.text = languageSession.getPrefsData(
                LanguageConstants.INSURANCE_COMPANY,
                "Insurance Company"
            )

            binding.insurancePolicyNumber1.text = languageSession.getPrefsData(
                LanguageConstants.INSURANCE_POLICY_NO,
                "Insurance Policy No."
            )

            binding.rtoCodeBadge.text = languageSession.getPrefsData(
                LanguageConstants.Registering_Authority,
                "Registering Authority"
            )

            binding.tvPermitValidUpto.text = languageSession.getPrefsData(
                LanguageConstants.PERMIT_VALID_UPTO,
                "Permit Valid UpTo"
            )

            binding.tvNationalPermitUpto.text = languageSession.getPrefsData(
                LanguageConstants.NATIONAL_PERMIT_VALID_UPTO,
                "National Permit Valid UpTo"
            )

            binding.vahanServiceLable.text = languageSession.getPrefsData(
                LanguageConstants.LABEL_VIRTUAL_RC,
                context.getString(R.string.virtual_rc)
            )
            binding.tvOwnerDetails.text = languageSession.getPrefsData(
                LanguageConstants.OWNER_DETAILS,
                context.getString(R.string.owner_details)
            )

            binding.relationNameBadge.text = languageSession.getPrefsData(
                LanguageConstants.RELATION,
                context.getString(R.string.relation)
            )

            binding.rcMakerDescTv.text = languageSession.getPrefsData(
                LanguageConstants.MAKER_NAME,
                context.getString(R.string.rc_maker_desc)
            )
            binding.registrationDtBedge.text = languageSession.getPrefsData(
                LanguageConstants.REGISTRATION_DATE,
                context.getString(R.string.registration_dt)
            )
            binding.taxBadge.text = languageSession.getPrefsData(
                LanguageConstants.TAX_VALID_UPTO,
                context.getString(R.string.valid_upto_t)
            )
            binding.vehicleClassBadge.text = languageSession.getPrefsData(
                LanguageConstants.VEHICLE_CLASS,
                context.getString(R.string.vehicle_class)
            )
            binding.vehicleDescBadge.text = languageSession.getPrefsData(
                LanguageConstants.vehicle_Description,
                context.getString(R.string.vehicle_desc)
            )
            binding.fuelBadge.text = languageSession.getPrefsData(
                LanguageConstants.FUEL_TYPE,
                context.getString(R.string.fuel_type)
            )
            binding.colorBadge.text = languageSession.getPrefsData(
                LanguageConstants.COLOR,
                context.getString(R.string.color)
            )
//            binding.insuranceCompany.text = languageSession.getPrefsData(
//                LanguageConstants.INSURANCE_COMPANY,
//                context.getString(R.string.insurance_company)
//            )
//            binding.insurancePolicyNumber1.text = languageSession.getPrefsData(
//                LanguageConstants.INSURANCE_POLICY_NO,
//                context.getString(R.string.insurance_policy_number1)
//            )
            binding.insuranceUptoBadge.text = languageSession.getPrefsData(
                LanguageConstants.INSURANCE_VALID_UPTO,
                context.getString(R.string.insurance_valid_upto)
            )
            binding.fitness.text = languageSession.getPrefsData(
                LanguageConstants.FITNESS_VALID_UPTO,
                context.getString(R.string.fitness_up)
            )
            binding.puccNumber.text = languageSession.getPrefsData(
                LanguageConstants.PUCC_NO,
                context.getString(R.string.pucc_number)
            )
            binding.puccValidatity.text = languageSession.getPrefsData(
                LanguageConstants.PUCC_VALID_UPTO,
                context.getString(R.string.pucc)
            )
            binding.tvNationalPermit.text = languageSession.getPrefsData(
                LanguageConstants.NATIONAL_PERMIT_NO,
                context.getString(R.string.national_permit_new)
            )
            binding.tvNationalPermitUpto.text = languageSession.getPrefsData(
                LanguageConstants.NATIONAL_PERMIT_VALID_UPTO,
                context.getString(R.string.national_permit_upto)
            )
            binding.tvBlackList.text = languageSession.getPrefsData(
                LanguageConstants.BLACK_LIST_STATUS,
                context.getString(R.string.black_list_status)
            )
            binding.impoundStatusVehicleTextView.text = languageSession.getPrefsData(
                LanguageConstants.vehicle_impound_status,
                context.getString(R.string.tap_check_impound)
            )
            binding.txtVehicleImpound.text = languageSession.getPrefsData(
                LanguageConstants.VEHICLE_IMPOUND,
                context.getString(R.string.vehicle_impound)
            )
            binding.txtVehicleImpoundValue.text = languageSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_YES,
                context.getString(R.string.yes)
            )
            binding.txtSeizureImpound.text = languageSession.getPrefsData(
                LanguageConstants.SEIZURE_DOC_DETAILS,
                context.getString(R.string.seizure_doc_details)
            )
            binding.noteOne.text = languageSession.getPrefsData(
                LanguageConstants.NOTES_NEW,
                context.getString(R.string.notes_new)
            )
            binding.noteTwo.text = languageSession.getPrefsData(
                LanguageConstants.NOTE1,
                context.getString(R.string.note1)
            )
            binding.btnReturnHome.text = languageSession.getPrefsData(
                LanguageConstants.SAVE_AND_RETURN,
                context.getString(R.string.save_and_return)
            )

            binding.rcNormsDec.text = languageSession.getPrefsData(
                LanguageConstants.emmission_norm_lbl, "Emission Norm"
            )

            binding.aitpPermitNumberValidTextview.text = languageSession.getPrefsData(
                LanguageConstants.aitpnumber,
                context.getString(R.string.aitpPermitno)
            )

            binding.aitpPermitValidTextview.text = languageSession.getPrefsData(
                LanguageConstants.aitpValidUpTo,
                context.getString(R.string.aitpPermit)
            )

            binding.ownershipType.text = languageSession.getPrefsData(
                LanguageConstants.ownershipHeader,
                context.getString(R.string.ownerShipType)
            )

            binding.mobileNo.text = languageSession.getPrefsData(
                LanguageConstants.Mobile_No,
                "Mobile No"
            )
            binding.rcHsrpTxt.text = languageSession.getPrefsData(
                LanguageConstants.RC_HSRP,
                context.getString(R.string.hsrp)
            )
        }

        fun accident_dashboard_activity(binding: ActivityAccidentDashboardBinding) {

        }

        fun accident_feedback(binding: ActivityAccidentFeedbackBinding) {

        }

        fun accident_history_activity(binding: ActivityAccidentHistoryBinding) {

        }

        fun accident_report_activity(binding: ActivityAccidentReportBinding) {

        }

        fun evidence_video_play_activity(binding: EvidenceVideoPlayBinding) {

        }

        fun main_activity(binding: ActivityMainBinding) {

        }

        fun traffic_dashboard_activity(binding: ActivityTrafficDashboardBinding) {

        }

        fun traffic_feedback(binding: ActivityTrafficFragmentBinding) {

        }

        fun traffic_history_activity(binding: ActivityTrafficHistoryBinding) {

        }

        fun traffic_report_vio_activity(binding: ActivityReportTrafficBinding) {

        }

        fun view_accident_details(binding: ActivityViewAccidentDetailsBinding) {

        }

        fun view_complaint_details(binding: ActivityViewComplaintDetailsBinding) {

        }


        fun accident_dashboard(_binding: AccidentDashboardBinding) {

        }

        fun accident_report_detail(_binding: FragmentAccidentReportDetailBinding) {

        }

        fun accident_report_list_fragment(_binding: FragmentAccidentReportListBinding) {

        }

        fun citizen_senitel_fragment(_binding: CitizenSentinelFragementBinding) {

        }

        fun complaint_list_fragment(_binding: FragmentComplaintListBinding) {

        }

        fun complaint_report_detail_fragment(_binding: FragmentComplaintReportDetailBinding) {

        }

        fun feedback_fragment(_binding: FragmentFeedbackBinding) {

        }

        fun report_accident_fragment(_binding: FragmentReportAccidentBinding) {

        }

        fun report_traffic_violation_fragment(_binding: FragmentReportTrafficViolationBinding) {

        }

        fun traffic_dashboard(_binding: TrafficDashboardBinding) {

        }

        fun dl_service_home(binding: ActivityDLServiceHomeBinding) {

        }

        fun virtual_doc_screen(binding: VirtualDocumentLayoutBinding) {

        }

        fun dashboard_alert_view_details(context: Context, binding: DashboardAlertsBinding) {
            var langSession = LanguageKeySession(context)


        }

        fun search_dashboard(binding: ActivitySearchDashboardBinding) {

        }

        fun dlServiceMainScreen(
            context: Context,
            dl_main_binding: ActivityDlServciesMainViewScreenBinding
        ) {

            var langSession = LanguageKeySession(context)
            dl_main_binding.btnCancel.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_CANCEL,
                context.getString(R.string.cancel)
            )

            dl_main_binding.btnCancelButton.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_CANCEL,
                context.getString(R.string.cancel)
            )

            dl_main_binding.dlGo.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_GO_AVAL,
                context.getString(R.string.go_for_available_services)
            )

            dl_main_binding.txtDlService.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERVICES,
                context.getString(R.string.driving_license_services)
            )

            dl_main_binding.chassiNumber.text = langSession.getPrefsData(
                LanguageConstants.LBL_DOB,
                context.getString(R.string.date_of_birth)
            )

            dl_main_binding.tvDlNo.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_NO,
                context.getString(R.string.driving_license_no)
            )

            dl_main_binding.btnMyVehicle.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_MY_DL,
                context.getString(R.string.driving_license_services)
            )

            dl_main_binding.btnOtheVehicle.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_ENTER_DL,
                context.getString(R.string.other_driving_license)
            )

            dl_main_binding.btnMyVehicleTwo.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_ENTER_DL,
                context.getString(R.string.other_driving_license)
            )

            dl_main_binding.tvNote.text = langSession.getPrefsData(
                LanguageConstants.LABEL_NOTE,
                context.getString(R.string.notes)
            )

            dl_main_binding.noteText.text = langSession.getPrefsData(
                LanguageConstants.DL_SERV_NOTE,
                context.getString(R.string.new_note)
            )

            dl_main_binding.dlNumber.hint = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_ENTER_DL,
                context.getString(R.string.enter_driving_license_no)
            )

            dl_main_binding.dlDob.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_DOB,
                context.getString(R.string.enter_date_of_birth)
            )

            dl_main_binding.btnReset.text = langSession.getPrefsData(
                LanguageConstants.BTN_RESET,
                context.getString(R.string.reset)
            )

            dl_main_binding.btnSubmit.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )
        }

        fun dlServiceListScreen(context: Context, dl_Service_list: DlServices11Binding) {

            var langSession = LanguageKeySession(context)

            dl_Service_list.tvLastEndorState.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_LAST_ENDOR_STATE,
                context.getString(R.string.last_state)
            )
            dl_Service_list.tvLastEndorRto.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_LAST_ENDOR_RTO,
                context.getString(R.string.last_rto)
            )
            dl_Service_list.txtReqSubmit.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_REQ_SUB_STATE,
                context.getString(R.string.current_state)
            )
            dl_Service_list.txtReqSubmitRto.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_REQ_SUB_RTO,
                context.getString(R.string.current_rto)
            )
            dl_Service_list.txtServiceCancel.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_CANCEL,
                context.getString(R.string.cancel)
            )
            dl_Service_list.txtServiceSubmit.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_NEXT,
                context.getString(R.string.next)
            )
        }

        fun dlOtpMobile(context: Context, dl_mob: Screen7MainBinding) {

            var langSession = LanguageKeySession(context)

            dl_mob.tvDlNo.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_NO,
                context.getString(R.string.driving_license_no)
            )
            dl_mob.chassiNumber.text = langSession.getPrefsData(
                LanguageConstants.EDIT_MOBILE_NO,
                context.getString(R.string.mobile_no)
            )
            dl_mob.updateMob.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_UPDATE_MOB,
                context.getString(R.string.update2)
            )
            dl_mob.mobNumber.hint = langSession.getPrefsData(
                LanguageConstants.LABEL_MB,
                context.getString(R.string.enter_mobile_number)
            )
            dl_mob.agreeTermCond.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_TERMS_COND,
                context.getString(R.string.agree_terms_cond)
            )
            dl_mob.resetButton.text = langSession.getPrefsData(
                LanguageConstants.BTN_RESET,
                context.getString(R.string.reset)
            )
            dl_mob.generateOtp.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_GEN_OTP,
                context.getString(R.string.generate_otp)
            )
        }

        fun dlValidateOtp(context: Context, validate_otp: ValidateotpBinding) {
            var langSession = LanguageKeySession(context)
            validate_otp.disPlay.text = langSession.getPrefsData(
                LanguageConstants.OTP_VERIFICATION,
                context.getString(R.string.otp_verification)
            )
            validate_otp.enterOtpTxt.text = langSession.getPrefsData(
                LanguageConstants.EDIT_ENTER_OTP,
                context.getString(R.string.enter_otp)
            )
            validate_otp.enterOtp.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_ENTER_OTP,
                context.getString(R.string.enter_otp)
            )
            validate_otp.resendOtp.text = langSession.getPrefsData(
                LanguageConstants.LABEL_RESEND_OTP,
                context.getString(R.string.resend_otp)
            )
            validate_otp.submitOtp.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )
            validate_otp.txtReset.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_LAST_ENDOR_RTO,
                context.getString(R.string.reset)
            )
        }

        fun confirmPopOne(context: Context, confirm_pop: ConfirmPop1Binding) {
            var langSession = LanguageKeySession(context)
            confirm_pop.sarathiPopupTitle.text = langSession.getPrefsData(
                LanguageConstants.NEXTPARIVAHAN,
                context.getString(R.string.app_name)
            )
            confirm_pop.process.text = langSession.getPrefsData(
                LanguageConstants.BUTTON_PROCEED,
                context.getString(R.string.Proceed)
            )
            confirm_pop.popUpClose.text = langSession.getPrefsData(
                LanguageConstants.BUTTON_CANCEL,
                context.getString(R.string.cancel)
            )
        }

        fun msgDialog(context: Context, msg_dialog: MsgDialogBinding) {
            var langSession = LanguageKeySession(context)
            msg_dialog.popUpClose.text = langSession.getPrefsData(
                LanguageConstants.BTN_OK,
                context.getString(R.string.ok_txt)
            )
            msg_dialog.tvTitle.text = langSession.getPrefsData(
                LanguageConstants.NEXTPARIVAHAN,
                context.getString(R.string.app_name)
            )
        }

        fun dlHolderDetails(context: Context, dl_holder_details: DlServiceViewDetailsBinding) {

            var langSession = LanguageKeySession(context)
            dl_holder_details.tvPersonalInfoTitle.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_PERSONAL_INFO,
                context.getString(R.string.personal_info)
            )
            dl_holder_details.tvDlInfoTitle.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_INFORMATION,
                context.getString(R.string.dl_info)
            )
            dl_holder_details.tvClassVehicleTitle.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_CLASS_VEHICLE,
                context.getString(R.string.class_vehicle)
            )
            dl_holder_details.nextRequest.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_CLOSE,
                context.getString(R.string.close)
            )

            dl_holder_details.tvDlHolderName.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_HOLDER_NAME,
                context.getString(R.string.driver_details_)
            )
            dl_holder_details.tvFatherName.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_FATHER_NAME,
                context.getString(R.string.father_name)
            )
            dl_holder_details.tvPermAddr.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_PERMN_ADDR,
                context.getString(R.string.permanent_address)
            )
            dl_holder_details.tvDob.text = langSession.getPrefsData(
                LanguageConstants.LBL_DOB,
                context.getString(R.string.dob)
            )
            dl_holder_details.tvBloodGroup.text = langSession.getPrefsData(
                LanguageConstants.BLOOD_GROUP,
                context.getString(R.string.blood_group)
            )

            dl_holder_details.tvDlIssueDate.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_ISSUE_DATE,
                context.getString(R.string.dl_issue_date)
            )
            dl_holder_details.tvNtValidUpto.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_NT_VALID_UPTO,
                context.getString(R.string.nt_valid_upto)
            )
            dl_holder_details.tvIssueAuthority.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_ISSUE_AUTHORITY,
                context.getString(R.string.issue_authority)
            )
            dl_holder_details.tvTrValidUpto.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_TR_VALID_UPTO,
                context.getString(R.string.tr_valid_upto)
            )
            dl_holder_details.tvLastEndorState.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_LAST_ENDOR_STATE,
                context.getString(R.string.last_state)
            )
            dl_holder_details.tvLastEndorRto.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_LAST_ENDOR_RTO,
                context.getString(R.string.last_rto)
            )
        }

        fun renewalDl(context: Context, dl_renewal: ActivityDlRenewalBinding) {
            var langSession = LanguageKeySession(context)


            dl_renewal.psl.dlDetails.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DETAILS,
                context.getString(R.string.dl_det)
            )

            dl_renewal.psl.dmsUploadDoc.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DMS_UPLOAD_DOC,
                context.getString(R.string.dms_upload_doc)
            )

            dl_renewal.psl.uploadPhotoSignature.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_UPLOAD_PHOTO_SIGN,
                context.getString(R.string.upload_photo_signature)
            )

            dl_renewal.psl.feeDetails.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_FEE_DETAILS,
                context.getString(R.string.fee_details)
            )

            dl_renewal.psl.textApp.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_APPOINTMENT_BOOK,
                context.getString(R.string.app_booking)
            )

            dl_renewal.tvSubmitReq.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit_the_request_to)
            )
            dl_renewal.txtViewDetails.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_VIEW_DETAILS,
                context.getString(R.string.view_dl_details)
            )
            dl_renewal.tvState.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_STATE,
                context.getString(R.string.state)
            )
            dl_renewal.tvRto.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_RTO,
                context.getString(R.string.rto)
            )

            dl_renewal.submit.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )

            dl_renewal.txtAppCategory.text = langSession.getPrefsData(
                LanguageConstants.APP_CATEGORY,
                context.getString(R.string.app_category)
            )
        }

        fun duplicateDl(context: Context, dl_duplicate: ActivityDuplicateDlBinding) {

            var langSession = LanguageKeySession(context)

            dl_duplicate.psl.dlDetails.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DETAILS,
                context.getString(R.string.dl_det)
            )

            dl_duplicate.psl.dmsUploadDoc.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DMS_UPLOAD_DOC,
                context.getString(R.string.dms_upload_doc)
            )

            dl_duplicate.psl.uploadPhotoSignature.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_UPLOAD_PHOTO_SIGN,
                context.getString(R.string.upload_photo_signature)
            )

            dl_duplicate.psl.feeDetails.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_FEE_DETAILS,
                context.getString(R.string.fee_details)
            )

            dl_duplicate.psl.textApp.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_APPOINTMENT_BOOK,
                context.getString(R.string.app_booking)
            )

            dl_duplicate.tvReasonManually.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_ENTER_REAS_MANUL,
                context.getString(R.string.enter_reason)
            )

            dl_duplicate.dupdlOptional.hint = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_REASON,
                context.getString(R.string.reason)
            )

            dl_duplicate.txtAppCategory.text = langSession.getPrefsData(
                LanguageConstants.APP_CATEGORY,
                context.getString(R.string.app_category)
            )
            dl_duplicate.tvDetailDuplDl.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_DETAIL_DUPLICATE,
                context.getString(R.string.details_for_duplicate_dl)
            )
            dl_duplicate.txtViewDetails.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_VIEW_DETAILS,
                context.getString(R.string.view_dl_details)
            )
            dl_duplicate.tvReason.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_REASON,
                context.getString(R.string.reason)
            )
            dl_duplicate.idDupdlReason.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SEL_REASON,
                context.getString(R.string.sel_rsn)
            )
            dl_duplicate.tvNoteOrganDonate.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_NOTE_DETAIL,
                context.getString(R.string.willing_to_donate)
            )
            dl_duplicate.willingToDonate.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_YES,
                context.getString(R.string.yes)
            )
            dl_duplicate.notWillingToDonate.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_NO,
                context.getString(R.string.no)
            )
            dl_duplicate.orgMobNumber.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_EMER_CONT_NO,
                context.getString(R.string.emergency_contact)
            )
            dl_duplicate.idNextService.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )
            dl_duplicate.reset.text = langSession.getPrefsData(
                LanguageConstants.BTN_RESET,
                context.getString(R.string.reset)
            )
        }

        fun replaceDl(context: Context, dl_replace: ActivityDlReplacementBinding) {
            var langSession = LanguageKeySession(context)

            dl_replace.psl.dlDetails.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DETAILS,
                context.getString(R.string.dl_det)
            )

            dl_replace.psl.dmsUploadDoc.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DMS_UPLOAD_DOC,
                context.getString(R.string.dms_upload_doc)
            )

            dl_replace.psl.uploadPhotoSignature.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_UPLOAD_PHOTO_SIGN,
                context.getString(R.string.upload_photo_signature)
            )

            dl_replace.psl.feeDetails.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_FEE_DETAILS,
                context.getString(R.string.fee_details)
            )

            dl_replace.psl.textApp.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_APPOINTMENT_BOOK,
                context.getString(R.string.app_booking)
            )

            dl_replace.tvNoteOrganDonate.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_NOTE_DETAIL,
                context.getString(R.string.willing_to_donate)
            )

            dl_replace.txtAppCategory.text = langSession.getPrefsData(
                LanguageConstants.APP_CATEGORY,
                context.getString(R.string.app_category)
            )
            dl_replace.tvDeclation.text = langSession.getPrefsData(
                LanguageConstants.declaration, context.getString(R.string.declaration)
            )
            dl_replace.tvNoInputReq.text = langSession.getPrefsData(
                LanguageConstants.NO_INPUT_REQUIRED,
                context.getString(R.string.no_input_req)
            )
            dl_replace.decelerateCb.text = langSession.getPrefsData(
                LanguageConstants.I_HERE_BY_DECLARE,
                context.getString(R.string.rep_declaration)
            )
            dl_replace.txtViewDetails.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_VIEW_DETAILS,
                context.getString(R.string.view_dl_details)
            )
            dl_replace.idNextService.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )
            dl_replace.reset.text = langSession.getPrefsData(
                LanguageConstants.BTN_RESET,
                context.getString(R.string.reset)
            )
            dl_replace.willingToDonate.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_YES,
                context.getString(R.string.yes)
            )
            dl_replace.noWillingToDonate.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_NO,
                context.getString(R.string.no)
            )
            dl_replace.decelerateCb.text = langSession.getPrefsData(
                LanguageConstants.I_HERE_BY_DECLARE,
                context.getString(R.string.rep_declaration)
            )

            dl_replace.orgMobNumber.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_EMER_CONT_NO,
                context.getString(R.string.emergency_contact)
            )


        }

        fun idpDl(context: Context, idp: ActivityIssueInternationalPermitBinding) {
            var langSession = LanguageKeySession(context)

            idp.psl.dlDetails.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DETAILS,
                context.getString(R.string.dl_det)
            )

            idp.psl.dmsUploadDoc.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DMS_UPLOAD_DOC,
                context.getString(R.string.dms_upload_doc)
            )

            idp.psl.uploadPhotoSignature.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_UPLOAD_PHOTO_SIGN,
                context.getString(R.string.upload_photo_signature)
            )

            idp.psl.feeDetails.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_FEE_DETAILS,
                context.getString(R.string.fee_details)
            )

            idp.psl.textApp.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_APPOINTMENT_BOOK,
                context.getString(R.string.app_booking)
            )

            idp.selectService.text = langSession.getPrefsData(
                LanguageConstants.LABEL_INTERNATIONAL_DRIV_PERMIT,
                context.getString(R.string.international_driving_permit)
            )

            idp.reset.text = langSession.getPrefsData(
                LanguageConstants.BTN_RESET,
                context.getString(R.string.reset)
            )

            idp.idSubmit.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )

            idp.txtAppCategory.text = langSession.getPrefsData(
                LanguageConstants.APP_CATEGORY,
                context.getString(R.string.app_category)
            )
            idp.txtViewDetails.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_VIEW_DETAILS,
                context.getString(R.string.view_dl_details)
            )
            idp.idpRto.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_RTO,
                context.getString(R.string.rto)
            )
            idp.tvBirthPlace.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_BIRTH_PLACE,
                context.getString(R.string.birth_place)
            )
            idp.idpBirthPlace.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_ENTER_BIRTH_PLAC,
                context.getString(R.string.enter_birth_place)
            )
            idp.tvBirthCountry.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_BIRTH_COUNTRY,
                context.getString(R.string.birth_country)
            )
            idp.idIidpBirthCountry.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_COUNTRY,
                context.getString(R.string.select_country)
            )
            idp.tvPassportNo.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_PASS_NO,
                context.getString(R.string.passport_no)
            )
            idp.passportEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_ENTER_PASS_NO,
                context.getString(R.string.select_possport)
            )
            idp.tvValidUpto.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_VALID_UPTO,
                context.getString(R.string.pass_valid_to)
            )
            idp.possportValidDate.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_PASS_VALID,
                context.getString(R.string.select_possport_val)
            )
            idp.tvNoteDisqualifiedDl.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_DISQU_DL_DRIVE,
                context.getString(R.string.txt_issue_international_disquilified_for_dl)
            )
            idp.iidpYes.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_YES,
                context.getString(R.string.yes)
            )
            idp.iidpNo.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_NO,
                context.getString(R.string.no)
            )
            idp.idDisqualifyEt.hint = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_WHAT_REASON,
                context.getString(R.string.if_so_what_reason)
            )
            idp.tvNoteBarredCurrCountry.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_BARRED_CURR_COUNT_DRIVE,
                context.getString(R.string.txt_iidp_reasonSecond)
            )
            idp.iidpYesSecond.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_YES,
                context.getString(R.string.yes)
            )
            idp.iidpNoSecond.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_NO,
                context.getString(R.string.no)
            )
            idp.idIidpBarred.hint = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_WHAT_REASON,
                context.getString(R.string.if_so_what_reason)
            )
            idp.tvCountVisa.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_COUNT_VISA_GRANT,
                context.getString(R.string.country_for_which_visa_is_granted)
            )
            idp.idIidpVisaCountry.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_COUNTRY,
                context.getString(R.string.select_country)
            )
            idp.idIidpRestricteCountry.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_CLICK_RESTR_COUNTR,
                context.getString(R.string.click_here_to_view_the_list_of_restricted_countries)
            )
            idp.tvVisaNo.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_VISA_NO,
                context.getString(R.string.rep_declaration)
            )
            idp.visaEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_ENTER_VISA_NO,
                context.getString(R.string.visa_no)
            )
            idp.tvVisaValidUpto.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_VALID_UPTO,
                context.getString(R.string.valid_upto_v2)
            )
            idp.visaValidateDate.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_VISA_VALID,
                context.getString(R.string.select_visa_val)
            )
            idp.tvCovGradesIdp.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_COV_GRADES_IDP,
                context.getString(R.string.cov_grades_for_which_idp_is_requested)
            )
            idp.idIidpCovGrades.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_COV_GRADE,
                context.getString(R.string.select_cov_val)
            )
            idp.formIndianEmbassy.text = langSession.getPrefsData(
                LanguageConstants.CHECK_DL_SERV_IM_INDIAN_EMBAS,
                context.getString(R.string.indian_amb)
            )
            idp.tvEmbassyName.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_INDIAN_EMBAS_NAME,
                context.getString(R.string.ind_emm_name)
            )
            idp.idIndianEmbassyName.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_ENTER_IND_EMBAS_NAME,
                context.getString(R.string.enter_indian_amb)
            )
            idp.tvEmbassyPlace.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_EMBAS_PLACE,
                context.getString(R.string.ind_emm_place)
            )
            idp.idIndianEmbassyPlace.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_ENTER_EMBAS_PLACE,
                context.getString(R.string.enter_indian_amb_place)
            )
            idp.tvForenNationMob.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_FORE_NAT_MOB_NO,
                context.getString(R.string.for_nat_mn)
            )
            idp.idIndEmbassyMobile.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_ENTER_FORE_MOB_NO,
                context.getString(R.string.enter_indian_amb_number)
            )
            idp.tvEmailId.text = langSession.getPrefsData(
                LanguageConstants.Email_id,
                context.getString(R.string.idp_email)
            )
        }

        fun extractDl(context: Context, dl_extract: ActivityDlExtractBinding) {
            var langSession = LanguageKeySession(context)

            dl_extract.psl.dlDetails.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DETAILS,
                context.getString(R.string.dl_det)
            )

            dl_extract.psl.dmsUploadDoc.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DMS_UPLOAD_DOC,
                context.getString(R.string.dms_upload_doc)
            )

            dl_extract.psl.uploadPhotoSignature.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_UPLOAD_PHOTO_SIGN,
                context.getString(R.string.upload_photo_signature)
            )

            dl_extract.psl.feeDetails.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_FEE_DETAILS,
                context.getString(R.string.fee_details)
            )

            dl_extract.psl.textApp.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_APPOINTMENT_BOOK,
                context.getString(R.string.app_booking)
            )

            dl_extract.txtViewDetails.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_VIEW_DETAILS,
                context.getString(R.string.view_dl_details)
            )
            dl_extract.tvDetailExtrDl.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_DETAIL_EXTR,
                context.getString(R.string.extract_dl_details)
            )
            dl_extract.tvReason.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_REASON,
                context.getString(R.string.reason)
            )
            dl_extract.idDupdlReason.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SEL_REASON,
                context.getString(R.string.sel_rsn)
            )
            dl_extract.idNextService.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )
            dl_extract.reset.text = langSession.getPrefsData(
                LanguageConstants.BTN_RESET,
                context.getString(R.string.reset)
            )
        }

        fun addressChangeDl(context: Context, dl_coa: ActivityChangeOfAddressBinding) {
            var langSession = LanguageKeySession(context)

            dl_coa.psl.dlDetails.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DETAILS,
                context.getString(R.string.dl_det)
            )

            dl_coa.psl.dmsUploadDoc.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DMS_UPLOAD_DOC,
                context.getString(R.string.dms_upload_doc)
            )

            dl_coa.psl.uploadPhotoSignature.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_UPLOAD_PHOTO_SIGN,
                context.getString(R.string.upload_photo_signature)
            )

            dl_coa.psl.feeDetails.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_FEE_DETAILS,
                context.getString(R.string.fee_details)
            )

            dl_coa.psl.textApp.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_APPOINTMENT_BOOK,
                context.getString(R.string.app_booking)
            )

            dl_coa.txtAppCategory.text = langSession.getPrefsData(
                LanguageConstants.APP_CATEGORY,
                context.getString(R.string.app_category)
            )
            dl_coa.txtViewDetails.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_VIEW_DETAILS,
                context.getString(R.string.view_dl_details)
            )
            dl_coa.tvExistAddress.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_EXIST_ADDR,
                context.getString(R.string.existing_address)
            )
            dl_coa.tvExistCurrAddress.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_EXIST_CURR_ADDR,
                context.getString(R.string.existing_current_address)
            )
            dl_coa.tvExistPermAddress.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_EXIST_PERM_ADDR,
                context.getString(R.string.existing_permanent_address)
            )
            dl_coa.tvState.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_STATE,
                context.getString(R.string.state_coa)
            )
            dl_coa.dlCurrentAddressStateEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_STATE,
                context.getString(R.string.select_state)
            )
            dl_coa.tvDistrict.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_DISTRICT,
                context.getString(R.string.district_coa)
            )
            dl_coa.dlCurrentAddressDistEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_DISTRICT,
                context.getString(R.string.select_district)
            )
            dl_coa.tvTalukaBlock.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_BLOCK,
                context.getString(R.string.taluka_block)
            )
            dl_coa.dlCurrentAddressCityEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_BLOCK,
                context.getString(R.string.select_taluka)
            )
            dl_coa.townRb.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_TOWN,
                context.getString(R.string.town)
            )
            dl_coa.dlSelectVillaTownEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_TOWN,
                context.getString(R.string.select_v_t)
            )
            dl_coa.tvHouseDoorFlat.text = langSession.getPrefsData(
                LanguageConstants.LABEL_HOUSE_FLAT_DOOR,
                context.getString(R.string.house_door_flatno)
            )
            dl_coa.dlSelectHouseNumberEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_HOUS_DOOR_FLAT,
                context.getString(R.string.enter_h_d_f)
            )
            dl_coa.tvStreetLocality.text = langSession.getPrefsData(
                LanguageConstants.LABEL_STREET_LOC_PS,
                context.getString(R.string.street_local_ps)
            )
            dl_coa.dlSelectVillaTownStreetEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_STREE_LOCA_POLIC,
                context.getString(R.string.enter_s_l_p)
            )
            dl_coa.tvLandmark.text = langSession.getPrefsData(
                LanguageConstants.LABEL_LOC_MARK,
                context.getString(R.string.landmark_coa)
            )
            dl_coa.dlSelectVillaTownLandmarkEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_ENTER_LANDMARK,
                context.getString(R.string.enter_landmark)
            )
            dl_coa.tvPincode.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_PINCODE,
                context.getString(R.string.pincode_coa)
            )
            dl_coa.dlSelectVillaTownPincodeEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_ENTER_PINCODE,
                context.getString(R.string.enter_pincode)
            )
            dl_coa.headerTitleCurrentAddressDetails.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_NEW_CURR_ADDR_DETAIL,
                context.getString(R.string.new_current_address_details)
            )
            dl_coa.sameAsCurrentAddressCb.text = langSession.getPrefsData(
                LanguageConstants.CHECK_DL_SERV_SAME_CURR_ADDR,
                context.getString(R.string.same_as_curr_add)
            )

            dl_coa.tvNewPermAddrDetail.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_NEW_PERM_ADDR,
                context.getString(R.string.perm_add_det)
            )
            dl_coa.tvNewPermAddrDetail.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_NEW_PERM_ADDR,
                context.getString(R.string.perm_add_det)
            )
            dl_coa.tvStateNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_STATE,
                context.getString(R.string.state_coa)
            )
            dl_coa.dlPermanentAddressStateEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_STATE,
                context.getString(R.string.select_state)
            )

            dl_coa.tvDistrictNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_DISTRICT,
                context.getString(R.string.district_coa)
            )
            dl_coa.dlPermanentAddressDistEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_DISTRICT,
                context.getString(R.string.select_district)
            )
            dl_coa.tvTalukaBlockNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_BLOCK,
                context.getString(R.string.taluka_block)
            )
            dl_coa.dlPermanentAddressCityEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_BLOCK,
                context.getString(R.string.select_taluka)
            )
            dl_coa.dlPermanentVillageRb.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_VILLAGE,
                context.getString(R.string.village)
            )
            dl_coa.dlPermanentTownRb.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_TOWN,
                context.getString(R.string.taluka)
            )
            dl_coa.dlPermanentSelectVillaTownEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_TOWN,
                context.getString(R.string.select_v_t)
            )
            dl_coa.tvHouseDoorNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_HOUSE_FLAT_DOOR,
                context.getString(R.string.house_door_flatno)
            )
            dl_coa.dlParmanentHouseNumberEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_HOUS_DOOR_FLAT,
                context.getString(R.string.enter_h_d_f)
            )
            dl_coa.tvStreetLocalityNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_STREET_LOC_PS,
                context.getString(R.string.street_local_ps)
            )
            dl_coa.dlParmanentVillaTownStreetEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_STREE_LOCA_POLIC,
                context.getString(R.string.enter_s_l_p)
            )
            dl_coa.tvLandmarkNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_LOC_MARK,
                context.getString(R.string.landmark_coa)
            )
            dl_coa.dlParmanentVillaTownLandmarkEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_ENTER_LANDMARK,
                context.getString(R.string.enter_landmark)
            )
            dl_coa.tvPincodeNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_PINCODE,
                context.getString(R.string.pincode_coa)
            )
            dl_coa.dlParmanentVillaTownPincodeEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_ENTER_PINCODE,
                context.getString(R.string.enter_pincode)
            )
            dl_coa.submitRequest.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.next)
            )
            dl_coa.tvNewCurrAddrDetail.text = langSession.getPrefsData(
                LanguageConstants.CURRENT_ADD_DETAILS,
                context.getString(R.string.current_address_details)
            )

            dl_coa.villageRb.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_VILLAGE,
                context.getString(R.string.village)
            )


        }

        fun dlAcknowledgement(context: Context, dl_ack: ActivityDlServiceAcknowBinding) {
            var langSession = LanguageKeySession(context)
            dl_ack.downloadAcknow.text =
                langSession.getPrefsData(
                    LanguageConstants.BTN_DL_SERV_DOWNL_ACKNO,
                    context.getString(R.string.download_ack)
                )
            dl_ack.tvSaveImage.text =
                langSession.getPrefsData(
                    LanguageConstants.BTN_DL_SERV_SAVE_IMAGE,
                    context.getString(R.string.save_as_image)
                )
            dl_ack.tvSaveForms.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_VIEW_FORMS,
                    context.getString(R.string.view_forms)
                )
            dl_ack.saveContinueToNext.text =
                langSession.getPrefsData(
                    LanguageConstants.BTN_DL_SERV_NEXT,
                    context.getString(R.string.next)
                )
        }

        fun documentUpload(context: Context, dms: ActivityDlStatusDocumentsBinding) {
            var langSession = LanguageKeySession(context)


            dms.psl.dlDet.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DETAILS,
                context.getString(R.string.dl_det)
            )

            dms.psl.dmsUploadDoc.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DMS_UPLOAD_DOC,
                context.getString(R.string.dms_upload_doc)
            )

            dms.psl.uploadPhotoSignature.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_UPLOAD_PHOTO_SIGN,
                context.getString(R.string.upload_photo_signature)
            )

            dms.psl.feeDetails.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_FEE_DETAILS,
                context.getString(R.string.fee_details)
            )

            dms.psl.textApp.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_APPOINTMENT_BOOK,
                context.getString(R.string.app_booking)
            )

            dms.txtViewDetails.text =
                langSession.getPrefsData(
                    LanguageConstants.TITLE_DL_VIEW_DETAILS,
                    context.getString(R.string.view_dl_details)
                )

            dms.skippedUploadDoc.text =
                langSession.getPrefsData(
                    LanguageConstants.BTN_DL_SERV_NEXT,
                    context.getString(R.string.next)
                )

            dms.tvApplnNo.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_APPL_NO,
                    context.getString(R.string.app_number)
                )
            dms.tvApplnDetail.text =
                langSession.getPrefsData(
                    LanguageConstants.TITLE_DL_SERV_APPLICANT_DETAIL,
                    context.getString(R.string.applicant_details)
                )
            dms.tvApplnDate.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_APPL_DATE,
                    context.getString(R.string.app_date)
                )
            dms.tvName.text = langSession.getPrefsData(
                LanguageConstants.LABEL_NAME,
                context.getString(R.string.your_name)
            )
            dms.tvSonDaughWife.text = langSession.getPrefsData(
                LanguageConstants.LABEL_SDF,
                context.getString(R.string.sdo_of)
            )
            dms.textView.text =
                langSession.getPrefsData(
                    LanguageConstants.TITLE_DL_SERV_UPLOAD_REQ_DOC,
                    context.getString(R.string.upload)
                )
            dms.textView2.text =
                langSession.getPrefsData(
                    LanguageConstants.TITLE_DL_SERV_ALLOW_FILE_SIZE,
                    context.getString(R.string.allow_file_types)
                )
            dms.uploadDocuments.text =
                langSession.getPrefsData(
                    LanguageConstants.BTN_DL_SERV_UPLOAD_DOC,
                    context.getString(R.string.upload_doc)
                )
            dms.tvDob.text = langSession.getPrefsData(
                LanguageConstants.LBL_DOB,
                context.getString(R.string.dob)
            )

        }

        fun photoSignature(context: Context, ps: ActivityDlStatusPhotoSignBinding) {
            var langSession = LanguageKeySession(context)

            ps.psl.dlDet.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DETAILS,
                context.getString(R.string.dl_det)
            )

            ps.psl.dmsUploadDoc.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DMS_UPLOAD_DOC,
                context.getString(R.string.dms_upload_doc)
            )

            ps.psl.uploadPhotoSignature.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_UPLOAD_PHOTO_SIGN,
                context.getString(R.string.upload_photo_signature)
            )

            ps.psl.feeDetails.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_FEE_DETAILS,
                context.getString(R.string.fee_details)
            )

            ps.psl.appBooking.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_APPOINTMENT_BOOK,
                context.getString(R.string.app_booking)
            )

            ps.txtViewDetails.text =
                langSession.getPrefsData(
                    LanguageConstants.TITLE_DL_VIEW_DETAILS,
                    context.getString(R.string.view_dl_details)
                )

            ps.skipped.text =
                langSession.getPrefsData(
                    LanguageConstants.BTN_DL_SERV_NEXT,
                    context.getString(R.string.next)
                )

            ps.tvApplnDetail.text =
                langSession.getPrefsData(
                    LanguageConstants.TITLE_DL_SERV_APPLICANT_DETAIL,
                    context.getString(R.string.applicant_details)
                )
            ps.tvApplnNo.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_APPL_NO,
                    context.getString(R.string.app_number)
                )
            ps.tvApplnDate.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_APPL_DATE,
                    context.getString(R.string.application_date)
                )
            ps.tvName.text = langSession.getPrefsData(
                LanguageConstants.LABEL_NAME,
                context.getString(R.string.application_date)
            )
            ps.relationName.text = langSession.getPrefsData(
                LanguageConstants.LABEL_SDF,
                context.getString(R.string.sdo_of)
            )
            ps.tvDob.text = langSession.getPrefsData(
                LanguageConstants.LBL_DOB,
                context.getString(R.string.dob)
            )
            ps.tvRto.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_RTO,
                context.getString(R.string.rto)
            )
            ps.tvInstruction.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_INSTRUCTIONS,
                    context.getString(R.string.instructions)
                )
            ps.tvNoteCapturePhoto.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_INSTRUCTIONS_ONE,
                    context.getString(R.string.step1)
                )
            ps.tvNoteUplodPicSign.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_INSTRUCTIONS_THREE,
                    context.getString(R.string.step3)
                )
            ps.tvNoteUplodSign.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_INSTRUCTIONS_TWO,
                    context.getString(R.string.step2)
                )
            ps.tvSpecPhotoSign.text = langSession.getPrefsData(
                LanguageConstants.LABEL_SPEC_PS,
                context.getString(R.string.spec_ps)
            )
            ps.tvNotePhotoDimen.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_PHOTO_DIMENSIONS,
                    context.getString(R.string.val_one)
                )
            ps.tvNoteWarning.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_UPLOAD_CLEAR_PHOTO,
                    context.getString(R.string.val_two)
                )
            ps.titleUplodPicSign.text =
                langSession.getPrefsData(
                    LanguageConstants.LOGO_DL_UPLOAD_PHOTO_SIGN,
                    context.getString(R.string.upload_photo_signature)
                )
            ps.tvApplicPhoto.text = langSession.getPrefsData(
                LanguageConstants.LABEL_APP_PHOTO,
                context.getString(R.string.applicant_photo)
            )

            ps.tvApplicCapture.text = langSession.getPrefsData(
                LanguageConstants.LABEL_CAPTURE,
                context.getString(R.string.capture)
            )
            ps.tvApplicGallary.text = langSession.getPrefsData(
                LanguageConstants.LABEL_GALLERY,
                context.getString(R.string.gallery)
            )
            ps.tvApplicSignCapt.text = langSession.getPrefsData(
                LanguageConstants.LABEL_CAPTURE,
                context.getString(R.string.capture)
            )
            ps.tvApplicSignGally.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_GALLERY,
                    context.getString(R.string.gallery)
                )
            ps.uploadPhotosAndSign.text =
                langSession.getPrefsData(
                    LanguageConstants.LOGO_DL_UPLOAD_PHOTO_SIGN,
                    context.getString(R.string.upload_photo_signature)
                )

        }

        fun slotBooking(context: Context, slot: ActivityDlRenewalSlotsBinding) {
            var langSession = LanguageKeySession(context)

            slot.psl.dlDet.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DETAILS,
                context.getString(R.string.dl_det)
            )

            slot.psl.dmsUploadDoc.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DMS_UPLOAD_DOC,
                context.getString(R.string.dms_upload_doc)
            )

            slot.psl.uploadPhotoSignature.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_UPLOAD_PHOTO_SIGN,
                context.getString(R.string.upload_photo_signature)
            )

            slot.psl.feeDetails.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_FEE_DETAILS,
                context.getString(R.string.fee_details)
            )

            slot.psl.appBooking.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_APPOINTMENT_BOOK,
                context.getString(R.string.app_booking)
            )

            slot.availableGreenLabel.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_AVAIALBLE,
                    context.getString(R.string.available)
                )
            slot.bookedRedLabel.text = langSession.getPrefsData(
                LanguageConstants.LABEL_BOOKED,
                context.getString(R.string.booked)
            )
            slot.holidayBlueLabel.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_HOLIDAY,
                    context.getString(R.string.holiday)
                )
            slot.notYetGrayLabel.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_YET_TO_OPEN,
                    context.getString(R.string.yet_to_open)
                )
        }

        fun slotAck(context: Context, slot: ActivityDlSlotsAcknowBinding) {
            var langSession = LanguageKeySession(context)
            slot.dlDetailsTitle.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_AVAIALBLE,
                    context.getString(R.string.app_details)
                )
            slot.tvAppointBookSucc.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_APP_BOOKING_SUCCESSFULLY,
                    context.getString(R.string.app_booking_successful)
                )
            slot.tvAppointDate.text = langSession.getPrefsData(
                LanguageConstants.LABEL_APP_DATE,
                context.getString(R.string.app_date)
            )
            slot.tvAppointTime.text = langSession.getPrefsData(
                LanguageConstants.LABEL_APP_TIME,
                context.getString(R.string.app_time)
            )
            slot.downloadAcknow.text =
                langSession.getPrefsData(
                    LanguageConstants.VIEW_SLIP,
                    context.getString(R.string.app_slip)
                )
            slot.saveContinueToNext.text =
                langSession.getPrefsData(
                    LanguageConstants.BTN_DL_SERV_NEXT,
                    context.getString(R.string.next)
                )
        }

        fun applicationDetails(context: Context, ad: ActivityApplicationDetailsBinding) {
            var langSession = LanguageKeySession(context)

            ad.myApplicationNoTl.text =
                langSession.getPrefsData(
                    LanguageConstants.VAHAN_APPLICATION_NO,
                    context.getString(R.string.application_no)
                )

            ad.applicantNameTl.text =
                langSession.getPrefsData(
                    LanguageConstants.VAHAN_APPLICATION_NAME,
                    context.getString(R.string.applicant_name)
                )
            ad.applicationDateTl.text =
                langSession.getPrefsData(
                    LanguageConstants.LBL_DOB,
                    context.getString(R.string.date_of_birth)
                )
            ad.stateNameTl.text = langSession.getPrefsData(
                LanguageConstants.LABEL_APPL_STATUS_RTO_CODE,
                "RTO Code"
            )
            ad.rtoNameTl.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_RTO_NAME,
                context.getString(R.string.rto_name_2)
            )
            ad.transAppliedTitleTv.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_TRANSACTION_S_APPLIED,
                    context.getString(R.string.transaction_s_applied)
                )
            ad.transStatusTitleTv.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_TRANSACTION_STATUS,
                    context.getString(R.string.transaction_status)
                )

        }

        fun applicationStatus(context: Context, appStatus: ActivityApplicationStatusBinding) {
            var langSession = LanguageKeySession(context)


            appStatus.applicantDate.hint =
                langSession.getPrefsData(
                    LanguageConstants.EDIT_DL_SERV_DOB,
                    "Enter Date of Birth"
                )

            appStatus.myDateOfBirth.text =
                langSession.getPrefsData(
                    LanguageConstants.LBL_DOB,
                    "Date of Birth"
                )

            appStatus.myApplicationNo.text =
                langSession.getPrefsData(
                    LanguageConstants.VAHAN_APPLICATION_NO,
                    context.getString(R.string.application_no)
                )


            appStatus.applicationNoEt.hint =
                langSession.getPrefsData(
                    LanguageConstants.VAHAN_ENTER_APPLICATION_NO,
                    context.getString(R.string.enter_application_no)
                )

            appStatus.submitTv.text =
                langSession.getPrefsData(
                    LanguageConstants.VAHAN_BTN_SUBMIT,
                    context.getString(R.string.submit)
                )
            appStatus.cancelTv.text =
                langSession.getPrefsData(
                    LanguageConstants.VAHAN_BTN_CANCEL,
                    context.getString(R.string.cancel)
                )
        }

        fun mobileUpdate(context: Context, mobupdate: ActivitySarathiMobileUpdateBinding) {
            var langSession = LanguageKeySession(context)

            mobupdate.selectService.text = langSession.getPrefsData(
                LanguageConstants.update_Mobile_No,
                context.getString(R.string.update_mobile)
            )
            mobupdate.tvOldMobNo.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_OLD_MOB_NO,
                context.getString(R.string.old_mobile)
            )
            mobupdate.tvNewMobNo.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_NEW_MOB_NO,
                context.getString(R.string.new_mobile)
            )
            mobupdate.newMobNumber.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_MOB_NO,
                context.getString(R.string.new_mobile)
            )
            mobupdate.tvRemarkReason.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_REM_REA,
                context.getString(R.string.vahan_remark)
            )
            mobupdate.remarkReasonEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_ENTER_REASON,
                context.getString(R.string.enter_reason)
            )
            mobupdate.submitCwl.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )
            mobupdate.cancelCwl.text = langSession.getPrefsData(
                LanguageConstants.BUTTON_CANCEL,
                context.getString(R.string.cancel)
            )

        }

        fun mobileUpdate(context: Context, mobupdate2: ActivityDlMobUpdateOtpBinding) {
            var langSession = LanguageKeySession(context)

            mobupdate2.tvDlNo.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_NO,
                context.getString(R.string.driving_license_no)
            )
            mobupdate2.dlNumber.hint = langSession.getPrefsData(
                LanguageConstants.label_challan_enter_dl_no,
                context.getString(R.string.enter_driving_license_no)
            )
            mobupdate2.chassiNumber.text = langSession.getPrefsData(
                LanguageConstants.EDIT_MOBILE_NO,
                context.getString(R.string.mobile_no)
            )

            mobupdate2.mobNumber.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_MOB_NO,
                context.getString(R.string.enter_mobile)
            )

            mobupdate2.tvOtp.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_ENTER_OTP,
                context.getString(R.string.enter_otp)
            )
            mobupdate2.etOtp.hint = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_ENTER_OTP,
                context.getString(R.string.enter_otp)
            )
            mobupdate2.resendOtp.hint = langSession.getPrefsData(
                LanguageConstants.VAHAN_RESEND_OTP,
                context.getString(R.string.resend_otp)
            )

            mobupdate2.submit.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )
            mobupdate2.resetButton.text = langSession.getPrefsData(
                LanguageConstants.BUTTON_CANCEL,
                context.getString(R.string.cancel)
            )
            mobupdate2.resendOtp.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_RESEND_OTP,
                context.getString(R.string.resend_otp)
            )

        }

        fun change_of_address_confirmation(
            context: Context,
            binding: ActivityChangeOfAddressConfirmationBinding
        ) {
            var langSession = LanguageKeySession(context)

            binding.okButton.text = langSession.getPrefsData(
                LanguageConstants.BTN_OK,
                context.getString(R.string.text_ok)
            )
            binding.confirmTxt.text =
                langSession.getPrefsData(
                    LanguageConstants.CHANGE_OF_ADDRESS_IN_RC,
                    context.getString(R.string.change_of_address_in_rc)
                )
        }

        fun download_forms_activity(context: Context, binding: ActivityDownloadFormsBinding) {
            var langSession = LanguageKeySession(context)

            binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                LanguageConstants.LABEL_VIEW_FORMS,
                context.getString(R.string.view_forms)
            )
            binding.noResultTv.text =
                langSession.getPrefsData(
                    LanguageConstants.NO_FORMS_AVAILABLE,
                    context.getString(R.string.no_forms_available)
                )
            binding.downloadForm22.text =
                langSession.getPrefsData(
                    LanguageConstants.DOWNLOAD_FORM_22,
                    context.getString(R.string.download_form_22)
                )
            binding.downloadFrom14.text =
                langSession.getPrefsData(
                    LanguageConstants.DOWNLOAD_FROM_14,
                    context.getString(R.string.download_from_14)
                )
            binding.downloadForm26.text =
                langSession.getPrefsData(
                    LanguageConstants.DOWNLOAD_FORM_26,
                    context.getString(R.string.download_form_26)
                )
            binding.downloadFrom28.text =
                langSession.getPrefsData(
                    LanguageConstants.DOWNLOAD_FROM_28,
                    context.getString(R.string.download_From_28)
                )
            binding.downloadForm29.text =
                langSession.getPrefsData(
                    LanguageConstants.DOWNLOAD_FORM_29,
                    context.getString(R.string.download_form_29)
                )
            binding.downloadForm30.text =
                langSession.getPrefsData(
                    LanguageConstants.DOWNLOAD_FORM_30,
                    context.getString(R.string.download_form_30)
                )
            binding.downloadForm31.text =
                langSession.getPrefsData(
                    LanguageConstants.DOWNLOAD_FORM_31,
                    context.getString(R.string.download_form_31)
                )
            binding.downloadForm32.text =
                langSession.getPrefsData(
                    LanguageConstants.DOWNLOAD_FORM_32,
                    context.getString(R.string.download_form_32)
                )
            binding.downloadFrom33.text =
                langSession.getPrefsData(
                    LanguageConstants.DOWNLOAD_FROM_33,
                    context.getString(R.string.download_from_33)
                )
            binding.downloadForm34.text =
                langSession.getPrefsData(
                    LanguageConstants.DOWNLOAD_FORM_34,
                    context.getString(R.string.download_form_34)
                )
            binding.downloadForm35.text =
                langSession.getPrefsData(
                    LanguageConstants.DOWNLOAD_FORM_35,
                    context.getString(R.string.download_form_35)
                )
            binding.downloadForm36.text =
                langSession.getPrefsData(
                    LanguageConstants.DOWNLOAD_FORM_36,
                    context.getString(R.string.download_form_36)
                )
        }

        fun fees_details_screen(context: Context, binding: ActivityFeesDetailsScreenBinding) {

            var langSession = LanguageKeySession(context)
            binding.feeDetails.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_FEE_DETAILS,
                context.getString(R.string.fee_details)
            )
            binding.submitCod.text = langSession.getPrefsData(
                LanguageConstants.BTN_PAY_NOW,
                context.getString(R.string.pay_now)
            )
            binding.vehicleNumber.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_NO_DLYYXX0000,
                context.getString(R.string.vehicle_number)
            )
            binding.vehicleView.text = langSession.getPrefsData(
                LanguageConstants.VIEW_VEHICLE_DETAILS,
                context.getString(R.string.view_vehicle_details)
            )
            binding.description.text = langSession.getPrefsData(
                LanguageConstants.DESCRIPTION,
                context.getString(R.string.description)
            )
            binding.serviceChargesTitle.text = langSession.getPrefsData(
                LanguageConstants.SERVICE_CHARGES,
                context.getString(R.string.service_charges)
            )
            binding.feeAmountTxt.text = langSession.getPrefsData(
                LanguageConstants.FEE_AMOUNT,
                context.getString(R.string.fee_amount)
            )
            binding.fineAmountTxt.text = langSession.getPrefsData(
                LanguageConstants.FINE_AMOUNT,
                context.getString(R.string.fine_amount)
            )
            binding.totalAmountTxt.text = langSession.getPrefsData(
                LanguageConstants.TOTAL_AMOUNT,
                context.getString(R.string.total_amount)
            )
            binding.newCurrentAddress.text = langSession.getPrefsData(
                LanguageConstants.NEW_CURRENT_ADDRESS,
                context.getString(R.string.new_current_address)
            )
            binding.newPermanentAddress.text = langSession.getPrefsData(
                LanguageConstants.NEW_PERMANENT_ADDRESS,
                context.getString(R.string.new_permanent_address)
            )
            binding.skipToDms.text = langSession.getPrefsData(
                LanguageConstants.SKIP,
                context.getString(R.string.skip)
            )

            binding.rcInd.vehicledetails.text =
                langSession.getPrefsData(LanguageConstants.VAHAN_DETAILS, "Vehicle Details")
            binding.rcInd.feeDetails.text =
                langSession.getPrefsData(LanguageConstants.FEE_DETAILS, "Fee Details")
            binding.rcInd.dms.text =
                langSession.getPrefsData(LanguageConstants.DMS_UPLOAD, "DMS (Upload Docs)")

            binding.rcInd.slotbooking.text =
                langSession.getPrefsData(LanguageConstants.APPOINMENT, "Appointment Booking")

        }


        fun vahan_change_of_address(
            context: Context,
            binding: ActivityVahanChangeOfAddressBinding
        ) {
            var langSession = LanguageKeySession(context)

            binding.headerTitleVehicleDetails.text =
                langSession.getPrefsData(
                    LanguageConstants.TITLE_DL_SERV_EXIST_ADDR,
                    context.getString(R.string.existing_address)
                )
            binding.validForm.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_VALID_FROM,
                    context.getString(R.string.valid_from)
                )
            binding.newCurrentAddressDetails.text =
                langSession.getPrefsData(
                    LanguageConstants.TITLE_DL_SERV_NEW_CURR_ADDR_DETAIL,
                    context.getString(R.string.new_current_address_details)
                )
            binding.state.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_STATE,
                context.getString(R.string.state)
            )
            binding.district.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_DISTRICT,
                    context.getString(R.string.district)
                )
            binding.pincode.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_PINCODE,
                    context.getString(R.string.pincode)
                )
            binding.newPermanentAddressDetails.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_NEW_PERM_ADDR,
                context.getString(R.string.new_permanent_address_details)
            )
            binding.state2.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_STATE,
                context.getString(R.string.state)
            )
            binding.district.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_DISTRICT,
                    context.getString(R.string.district)
                )
            binding.pincode.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_PINCODE,
                    context.getString(R.string.pincode)
                )
            binding.vehicleNumber.text =
                langSession.getPrefsData(LanguageConstants.VEHICLE_NO_DLYYXX0000, "")
            binding.vehicleView.text =
                langSession.getPrefsData(
                    LanguageConstants.VIEW_VEHICLE_DETAILS,
                    context.getString(R.string.view_vehicle_details)
                )
            binding.topHolder.vahanServiceLable.text =
                langSession.getPrefsData(
                    LanguageConstants.CHANGE_OF_ADDRESS_IN_RC2,
                    context.getString(R.string.change_of_address_in_rc2)
                )

            binding.headerTitleVehicleDetails.text =
                langSession.getPrefsData(
                    LanguageConstants.EXISTING_ADDRESS,
                    context.getString(R.string.existing_address)
                )
            binding.currentAddressTxt.text =
                langSession.getPrefsData(
                    LanguageConstants.CURRENT_ADDRESS,
                    context.getString(R.string.current_address)
                )
            binding.permanentAddress.text =
                langSession.getPrefsData(
                    LanguageConstants.PERMANENT_ADDRESS,
                    context.getString(R.string.permanent_address)
                )
            binding.permanentAddress2.text =
                langSession.getPrefsData(
                    LanguageConstants.PERMANENT_ADDRESS,
                    context.getString(R.string.permanent_address)
                )
            binding.validFromTv.hint = langSession.getPrefsData(
                LanguageConstants.SELECT_DATE,
                context.getString(R.string.select_date)
            )
            binding.newCurrentAddress.text =
                langSession.getPrefsData(
                    LanguageConstants.HOUSE_NO_AND_STREET_NAME,
                    context.getString(R.string.house_no_and_street_name)
                )
            binding.villageTownCity.text =
                langSession.getPrefsData(
                    LanguageConstants.VILLAGE_TOWN_CITY,
                    context.getString(R.string.village_town_city)
                )
            binding.sameAsCurrent.text =
                langSession.getPrefsData(
                    LanguageConstants.SAME_AS_CURRENT_ADDRESS,
                    context.getString(R.string.same_as_current_address)
                )
            binding.landmarkPoliceStation.text =
                langSession.getPrefsData(
                    LanguageConstants.LANDMARK_POLICE_STATION,
                    context.getString(R.string.landmark_police_station)
                )
            binding.houseNoAndStreetName.text =
                langSession.getPrefsData(
                    LanguageConstants.HOUSE_NO_AND_STREET_NAME,
                    context.getString(R.string.house_no_and_street_name)
                )
            binding.villageTownCity2.text =
                langSession.getPrefsData(LanguageConstants.VILLAGE_TOWN_CITY, "Village/Town/City")
            binding.landmarkPoliceStation2.text =
                langSession.getPrefsData(
                    LanguageConstants.LANDMARK_POLICE_STATION,
                    context.getString(R.string.landmark_police_station)
                )
            binding.state2.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_STATE,
                context.getString(R.string.state)
            )
            binding.district2.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_DISTRICT,
                    context.getString(R.string.district)
                )
            binding.pincode2.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_PINCODE,
                    context.getString(R.string.pincode)
                )
            binding.submitCod.text =
                langSession.getPrefsData(
                    LanguageConstants.VAHAN_BTN_SUBMIT,
                    context.getString(R.string.submit)
                )

            binding.rcInd.vehicledetails.text =
                langSession.getPrefsData(LanguageConstants.VAHAN_DETAILS, "Vehicle Details")
            binding.rcInd.feeDetails.text =
                langSession.getPrefsData(LanguageConstants.FEE_DETAILS, "Fee Details")
            binding.rcInd.dms.text =
                langSession.getPrefsData(LanguageConstants.DMS_UPLOAD, "DMS (Upload Docs)")

            binding.rcInd.slotbooking.text =
                langSession.getPrefsData(LanguageConstants.APPOINMENT, "Appointment Booking")

        }

        fun vahan_common_confirmation_screen(
            context: Context,
            binding: ActivityChangeOfAddressConfirmationBinding
        ) {
            var langSession = LanguageKeySession(context)
            binding.confirmTxt.text = langSession.getPrefsData(
                LanguageConstants.CHANGE_OF_ADDRESS_IN_RC,
                context.getString(R.string.change_of_address_in_rc)
            )
            binding.okButton.text = langSession.getPrefsData(
                LanguageConstants.BTN_OK,
                context.getString(R.string.text_ok)
            )
        }

        fun vahan_details_for_rc_particulara(context: Context, binding: RcPartucalarLayoutBinding) {
            var langSession = LanguageKeySession(context)
            binding.vehicleNumber.text =
                langSession.getPrefsData(
                    LanguageConstants.VEHICLE_DETAILS,
                    context.getString(R.string.vehicle_details)
                )
            binding.headerTitleOwnerDetails.text =
                langSession.getPrefsData(
                    LanguageConstants.OWNER_DETAILS,
                    context.getString(R.string.owner_details)
                )
            binding.ownerName.text =
                langSession.getPrefsData(
                    LanguageConstants.VAHAN_OWNER_NAME,
                    context.getString(R.string.owner_name)
                )
            binding.relation.text = langSession.getPrefsData(
                LanguageConstants.RELATION,
                context.getString(R.string.relation)
            )
            binding.txtKycDetails.text =
                langSession.getPrefsData(
                    LanguageConstants.AS_PER_AADHAR,
                    context.getString(R.string.as_per_aadhar)
                )
            binding.ownerNameTextview.text =
                langSession.getPrefsData(
                    LanguageConstants.VAHAN_OWNER_NAME,
                    context.getString(R.string.owner_name)
                )
            binding.currentAdd.text =
                langSession.getPrefsData(
                    LanguageConstants.CURRENT_ADDRESS,
                    context.getString(R.string.current_add)
                )
            binding.txtCurrentAdd.text =
                langSession.getPrefsData(
                    LanguageConstants.CURRENT_ADDRESS,
                    context.getString(R.string.current_add)
                )
            binding.headerTitleVehicleDetails.text =
                langSession.getPrefsData(
                    LanguageConstants.VEHICLE_DETAILS,
                    context.getString(R.string.vehicle_details)
                )
            binding.vehicleClass.text =
                langSession.getPrefsData(
                    LanguageConstants.VEHICLE_CLASS,
                    context.getString(R.string.vehicle_class)
                )
            binding.vehicleCategory.text =
                langSession.getPrefsData(
                    LanguageConstants.VEHICLE_DETAILS,
                    context.getString(R.string.vehicle_category)
                )
            binding.makerName.text = langSession.getPrefsData(
                LanguageConstants.MAKER_NAME,
                context.getString(R.string.maker_name)
            )
            binding.makerModel.text = langSession.getPrefsData(
                LanguageConstants.MAKER_MODEL,
                context.getString(R.string.maker_model)
            )
            binding.registrationDate.text =
                langSession.getPrefsData(
                    LanguageConstants.REGISTRATION_DATE,
                    context.getString(R.string.registration_date)
                )
            binding.fuelType.text = langSession.getPrefsData(
                LanguageConstants.FUEL_TYPE,
                context.getString(R.string.fuel_type)
            )
            binding.normsDescription.text =
                langSession.getPrefsData(
                    LanguageConstants.NORMS_DESCRIPTION,
                    context.getString(R.string.norms_description)
                )
            binding.fitnessValidUpto.text =
                langSession.getPrefsData(
                    LanguageConstants.FITNESS_VALID_UPTO,
                    context.getString(R.string.fitness_valid_upto)
                )
            binding.taxValidUpto.text =
                langSession.getPrefsData(
                    LanguageConstants.TAX_VALID_UPTO,
                    context.getString(R.string.tax_valid_upto)
                )
            binding.headerTitlePuccDetails.text =
                langSession.getPrefsData(
                    LanguageConstants.PUCC_DETAILS,
                    context.getString(R.string.pucc_details)
                )
            binding.puccValidUpto.text =
                langSession.getPrefsData(
                    LanguageConstants.PUCC_VALID_UPTO,
                    context.getString(R.string.pucc_valid_upto)
                )
            binding.puccValidUptoEt.hint =
                langSession.getPrefsData(
                    LanguageConstants.PUCC_VALID_UPTO,
                    context.getString(R.string.enter_pucc_valid_upto)
                )
            binding.headerTitle.text =
                langSession.getPrefsData(
                    LanguageConstants.INSURANCE_DETAILS,
                    context.getString(R.string.insurance_details)
                )
            binding.insurancePolicyNo.text =
                langSession.getPrefsData(
                    LanguageConstants.INSURANCE_POLICY_NO,
                    context.getString(R.string.insurance_policy_no)
                )
            binding.insurancePolicyNoEt.text =
                langSession.getPrefsData(
                    LanguageConstants.ENTER_INSURANCE_POLICY_NUMBER,
                    context.getString(R.string.enter_insurance_policy_number)
                )
            binding.insuranceCompanyName.text =
                langSession.getPrefsData(
                    LanguageConstants.INSURANCE_COMPANY_NAME,
                    context.getString(R.string.insurance_company_name)
                )
            binding.insuranceCompanyEt.text =
                langSession.getPrefsData(
                    LanguageConstants.INSURANCE_COMPANY,
                    context.getString(R.string.insurance_company)
                )
            binding.insuranceValidUpto.text =
                langSession.getPrefsData(
                    LanguageConstants.INSURANCE_VALID_UPTO,
                    context.getString(R.string.insurance_valid_upto)
                )
            binding.insuranceValidUptoEt.text =
                langSession.getPrefsData(
                    LanguageConstants.INSURANCE_VALID_UPTO,
                    context.getString(R.string.insurance_valid_upto)
                )
            binding.headerTitleFinancerDetails.text =
                langSession.getPrefsData(
                    LanguageConstants.FINANCER_DETAILS,
                    context.getString(R.string.financer_details)
                )
            binding.financedFrom.text =
                langSession.getPrefsData(
                    LanguageConstants.FINANCED_FROM,
                    context.getString(R.string.financed_from)
                )
            binding.headerTitlePermitDetails.text =
                langSession.getPrefsData(
                    LanguageConstants.PERMIT_DETAILS,
                    context.getString(R.string.permit_details)
                )
            binding.permitNo.text = langSession.getPrefsData(
                LanguageConstants.PERMIT_NO,
                context.getString(R.string.permit_no)
            )
            binding.permitNoEt.hint =
                langSession.getPrefsData(
                    LanguageConstants.ENTER_PERMIT_NO,
                    context.getString(R.string.enter_permit_no)
                )
            binding.permitType.text = langSession.getPrefsData(
                LanguageConstants.PERMIT_TYPE,
                context.getString(R.string.permit_type)
            )
            binding.permitTypeEt.hint =
                langSession.getPrefsData(
                    LanguageConstants.ENTER_PERMIT_TYPE,
                    context.getString(R.string.enter_permit_type)
                )
            binding.permitIssueDate.text =
                langSession.getPrefsData(
                    LanguageConstants.PERMIT_ISSUE_DATE,
                    context.getString(R.string.permit_issue_date)
                )
            binding.permitIssueDateEt.hint =
                langSession.getPrefsData(
                    LanguageConstants.PERMIT_ISSUE_DATE,
                    context.getString(R.string.permit_issue_date)
                )
            binding.permitValidFrom.text =
                langSession.getPrefsData(
                    LanguageConstants.PERMIT_VALID_FROM,
                    context.getString(R.string.permit_valid_from)
                )
            binding.permitValidFromEt.hint =
                langSession.getPrefsData(
                    LanguageConstants.ENTER_PERMIT_VALID_FROM,
                    context.getString(R.string.enter_permit_valid_from)
                )
            binding.permitValidUpto.text =
                langSession.getPrefsData(
                    LanguageConstants.PERMIT_VALID_UPTO,
                    context.getString(R.string.permit_valid_upto)
                )
            binding.permitValidFromEt.hint =
                langSession.getPrefsData(
                    LanguageConstants.ENTER_PERMIT_VALID_FROM,
                    context.getString(R.string.enter_permit_valid_from)
                )
            binding.nationalPermitNo.text =
                langSession.getPrefsData(
                    LanguageConstants.NATIONAL_PERMIT_NO,
                    context.getString(R.string.national_permit_no)
                )
            binding.nationalPermitNoEt.hint =
                langSession.getPrefsData(
                    LanguageConstants.ENTER_PERMIT_NO,
                    context.getString(R.string.enter_permit_no)
                )
            binding.nationalPermitIssuedBy.text =
                langSession.getPrefsData(
                    LanguageConstants.NATIONAL_PERMIT_ISSUED_BY,
                    context.getString(R.string.national_permit_issued_by)
                )
            binding.nationalPermitIssuedByEt.hint =
                langSession.getPrefsData(
                    LanguageConstants.ENTER_PERMIT_ISSUED_BY,
                    context.getString(R.string.enter_permit_issued_by)
                )
            binding.nationalPermitValidUpto.text =
                langSession.getPrefsData(
                    LanguageConstants.NATIONAL_PERMIT_VALID_UPTO,
                    context.getString(R.string.national_permit_valid_upto)
                )
            binding.nationalPermitUptoEt.hint =
                langSession.getPrefsData(
                    LanguageConstants.PERMIT_VALID_UPTO,
                    context.getString(R.string.permit_valid_upto)
                )
            binding.next.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_NEXT,
                context.getString(R.string.next)
            )


        }

        fun vahan_download_receipt_Activity(
            context: Context,
            binding: ActivityDownloadReceiptBinding
        ) {
            var langSession = LanguageKeySession(context)

            binding.idLayoutTitle.text =
                langSession.getPrefsData(
                    LanguageConstants.LOGO_REPRINT_RECEIPT,
                    context.getString(R.string.reprint_receipt)
                )
            binding.applicationNo.text =
                langSession.getPrefsData(
                    LanguageConstants.VAHAN_APPLICATION_NO,
                    context.getString(R.string.application_no)
                )
            binding.txtApplicationNo.setHint(
                langSession.getPrefsData(
                    LanguageConstants.VAHAN_ENTER_APPLICATION_NO,
                    context.getString(R.string.enter_application_no)
                )
            )
            binding.txtRegNo.setHint(
                langSession.getPrefsData(
                    LanguageConstants.VAHAN_ENTER_REGISTRATION_NO,
                    context.getString(R.string.enter_registration_no)
                )
            )
            binding.registrationNo.text =
                langSession.getPrefsData(
                    LanguageConstants.VAHAN_REGISTRATION_NO,
                    context.getString(R.string.registration_no)
                )
            binding.chassisTv.text =
                langSession.getPrefsData(
                    LanguageConstants.VAHAN_CHASSIS_NO_LAST_FIVE,
                    context.getString(R.string.chasis_no_last5_digits)
                )
            binding.txtChassisNo.setHint(
                langSession.getPrefsData(
                    LanguageConstants.VAHAN_ENTER_CHASSIS_NO,
                    context.getString(R.string.enter_chassis_no)
                )
            )
            binding.idSubmit.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )
            binding.idCancel.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_CANCEL,
                context.getString(R.string.cancel)
            )
        }


        fun vahan_face_less_confirmation(
            context: Context,
            binding: VahanConfirmationFacelessBinding
        ) {


            var langSession = LanguageKeySession(context)

            var strUnderLine = SpannableString(
                langSession.getPrefsData(
                    LanguageConstants.REDIRECT_LINK_TO_APPLICATION_STATUS,
                    context.getString(R.string.redirect_link_to_application_status)
                )
            )
            strUnderLine.setSpan(UnderlineSpan(), 0, strUnderLine.length, 0)
            binding.applStatusLink.text = strUnderLine

            binding.saveAsImage.text =
                langSession.getPrefsData(
                    LanguageConstants.BTN_DL_SERV_SAVE_IMAGE,
                    context.getString(R.string.save_as_image)
                )
            binding.okButton.text = langSession.getPrefsData(
                LanguageConstants.LABEL_HOME,
                context.getString(R.string.home)
            )

        }

        fun vahan_main_view_screen(context: Context, binding: ActivityVahanMainViewScreenBinding) {

            var langSession = LanguageKeySession(context)
            binding.vahanServiceLable.text = langSession.getPrefsData(LanguageConstants.PAY_TAX, "")
            binding.enterVehicleNo.text = langSession.getPrefsData(
                LanguageConstants.ENTER_VEHICLE_NO,
                context.getString(R.string.enter_vehicle_no)
            )
            binding.btnMyVehicle.text = langSession.getPrefsData(
                LanguageConstants.MY_VEHICLES,
                context.getString(R.string.my_vehicles)
            )
            binding.btnOtheVehicle.text = langSession.getPrefsData(
                LanguageConstants.OTHER_NEW_VEHICLE,
                context.getString(R.string.other_new_vehicle)
            )
            binding.vehicleNo.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_NO,
                context.getString(R.string.vehicle_no)
            )
            binding.chasisNoLastFiveDigits.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_CHASSIS_NO_LAST_FIVE,
                context.getString(R.string.chassis_no_last_five_digits)
            )
            binding.vehicleNumber.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_RC_NO_FOR_PENDING_TRANSACTION,
                context.getString(R.string.enter_rc_no_for_pending_transaction)
            )
            binding.chassiNumber.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_LAST_FIVE_DIGITS,
                context.getString(R.string.enter_last_five_digits)
            )
            binding.notes.text =
                langSession.getPrefsData(LanguageConstants.NOTES, context.getString(R.string.notes))
            binding.newNote.text = langSession.getPrefsData(
                LanguageConstants.DL_SERV_NOTE,
                context.getString(R.string.new_note)
            )
            binding.submitButton.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )
            binding.btnCancel.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_CANCEL,
                context.getString(R.string.cancel)
            )
            binding.resetButton.text = langSession.getPrefsData(
                LanguageConstants.BTN_RESET,
                context.getString(R.string.reset)
            )
        }


        fun vahan_process_with_adhar(
            context: Context,
            binding: ActivityVahanProcessWithAdharBinding
        ) {

            var langSession = LanguageKeySession(context)

            binding.enterOtp2.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_ENTER_OTP,
                context.getString(R.string.enter_otp)
            )
            binding.enterOtp.setHint(
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_ENTER_OTP,
                    context.getString(R.string.enter_otp)
                )
            )
            binding.resendOtp.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_RESEND_OTP,
                context.getString(R.string.resend_otp)
            )
            binding.txtServiceSubmit.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_GEN_OTP,
                context.getString(R.string.generate_otp)
            )
            binding.txtReset.text = langSession.getPrefsData(
                LanguageConstants.BTN_RESET,
                context.getString(R.string.reset)
            )
            binding.selectedServiceTv.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_SERVICE,
                context.getString(R.string.vehicle_service)
            )
            binding.vehicleNumber.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_NUMBER,
                context.getString(R.string.vehicle_number)
            )
            binding.enterVirtualIdTv.text = langSession.getPrefsData(
                LanguageConstants.PLEASE_ENTER_AADHAAR,
                context.getString(R.string.please_enter_aadhaar)
            )
            binding.adharRadio.text = langSession.getPrefsData(
                LanguageConstants.AADHAR_NO,
                context.getString(R.string.aadhar_no)
            )
            binding.vidRadio.text = langSession.getPrefsData(
                LanguageConstants.VID,
                context.getString(R.string.vid)
            )
            binding.etOtp.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_AADHAAR_NUMBER,
                context.getString(R.string.enter_aadhaar_number)
            )

            var strUnderLine = SpannableString(
                langSession.getPrefsData(
                    LanguageConstants.AGREE_WITH_AADHAR_TERMS,
                    context.getString(R.string.agree_with_aadhar_terms)
                )
            )
            strUnderLine.setSpan(UnderlineSpan(), 0, strUnderLine.length, 0)
            binding.termsConditions.text = strUnderLine

            binding.enterOtp2.text = langSession.getPrefsData(
                LanguageConstants.EDIT_ENTER_OTP,
                context.getString(R.string.enter_otp)
            )
            binding.enterOtp.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_ENTER_OTP,
                context.getString(R.string.enter_otp)
            )
            binding.resendOtp.text = langSession.getPrefsData(
                LanguageConstants.RESEND_OTP,
                context.getString(R.string.resend_otp)
            )
            binding.notes.text = langSession.getPrefsData(
                LanguageConstants.NOTES,
                context.getString(R.string.notes)
            )
            binding.facelessServices.text = langSession.getPrefsData(
                LanguageConstants.FACELESS_SERVICES,
                context.getString(R.string.faceless_services)
            )
            binding.verifyUser.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )
            binding.txtResetOtp.text = langSession.getPrefsData(
                LanguageConstants.BTN_RESET,
                context.getString(R.string.reset)
            )
            binding.aadherTitle.text = langSession.getPrefsData(
                LanguageConstants.aadharBasedEkyc,
                context.getString(R.string.addherTitle)
            )
        }

        fun vahan_process_with_MobileNO(
            context: Context,
            binding: ActivityVahanGenerateOTPScreenBinding,
            reset: AppCompatButton,
            generate: AppCompatButton
        ) {
            var langSession = LanguageKeySession(context)
            binding.vehileNo.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_NO,
                context.getString(R.string.vehicle_number)
            )
            binding.enterMobileTv.setText(
                langSession.getPrefsData(
                    LanguageConstants.lbl_registered_mobile_no,
                    "Registered Mobile No."
                )
            )
            binding.updateMob.text = langSession.getPrefsData(
                LanguageConstants.update_Mobile_No,
                context.getString(R.string.update2)
            )
            binding.noteText.text = langSession.getPrefsData(
                LanguageConstants.mobile_number_is_added,
                context.getString(R.string.mobile_correct_added)
            )
            reset.text = langSession.getPrefsData(
                LanguageConstants.BTN_RESET,
                context.getString(R.string.reset)
            )
            generate.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_GEN_OTP,
                context.getString(R.string.generate_otp)
            )
            binding.selectedServiceTv.text =
                langSession.getPrefsData(
                    LanguageConstants.VEHICLE_SERVICE,
                    context.getString(R.string.vehicle_service)
                )

//            val yourtext =
//                "<a style='text-decoration:underline' href='http://some.url'" +langSession.getPrefsData(LanguageConstants.TITLE_DL_SERV_TERMS_COND, context.getString(R.string.agree_terms_cond))+"</a>"

            var strUnderLine = SpannableString(
                langSession.getPrefsData(
                    LanguageConstants.TITLE_DL_SERV_TERMS_COND,
                    context.getString(R.string.agree_terms_cond)
                )
            )
            strUnderLine.setSpan(UnderlineSpan(), 0, strUnderLine.length, 0)
            binding.agreeTermCond.text = strUnderLine
//            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
//                binding.agreeTermCond.text = Html.fromHtml(yourtext, Html.FROM_HTML_MODE_COMPACT)
//            }
//            else
//            {
//                binding.agreeTermCond.text = langSession.getPrefsData(LanguageConstants.TITLE_DL_SERV_TERMS_COND, context.getString(R.string.agree_terms_cond))
//            }

        }

        fun vahan_Select_service_screen(
            context: Context,
            binding: ActivityVahanSelectServiceScreenBinding
        ) {
            var langSession = LanguageKeySession(context)
            binding.vahanServiceLable.text =
                langSession.getPrefsData(
                    LanguageConstants.VEHICLE_SERVICE,
                    context.getString(R.string.vehicle_service)
                )
            binding.vehicleNumber.text =
                langSession.getPrefsData(
                    LanguageConstants.VEHICLE_NUMBER,
                    context.getString(R.string.vehicle_number)
                )
            binding.txtVehicleNumber.text =
                langSession.getPrefsData(
                    LanguageConstants.VEHICLE_NUMBER,
                    context.getString(R.string.vehicle_number)
                )
            binding.state.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_STATE,
                context.getString(R.string.state)
            )
            binding.rto.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_RTO,
                context.getString(R.string.rto)
            )
            binding.duplicateRc.text =
                langSession.getPrefsData(
                    LanguageConstants.ISSUE_OF_DUPLICATE_RC,
                    context.getString(R.string.issue_of_duplicate_rc)
                )
            binding.changeOfAddress.text =
                langSession.getPrefsData(
                    LanguageConstants.CHANGE_OF_ADDRESS_IN_RC,
                    context.getString(R.string.change_of_address_in_rc)
                )
            //    binding.
            binding.transOwner.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_TRANSFER_OWNERSHIP,
                    context.getString(R.string.transfer_of_ownership)
                )
            binding.rcParticular.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_RC_PARTICULAR,
                    context.getString(R.string.rc_particular)
                )
            binding.txtServiceSubmit.text =
                langSession.getPrefsData(
                    LanguageConstants.BTN_DL_SERV_NEXT,
                    context.getString(R.string.next)
                )
            binding.txtReset.text = langSession.getPrefsData(
                LanguageConstants.BTN_RESET,
                context.getString(R.string.reset)
            )
            binding.hyperAdd.text =
                langSession.getPrefsData(
                    LanguageConstants.HYPOTHECATION_ADDITION,
                    context.getString(R.string.hypothecation_addition)
                )
            binding.hyperTerm.text =
                langSession.getPrefsData(
                    LanguageConstants.HYPOTHECATION_TERMINATION,
                    context.getString(R.string.hypothecation_termination)
                )
            binding.hyperCon.text =
                langSession.getPrefsData(
                    LanguageConstants.HYPOTHECATION_CONTINUATION,
                    context.getString(R.string.hypothecation_continuation)
                )
            binding.nocService.text =
                langSession.getPrefsData(
                    LanguageConstants.NO_OBJECTION_CERTIFICATE_NOC,
                    context.getString(R.string.no_objection_certificate_noc)
                )
        }

        fun vahan_vehicle_details_service(
            context: Context,
            binding: FragmentVehicleDetailsBinding
        ) {
            // binding.vehicleNumber.text=LanguageConstants.
            var langSession = LanguageKeySession(context)

            binding.ownerName.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_OWNER_NAME,
                context.getString(R.string.owner_name)
            )


            binding.ownerNameTextview.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_OWNER_NAME,
                context.getString(R.string.owner_name)
            )
            // binding.currentAdd.text=LanguageConstants.
            binding.close.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_CLOSE,
                context.getString(R.string.close)
            )
            binding.vehicleNumber.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_DETAILS,
                context.getString(R.string.vehicle_details)
            )
            binding.headerTitleOwnerDetails.text = langSession.getPrefsData(
                LanguageConstants.OWNER_DETAILS,
                context.getString(R.string.owner_details)
            )

            binding.ownerName.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_OWNER_NAME,
                context.getString(R.string.owner_name)
            )
            binding.relation.text = langSession.getPrefsData(
                LanguageConstants.RELATION,
                context.getString(R.string.relation)
            )
            binding.txtKycDetails.text = langSession.getPrefsData(
                LanguageConstants.AS_PER_AADHAR,
                context.getString(R.string.as_per_aadhar)
            )
            binding.ownerNameTextview.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_OWNER_NAME,
                context.getString(R.string.owner_name)
            )
            binding.currentAdd.text = langSession.getPrefsData(
                LanguageConstants.CURRENT_ADDRESS,
                context.getString(R.string.current_add)
            )
            /*  binding.txtCurrentAdd.text=langSession.getPrefsData(LanguageConstants.CURRENT_ADDRESS,
                  context.getString(R.string.current_add))
            */
            binding.headerTitleVehicleDetails.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_DETAILS,
                context.getString(R.string.vehicle_details)
            )
            binding.vehicleClass.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_CLASS,
                context.getString(R.string.vehicle_class)
            )
            binding.vehicleCategory.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_DETAILS,
                context.getString(R.string.vehicle_category)
            )
            binding.makerName.text = langSession.getPrefsData(
                LanguageConstants.MAKER_NAME,
                context.getString(R.string.maker_name)
            )
            binding.makerModel.text = langSession.getPrefsData(
                LanguageConstants.MAKER_MODEL,
                context.getString(R.string.maker_model)
            )
            binding.registrationDate.text = langSession.getPrefsData(
                LanguageConstants.REGISTRATION_DATE,
                context.getString(R.string.registration_date)
            )
            binding.fuelType.text = langSession.getPrefsData(
                LanguageConstants.FUEL_TYPE,
                context.getString(R.string.fuel_type)
            )
            binding.normsDescription.text = langSession.getPrefsData(
                LanguageConstants.NORMS_DESCRIPTION,
                context.getString(R.string.norms_description)
            )

            binding.fitnessValidUpto.text = langSession.getPrefsData(
                LanguageConstants.FITNESS_VALID_UPTO,
                context.getString(R.string.fitness_valid_upto)
            )
            binding.taxValidUpto.text = langSession.getPrefsData(
                LanguageConstants.TAX_VALID_UPTO,
                context.getString(R.string.tax_valid_upto)
            )
            binding.headerTitlePuccDetails.text = langSession.getPrefsData(
                LanguageConstants.PUCC_DETAILS,
                context.getString(R.string.pucc_details)
            )
            binding.puccValidUpto.text = langSession.getPrefsData(
                LanguageConstants.PUCC_VALID_UPTO,
                context.getString(R.string.pucc_valid_upto)
            )
            // binding.puccValidUptoEt.hint=
            binding.headerTitle.text = langSession.getPrefsData(
                LanguageConstants.INSURANCE_DETAILS,
                context.getString(R.string.insurance_details)
            )
            binding.insurancePolicyNo.text = langSession.getPrefsData(
                LanguageConstants.INSURANCE_POLICY_NO,
                context.getString(R.string.insurance_policy_no)
            )
            // binding.insurancePolicyNoEt.text=LanguageConstants.ENTER_INSURANCE_POLICY_NUMBER

            binding.insuranceCompanyName.text = langSession.getPrefsData(
                LanguageConstants.INSURANCE_COMPANY_NAME,
                context.getString(R.string.insurance_company_name)
            )
            //  binding.insuranceCompanyEt.text=LanguageConstants.INSURANCE_COMPANY
            binding.insuranceValidUpto.text = langSession.getPrefsData(
                LanguageConstants.INSURANCE_VALID_UPTO,
                context.getString(R.string.insurance_valid_upto)
            )
            //  binding.insuranceValidUptoEt.text=LanguageConstants.INSURANCE_VALID_UPTO
            binding.headerTitleFinancerDetails.text = langSession.getPrefsData(
                LanguageConstants.FINANCER_DETAILS,
                context.getString(R.string.financer_details)
            )
            binding.financedFrom.text = langSession.getPrefsData(
                LanguageConstants.FINANCED_FROM,
                context.getString(R.string.financed_from)
            )
            binding.headerTitlePermitDetails.text = langSession.getPrefsData(
                LanguageConstants.PERMIT_DETAILS,
                context.getString(R.string.permit_details)
            )

            binding.permitNo.text = langSession.getPrefsData(
                LanguageConstants.PERMIT_NO,
                context.getString(R.string.permit_no)
            )
            //  binding.permitNoEt.hint=LanguageConstants.ENTER_PERMIT_NO
            binding.permitType.text = langSession.getPrefsData(
                LanguageConstants.PERMIT_TYPE,
                context.getString(R.string.permit_type)
            )
            // binding.permitTypeEt.hint=LanguageConstants.ENTER_PERMIT_TYPE
            binding.permitIssueDate.text = langSession.getPrefsData(
                LanguageConstants.PERMIT_ISSUE_DATE,
                context.getString(R.string.permit_issue_date)
            )
            //  binding.permitIssueDateEt.hint=LanguageConstants.PERMIT_ISSUE_DATE
            binding.permitValidFrom.text = langSession.getPrefsData(
                LanguageConstants.PERMIT_VALID_FROM,
                context.getString(R.string.permit_valid_from)
            )
            //   binding.permitValidFromEt.hint=LanguageConstants.ENTER_PERMIT_VALID_FROM
            binding.permitValidUpto.text = langSession.getPrefsData(
                LanguageConstants.PERMIT_VALID_UPTO,
                context.getString(R.string.permit_valid_upto)
            )

            binding.nationalPermitNo.text = langSession.getPrefsData(
                LanguageConstants.NATIONAL_PERMIT_NO,
                context.getString(R.string.national_permit_no)
            )

            binding.nationalPermitIssuedBy.text = langSession.getPrefsData(
                LanguageConstants.NATIONAL_PERMIT_ISSUED_BY,
                context.getString(R.string.national_permit_issued_by)
            )
            //  binding.nationalPermitIssuedByEt.hint=LanguageConstants.ENTER_PERMIT_ISSUED_BY
            binding.nationalPermitValidUpto.text = langSession.getPrefsData(
                LanguageConstants.NATIONAL_PERMIT_VALID_UPTO,
                context.getString(R.string.national_permit_valid_upto)
            )
            //  binding.nationalPermitUptoEt.hint=LanguageConstants.PERMIT_VALID_UPTO
            //   binding.next.text=LanguageConstants.BTN_DL_SERV_NEXT


        }

        fun vahan_update_mobile_activity(
            context: Context,
            binding: ActivityVahanUpdateMobileBinding
        ) {
            val langSession = LanguageKeySession(context)
            binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_UPDATE_MOB,
                context.getString(R.string.update_mobile_no)
            )
            binding.registrationNo.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_REGISTRATION_NO,
                context.getString(R.string.registration_no)
            )
            binding.regNoEt.hint = langSession.getPrefsData(
                LanguageConstants.VAHAN_ENTER_REGISTRATION_NO,
                context.getString(R.string.enter_registration_no)
            )
            binding.chassisNo.text = langSession.getPrefsData(
                LanguageConstants.CHASSIS_NO_FULL,
                context.getString(R.string.chassis_no_full)
            )
            binding.chassisNoEt.hint = langSession.getPrefsData(
                LanguageConstants.VAHAN_ENTER_CHASSIS_NO,
                context.getString(R.string.enter_chasis_no)
            )
            binding.engineNo.text = langSession.getPrefsData(
                LanguageConstants.ENGINE_NO_FULL,
                context.getString(R.string.engine_no_full)
            )
            binding.engineNoEt.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_ENGINE_NO,
                context.getString(R.string.enter_engine_no)
            )
            binding.registrationDt.text = langSession.getPrefsData(
                LanguageConstants.REGISTRATION_DATE,
                context.getString(R.string.registration_dt)
            )
            binding.registrationDateEt.hint = langSession.getPrefsData(
                LanguageConstants.VIEW_VEHICLE_DETAILSDD_MM_YYYY,
                context.getString(R.string.dd_mm_yyyy)
            )
            binding.registrationUptoDate.text = langSession.getPrefsData(
                LanguageConstants.RegistrationFitnessValidUpto,
                context.getString(R.string.regFitValidUpto)
            )
            binding.registrationUptoEt.hint = langSession.getPrefsData(
                LanguageConstants.VIEW_VEHICLE_DETAILSDD_MM_YYYY,
                context.getString(R.string.dd_mm_yyyy)
            )

            binding.updateMobileHintTv.text = langSession.getPrefsData(
                LanguageConstants.UpdateMobileHint,
                context.getString(R.string.update_mobile_hint)
            )
            binding.idSubmit.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )
            binding.idCancel.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_CANCEL,
                context.getString(R.string.cancel)
            )
        }


        fun vahan_confirm_update_mobile(
            context: Context,
            binding: ActivityVahanConfirmUpdateMobileBinding
        ) {
            var langSession = LanguageKeySession(context)

            binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_UPDATE_MOB,
                context.getString(R.string.update_mobile_no_1)
            )
            binding.updateMobileNo.text = langSession.getPrefsData(
                LanguageConstants.update_Mobile_No,
                context.getString(R.string.update_mobile_no)
            )
            binding.aadharTv.text = langSession.getPrefsData(
                LanguageConstants.ENTER_AADHAAR_NO,
                context.getString(R.string.enter_aadhaar_no)
            )
            binding.aadharNoEt.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_AADHAAR_NO,
                context.getString(R.string.enter_aadhaar_no)
            )
            binding.registeredNameEt.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_NAME_AS_PER_AADHAR,
                context.getString(R.string.enter_name_as_per_aadhar)
            )
            binding.registeredMobileNoTv.text = langSession.getPrefsData(
                LanguageConstants.ENTER_MOBILE_AS_PER_AADHAR,
                context.getString(R.string.enter_mobile_as_per_aadhar)
            )
            binding.mobileNoEt.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_MOBILE_AS_PER_AADHAR,
                context.getString(R.string.enter_mobile_as_per_aadhar)
            )
            binding.newMobileNoTv.text = langSession.getPrefsData(
                LanguageConstants.ENTER_NEW_MOBILE_NO,
                context.getString(R.string.enter_new_mobile_no)
            )
            binding.newMobileNoEt.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_NEW_MOBILE_NO,
                context.getString(R.string.enter_new_mobile_no)
            )
            binding.agreeTermCond.text = langSession.getPrefsData(
                LanguageConstants.AGREE_TERMS_COND,
                context.getString(R.string.agree_terms_cond)
            )
            binding.noteTv.text = langSession.getPrefsData(
                LanguageConstants.NOTES,
                context.getString(R.string.notes)
            )
            binding.note1Tv.text = langSession.getPrefsData(
                LanguageConstants.DL_SERV_NOTE,
                context.getString(R.string.new_note)
            )
            binding.updateMobileNoBtn.text = langSession.getPrefsData(
                LanguageConstants.update_Mobile_No,
                context.getString(R.string.update_mobile_no)
            )
            binding.cancelBtn.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_CANCEL,
                context.getString(R.string.cancel)
            )
        }

        fun vahan_transfer_owner_view(
            context: Context,
            binding: VahanHypothecationAdditionBinding
        ) {

            var langSession = LanguageKeySession(context)

            binding.vehicleNumberTv.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_NO_DLYYXX0000,
                context.getString(R.string.vehicle_no_dlyyxx0000)
            )
            binding.vehicleView.text = langSession.getPrefsData(
                LanguageConstants.VIEW_VEHICLE_DETAILS,
                context.getString(R.string.view_vehicle_details)
            )
            binding.vahanHypothecationAddition.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_HYPOTHECATION_ADDITION,
                context.getString(R.string.vahan_hypothecation_addition)
            )
            binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_HYPOTHECATION_ADDITION,
                context.getString(R.string.vahan_hypothecation_addition)
            )

            binding.vahanHypothecationAddDetails.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_HYPOTHECATION_ADD_DETAILS,
                context.getString(R.string.vahan_hypothecation_add_details)
            )
            binding.vahanType.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TYPE,
                context.getString(R.string.vahan_type)
            )
            binding.vahanFinancerName.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCER_NAME,
                context.getString(R.string.vahan_financer_name)
            )
            binding.financerNameTv.hint = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCER_NAME,
                context.getString(R.string.vahan_financer_name)
            )
            binding.vahanFinancerBranch.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCER_BRANCH,
                context.getString(R.string.vahan_financer_branch)
            )
            binding.financerBranchTv.hint = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCER_BRANCH,
                context.getString(R.string.vahan_financer_branch)
            )
            binding.vahanFinancerAdd.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCER_ADD,
                context.getString(R.string.vahan_financer_add)
            )
            binding.houseNoAndStreetName.text = langSession.getPrefsData(
                LanguageConstants.HOUSE_NO_AND_STREET_NAME,
                context.getString(R.string.house_no_and_street_name)
            )
            binding.houseNo.hint = langSession.getPrefsData(
                LanguageConstants.enter_the_house_no,
                context.getString(R.string.enter_the_house_no)
            )
            binding.villageTownCity.text = langSession.getPrefsData(
                LanguageConstants.VILLAGE_TOWN_CITY,
                context.getString(R.string.village_town_city)
            )
            binding.villageTown.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_THE_VILLAGE_TOWN_CITY,
                context.getString(R.string.enter_the_village_town_city)
            )
            binding.landmarkPoliceStation.text = langSession.getPrefsData(
                LanguageConstants.LANDMARK_POLICE_STATION,
                context.getString(R.string.landmark_police_station)
            )
            binding.landMark.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_THE_LANDMARK_POLICE_STATION,
                context.getString(R.string.enter_the_landmark_police_station)
            )
            binding.state.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_STATE,
                context.getString(R.string.state)
            )
            binding.district.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_DISTRICT,
                context.getString(R.string.district)
            )
            binding.pincode.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_PINCODE,
                context.getString(R.string.pincode)
            )
            binding.currentPincode.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_THE_PINCODE,
                context.getString(R.string.enter_the_pincode)
            )
            binding.vahanFinanceFromDate.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCE_FROM_DATE,
                context.getString(R.string.vahan_finance_from_date)
            )
            binding.financeFromDateTv.hint = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCE_FROM_DATE,
                context.getString(R.string.vahan_finance_from_date)
            )
            binding.btnSubmit.text = langSession.getPrefsData(
                LanguageConstants.SUBMIT_REQUEST,
                context.getString(R.string.submit_request)
            )

            binding.rcInd.vehicledetails.text =
                langSession.getPrefsData(LanguageConstants.VAHAN_DETAILS, "Vehicle Details")
            binding.rcInd.feeDetails.text =
                langSession.getPrefsData(LanguageConstants.FEE_DETAILS, "Fee Details")
            binding.rcInd.dms.text =
                langSession.getPrefsData(LanguageConstants.DMS_UPLOAD, "DMS (Upload Docs)")

            binding.rcInd.slotbooking.text =
                langSession.getPrefsData(LanguageConstants.APPOINMENT, "Appointment Booking")

        }

        fun hypothentication_continuation_activity(
            context: Context,
            binding: VahanHypothecationContinuationBinding
        ) {

            var langSession = LanguageKeySession(context)

            binding.vehicleNumberTv.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_NO_DLYYXX0000,
                context.getString(R.string.vehicle_no_dlyyxx0000)
            )
            binding.vehicleView.text = langSession.getPrefsData(
                LanguageConstants.VIEW_VEHICLE_DETAILS,
                context.getString(R.string.view_vehicle_details)
            )
            binding.vahanHypothecationContinuation.text = langSession.getPrefsData(
                LanguageConstants.HYPOTHECATION_CONTINUATION,
                context.getString(R.string.vahan_hypothecation_continuation)
            )

            binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                LanguageConstants.HYPOTHECATION_CONTINUATION,
                context.getString(R.string.vahan_hypothecation_continuation)
            )

            binding.headerTitleHypoDetails.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_HYPOTHECATION_DETAILS,
                context.getString(R.string.vahan_hypothecation_details)
            )
            binding.vahanType.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TYPE,
                context.getString(R.string.vahan_type)
            )
            binding.vahanFinancerName.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCER_NAME,
                context.getString(R.string.vahan_financer_name)
            )
            binding.vahanFinancerBranch.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCER_BRANCH,
                context.getString(R.string.vahan_financer_branch)
            )
            binding.vahanFinancerAdd.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCER_ADD,
                context.getString(R.string.vahan_financer_add)
            )
            binding.vahanFinanceFromDate.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCE_FROM_DATE,
                context.getString(R.string.vahan_finance_from_date)
            )
            binding.headerTitleHypoTermination.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_HYPOTHECATION_CONTINUATION_DETAILS,
                context.getString(R.string.vahan_hypothecation_continuation_details)
            )
            binding.vahanTerminationBankName.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TERMINATION_BANK_NAME,
                context.getString(R.string.vahan_termination_bank_name)
            )
            binding.vahanTermBranchName.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TERM_BRANCH_NAME,
                context.getString(R.string.vahan_term_branch_name)
            )
            binding.vahanTermBranchAdd.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TERM_BRANCH_ADD,
                context.getString(R.string.vahan_term_branch_add)
            )
            binding.vahanTermNocDate.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TERM_NOC_DATE,
                context.getString(R.string.vahan_term_noc_date)
            )
            binding.btnSubmit.text = langSession.getPrefsData(
                LanguageConstants.SUBMIT_REQUEST,
                context.getString(R.string.submit_request)
            )

            binding.rcInd.vehicledetails.text =
                langSession.getPrefsData(LanguageConstants.VAHAN_DETAILS, "Vehicle Details")
            binding.rcInd.feeDetails.text =
                langSession.getPrefsData(LanguageConstants.FEE_DETAILS, "Fee Details")
            binding.rcInd.dms.text =
                langSession.getPrefsData(LanguageConstants.DMS_UPLOAD, "DMS (Upload Docs)")

            binding.rcInd.slotbooking.text =
                langSession.getPrefsData(LanguageConstants.APPOINMENT, "Appointment Booking")


        }

        fun hypothentication_termination_activity(
            context: Context,
            binding: VahanHypothecationTerminationBinding
        ) {

            var langSession = LanguageKeySession(context)

            binding.vehicleNumberTv.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_NO_DLYYXX0000,
                context.getString(R.string.vehicle_no_dlyyxx0000)
            )
            binding.vehicleView.text = langSession.getPrefsData(
                LanguageConstants.VIEW_VEHICLE_DETAILS,
                context.getString(R.string.view_vehicle_details)
            )
            binding.vahanHypothecationTermination.text = langSession.getPrefsData(
                LanguageConstants.HYPOTHECATION_TERMINATION,
                context.getString(R.string.vahan_hypothecation_termination)
            )
            binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                LanguageConstants.HYPOTHECATION_TERMINATION,
                context.getString(R.string.vahan_hypothecation_termination)
            )

            binding.headerTitleHypoDetails.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_HYPOTHECATION_DETAILS,
                context.getString(R.string.vahan_hypothecation_details)
            )
            binding.vahanType.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TYPE,
                context.getString(R.string.vahan_type)
            )
            binding.vahanFinancerName.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCER_NAME,
                context.getString(R.string.vahan_financer_name)
            )
            binding.vahanFinancerBranch.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCER_BRANCH,
                context.getString(R.string.vahan_financer_branch)
            )
            binding.vahanFinancerAdd.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCER_ADD,
                context.getString(R.string.vahan_financer_add)
            )
            binding.vahanFinanceFromDate.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCE_FROM_DATE,
                context.getString(R.string.vahan_finance_from_date)
            )
            binding.headerTitleHypoTermination.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_HYPOTHECATION_TERMINATION_DETAILS,
                context.getString(R.string.vahan_hypothecation_termination_details)
            )
            binding.vahanTerminationBankName.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TERMINATION_BANK_NAME,
                context.getString(R.string.vahan_termination_bank_name)
            )
            binding.vahanTermBranchName.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TERM_BRANCH_NAME,
                context.getString(R.string.vahan_term_branch_name)
            )
            binding.vahanTermNocDate.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TERM_NOC_DATE,
                context.getString(R.string.vahan_term_noc_date)
            )
            binding.btnSubmit.text = langSession.getPrefsData(
                LanguageConstants.SUBMIT_REQUEST,
                context.getString(R.string.submit_request)
            )


            binding.rcInd.vehicledetails.text =
                langSession.getPrefsData(LanguageConstants.VAHAN_DETAILS, "Vehicle Details")
            binding.rcInd.feeDetails.text =
                langSession.getPrefsData(LanguageConstants.FEE_DETAILS, "Fee Details")
            binding.rcInd.dms.text =
                langSession.getPrefsData(LanguageConstants.DMS_UPLOAD, "DMS (Upload Docs)")

            binding.rcInd.slotbooking.text =
                langSession.getPrefsData(LanguageConstants.APPOINMENT, "Appointment Booking")


        }


        fun vahan_duplicate_rc_activity(context: Context, binding: VahanDuplicateRcBinding) {
            var langSession = LanguageKeySession(context)

            binding.vehicleNumberTv.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_NO_DLYYXX0000,
                context.getString(R.string.vehicle_no_dlyyxx0000)
            )
            binding.vehicleView.text = langSession.getPrefsData(
                LanguageConstants.VIEW_VEHICLE_DETAILS,
                context.getString(R.string.view_vehicle_details)
            )
            binding.vahanDuplicateRc.text = langSession.getPrefsData(
                LanguageConstants.ISSUE_OF_DUPLICATE_RC,
                context.getString(R.string.vahan_duplicate_rc)
            )
            binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                LanguageConstants.ISSUE_OF_DUPLICATE_RC,
                context.getString(R.string.vahan_duplicate_rc)
            )
            binding.vahanDetailsDuplicateRc.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_DETAILS_DUPLICATE_RC,
                context.getString(R.string.vahan_details_duplicate_rc)
            )
            binding.vahanReason.text =
                langSession.getPrefsData(LanguageConstants.LABEL_DL_SERV_REASON, "")
            binding.vahanRemark.text = langSession.getPrefsData(
                LanguageConstants.lbl_Remarks,
                context.getString(R.string.vahan_remark)
            )
            binding.remarkTv.hint = langSession.getPrefsData(
                LanguageConstants.lbl_Remarks,
                context.getString(R.string.vahan_remark)
            )
            binding.vahanReportNo.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_REPORT_NO,
                context.getString(R.string.vahan_report_no)
            )
            binding.firNoTv.hint = langSession.getPrefsData(
                LanguageConstants.VAHAN_REPORT_NO,
                context.getString(R.string.vahan_report_no)
            )
            binding.vahanFirDate.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FIR_DATE,
                context.getString(R.string.vahan_fir_date)
            )
            binding.firDateTv.hint = langSession.getPrefsData(
                LanguageConstants.VAHAN_FIR_DATE,
                context.getString(R.string.vahan_fir_date)
            )
            binding.vahanPoliceStation.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_POLICE_STATION,
                context.getString(R.string.vahan_police_station)
            )
            binding.policeStationTv.hint = langSession.getPrefsData(
                LanguageConstants.VAHAN_POLICE_STATION,
                context.getString(R.string.vahan_police_station)
            )
            binding.btnSubmit.text = langSession.getPrefsData(
                LanguageConstants.SUBMIT_REQUEST,
                context.getString(R.string.submit_request)
            )

            binding.rcInd.vehicledetails.text =
                langSession.getPrefsData(LanguageConstants.VAHAN_DETAILS, "Vehicle Details")
            binding.rcInd.feeDetails.text =
                langSession.getPrefsData(LanguageConstants.FEE_DETAILS, "Fee Details")
            binding.rcInd.dms.text =
                langSession.getPrefsData(LanguageConstants.DMS_UPLOAD, "DMS (Upload Docs)")

            binding.rcInd.slotbooking.text =
                langSession.getPrefsData(LanguageConstants.APPOINMENT, "Appointment Booking")

        }

        fun vahan_noc_activity(context: Context, binding: VahanNocBinding) {
            var langSession = LanguageKeySession(context)
            binding.vehicleNumberTv.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_NO_DLYYXX0000,
                context.getString(R.string.vehicle_no_dlyyxx0000)
            )
            binding.vehicleView.text = langSession.getPrefsData(
                LanguageConstants.VIEW_VEHICLE_DETAILS,
                context.getString(R.string.view_vehicle_details)
            )
            binding.vahanNoc.text = langSession.getPrefsData(
                LanguageConstants.NO_OBJECTION_CERTIFICATE_NOC,
                context.getString(R.string.vahan_noc)
            )
            binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                LanguageConstants.NO_OBJECTION_CERTIFICATE_NOC,
                context.getString(R.string.vahan_noc)
            )

            binding.hypothecationOption.text = langSession.getPrefsData(
                LanguageConstants.HYPOTHECATION_OPTION,
                context.getString(R.string.hypothecation_option)
            )
            binding.continuationOfHypoRb.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_CONTINUATION_OF_HYPOTHECATION,
                context.getString(R.string.vahan_continuation_of_hypothecation)
            )
            binding.terminationOfHypoRb.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TERMINATION_OF_HYPOTHECATION,
                context.getString(R.string.vahan_termination_of_hypothecation)
            )
            binding.vahanReasonForTakingNoc.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_REASON_FOR_TAKING_NOC,
                context.getString(R.string.vahan_reason_for_taking_noc)
            )
            binding.vahanStateTo.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_STATE_TO,
                context.getString(R.string.vahan_state_to)
            )
            binding.vahanAuthorityTo.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_AUTHORITY_TO,
                context.getString(R.string.vahan_authority_to)
            )
            binding.ncrbClearanceNo.text = langSession.getPrefsData(
                LanguageConstants.NCRB_CLEARANCE_NO,
                context.getString(R.string.ncrb_clearance_no)
            )
            binding.ncrbNo.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_THE_NCRB_CLEARANCE_NO,
                context.getString(R.string.enter_the_ncrb_clearance_no)
            )
            binding.transfreeTitle.text = langSession.getPrefsData(
                LanguageConstants.TRANSFEREE_NAME,
                context.getString(R.string.transferee_name)
            )
            binding.transfreeName.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_THE_TRANSFEREE_NAME,
                context.getString(R.string.enter_the_transferee_name)
            )
            binding.headerTitleHypoDetails.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_HYPOTHECATION_DETAILS,
                context.getString(R.string.vahan_hypothecation_details)
            )
            binding.vahanFinancerName.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCER_NAME,
                context.getString(R.string.vahan_financer_name)
            )
            binding.vahanFinancerBranch.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCER_BRANCH,
                context.getString(R.string.vahan_financer_branch)
            )
            binding.vahanFinancerAdd.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCER_ADD,
                context.getString(R.string.vahan_financer_add)
            )
            binding.vahanFinanceFromDate.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCE_FROM_DATE,
                context.getString(R.string.vahan_finance_from_date)
            )
            binding.financeUptoDate2.text = langSession.getPrefsData(
                LanguageConstants.FINANCE_UPTO_DATE,
                context.getString(R.string.finance_upto_date)
            )
            binding.financeUptoDate.text = langSession.getPrefsData(
                LanguageConstants.SELECT_DATE,
                context.getString(R.string.select_date)
            )
            binding.headerTitleHypoTermination.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_HYPOTHECATION_TERMINATION_DETAILS,
                context.getString(R.string.vahan_hypothecation_termination_details)
            )
            binding.vahanTerminationBankName.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TERMINATION_BANK_NAME,
                context.getString(R.string.vahan_termination_bank_name)
            )
            binding.vahanTermBranchName.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TERM_BRANCH_NAME,
                context.getString(R.string.vahan_term_branch_name)
            )
            binding.vahanTermBranchAdd.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TERM_BRANCH_ADD,
                context.getString(R.string.vahan_term_branch_add)
            )
            binding.vahanTermNocDate.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TERM_NOC_DATE,
                context.getString(R.string.vahan_term_noc_date)
            )
            binding.btnSubmit.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )

            binding.rcInd.vehicledetails.text =
                langSession.getPrefsData(LanguageConstants.VAHAN_DETAILS, "Vehicle Details")
            binding.rcInd.feeDetails.text =
                langSession.getPrefsData(LanguageConstants.FEE_DETAILS, "Fee Details")
            binding.rcInd.dms.text =
                langSession.getPrefsData(LanguageConstants.DMS_UPLOAD, "DMS (Upload Docs)")

            binding.rcInd.slotbooking.text =
                langSession.getPrefsData(LanguageConstants.APPOINMENT, "Appointment Booking")

        }

        fun enter_one_time_password_pin(context: Context, binding: MvvmForgetPinBinding) {
            var langSession = LanguageKeySession(context)

            binding.tvForgot.text = langSession.getPrefsData(
                LanguageConstants.TITLE_SECURITY_MPIN,
                context.getString(R.string.sec_pin)
            )

            binding.tvSecurityMpin.text = langSession.getPrefsData(
                LanguageConstants.TITLE_SECURITY_MPIN,
                context.getString(R.string.sec_pin)
            )

            binding.tvVerifyOtp.text = langSession.getPrefsData(
                LanguageConstants.LABEL_VERIFY_OTP,
                context.getString(R.string.verify_otp)
            )

            binding.enterOtp.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_ENTER_OTP,
                context.getString(R.string.enter_otp)
            )

            binding.tvWaitOtp.text = langSession.getPrefsData(
                LanguageConstants.LABEL_WAIT_OTP,
                context.getString(R.string.wait_for_otp)
            )

            binding.tvRefreshClose.text = langSession.getPrefsData(
                LanguageConstants.LABEL_REFRESH_CLOSE,
                context.getString(R.string.ref_close)
            )

            binding.tvVerify.text = langSession.getPrefsData(
                LanguageConstants.BUTTON_VERIFY,
                context.getString(R.string.verify)
            )

            binding.tvGetOtp.text = langSession.getPrefsData(
                LanguageConstants.LABEL_GET_OTP,
                context.getString(R.string.did_not_get_otp)
            )

            binding.resendOtp.text = langSession.getPrefsData(
                LanguageConstants.LABEL_RESEND_OTP,
                context.getString(R.string.resend_otp)
            )

            /*binding.btnContinue.text = langSession.getPrefsData(
               LanguageConstants.VAHAN_BTN_SUBMIT, context.getString(R.string.submit)
           )*/

        }


        fun verifyDeletOtp(context: Context, binding: MvvmForgetPinBinding) {
            var langSession = LanguageKeySession(context)
            binding.tvSecurityMpin.text = langSession.getPrefsData(
                LanguageConstants.BUTTON_VERIFY,
                context.getString(R.string.verify)
            )
            binding.tvForgot.text = langSession.getPrefsData(
                LanguageConstants.TITLE_SECURITY_MPIN,
                context.getString(R.string.sec_pin)
            )


            binding.tvVerifyOtp.text = langSession.getPrefsData(
                LanguageConstants.LABEL_VERIFY_OTP,
                context.getString(R.string.verify_otp)
            )

            binding.enterOtp.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_ENTER_OTP,
                context.getString(R.string.enter_otp)
            )

            binding.tvWaitOtp.text = langSession.getPrefsData(
                LanguageConstants.LABEL_WAIT_OTP,
                context.getString(R.string.wait_for_otp)
            )

            binding.tvRefreshClose.text = langSession.getPrefsData(
                LanguageConstants.LABEL_REFRESH_CLOSE,
                context.getString(R.string.ref_close)
            )

            binding.tvVerify.text = langSession.getPrefsData(
                LanguageConstants.BUTTON_VERIFY,
                context.getString(R.string.verify)
            )

            binding.tvGetOtp.text = langSession.getPrefsData(
                LanguageConstants.LABEL_GET_OTP,
                context.getString(R.string.did_not_get_otp)
            )

            binding.resendOtp.text = langSession.getPrefsData(
                LanguageConstants.LABEL_RESEND_OTP,
                context.getString(R.string.resend_otp)
            )

            binding.tvVerify.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT, context.getString(R.string.submit)
            )

        }


        fun otp_verification_login_screen(
            context: Context,
            binding: ActivityVerifyMobileNumberUserRegisterBinding
        ) {
            var langSession = LanguageKeySession(context)

            binding.tvVerify.text = langSession.getPrefsData(
                LanguageConstants.BUTTON_VERIFY,
                context.getString(R.string.verify)
            )

            binding.tvMobileNo.text = langSession.getPrefsData(
                LanguageConstants.EDIT_MOBILE_NO,
                context.getString(R.string.mobile_no)
            )

            binding.tvSendOtp.text = langSession.getPrefsData(
                LanguageConstants.EDIT_MOBILE_NO,
                context.getString(R.string.otp_sent)
            )


            binding.enterOtp.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_MOBILE_NO,
                context.getString(R.string.otp_sent)
            )

            binding.tvWaitOtp.text = langSession.getPrefsData(
                LanguageConstants.LABEL_WAIT_OTP,
                context.getString(R.string.wait_for_otp)
            )

            binding.tvRefreshClose.text = langSession.getPrefsData(
                LanguageConstants.LABEL_REFRESH_CLOSE,
                context.getString(R.string.ref_close)
            )

            binding.tvVerify.text = langSession.getPrefsData(
                LanguageConstants.LABEL_GET_OTP,
                context.getString(R.string.verify)
            )

            binding.tvGetOtp.text = langSession.getPrefsData(
                LanguageConstants.LABEL_GET_OTP,
                context.getString(R.string.did_not_get_otp)
            )

            binding.resendOtp.text = langSession.getPrefsData(
                LanguageConstants.LABEL_RESEND_OTP,
                context.getString(R.string.resend_otp)
            )

            binding.btnVerify.text = langSession.getPrefsData(
                LanguageConstants.BUTTON_VERIFY,
                context.getString(R.string.verify)
            )

        }

        fun verify_mobile_number_user_resgister(
            context: Context,
            binding: ActivityVerifyMobileNumberUserRegisterBinding
        ) {
            var langSession = LanguageKeySession(context)

            binding.tvVerify.text = langSession.getPrefsData(
                LanguageConstants.BUTTON_VERIFY,
                context.getString(R.string.verify)
            )

            binding.tvMobileNo.text = langSession.getPrefsData(
                LanguageConstants.EDIT_MOBILE_NO,
                context.getString(R.string.mobile_no)
            )

            binding.tvSendOtp.text = langSession.getPrefsData(
                LanguageConstants.label_otp_sent_to_mobile,
                context.getString(R.string.otp_sent)
            )
            binding.enterOtp.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_ENTER_OTP,
                context.getString(R.string.otp_sent)
            )

            binding.tvWaitOtp.text = langSession.getPrefsData(
                LanguageConstants.LABEL_WAIT_OTP,
                context.getString(R.string.wait_for_otp)
            )

            binding.tvRefreshClose.text = langSession.getPrefsData(
                LanguageConstants.LABEL_REFRESH_CLOSE,
                context.getString(R.string.ref_close)
            )


            binding.tvGetOtp.text = langSession.getPrefsData(
                LanguageConstants.LABEL_GET_OTP,
                context.getString(R.string.did_not_get_otp)
            )

            binding.resendOtp.text = langSession.getPrefsData(
                LanguageConstants.LABEL_RESEND_OTP,
                context.getString(R.string.resend_otp)
            )

            binding.btnVerify.text = langSession.getPrefsData(
                LanguageConstants.BUTTON_VERIFY,
                context.getString(R.string.verify)
            )
        }


        fun dl_dashboard_new(context: Context, binding: ActivityDlDashboardNewBinding) {

            var langSession = LanguageKeySession(context)

            binding.tvVirtDlCert.text = langSession.getPrefsData(
                LanguageConstants.v_d_l_c,
                context.getString(R.string.v_d_l_c)
            )

            binding.dashBoard.text = langSession.getPrefsData(
                LanguageConstants.LABEL_SEARCH,
                context.getString(R.string.search)
            )

            binding.logoRcDash.text = langSession.getPrefsData(
                LanguageConstants.rc_dashboard,
                "RC Dashboard"
            )

            binding.logoDlDash.text = langSession.getPrefsData(
                LanguageConstants.dl_dashboard,
                "DL Dashboard"
            )

            binding.dlNumber.text = langSession.getPrefsData(
                LanguageConstants.dl_number,
                "DL Number"
            )

            binding.etSearchDl.hint = langSession.getPrefsData(
                LanguageConstants.label_challan_enter_dl_no,
                "Enter Driving Licence No"
            )

            binding.dob.text = langSession.getPrefsData(
                LanguageConstants.LBL_DOB,
                "Date of Birth"
            )

            binding.search.text = langSession.getPrefsData(
                LanguageConstants.LABEL_SEARCH,
                "Search"
            )

            binding.holderName.text = langSession.getPrefsData(
                LanguageConstants.holder_name,
                context.getString(R.string.owner_name_for_dl)
            )

            binding.vehicleClassTitle.text = langSession.getPrefsData(
                LanguageConstants.vehicle_class,
                context.getString(R.string.vehicle_class)
            )

            binding.issueDateTxt.text = langSession.getPrefsData(
                LanguageConstants.issue_date,
                context.getString(R.string.issue_date)
            )

            binding.makerTitle.text = langSession.getPrefsData(
                LanguageConstants.makerTitle,
                context.getString(R.string.valid_upto_v3)
            )

            binding.registrationDtTitle.text = langSession.getPrefsData(
                LanguageConstants.registeringAuthTitle,
                context.getString(R.string.registering_auth_l)
            )

            binding.registeringAuthTitle.text = langSession.getPrefsData(
                LanguageConstants.registeringAuthTitle,
                context.getString(R.string.rto_code_l)
            )

            binding.tapToCheck.text = langSession.getPrefsData(
                LanguageConstants.registeringAuthTitle,
                context.getString(R.string.driving_licence_tap_text)
            )

            binding.addToDash.text = langSession.getPrefsData(
                LanguageConstants.add_to_dash,
                context.getString(R.string.add_to_dl)
            )

            binding.btnViewChallan.text = langSession.getPrefsData(
                LanguageConstants.label_view_challan,
                context.getString(R.string.view_challan)
            )

            binding.trValidUpto.text = langSession.getPrefsData(
                LanguageConstants.tr_valid,
                context.getString(R.string.view_challan)
            )

            binding.tvNotVirtDl.text = langSession.getPrefsData(
                LanguageConstants.not_create_v_dl,
                context.getString(R.string.v_r_d_not)
            )

            binding.txtCreateDl.text = langSession.getPrefsData(
                LanguageConstants.not_create_v_dl,
                context.getString(R.string.v_dl11)
            )

            binding.recentSearch.text = langSession.getPrefsData(
                LanguageConstants.recent_search,
                context.getString(R.string.recent_search)
            )

            binding.txtClearDl.text = langSession.getPrefsData(
                LanguageConstants.clear_all,
                context.getString(R.string.clear_all)
            )

        }

        fun dl_virtual_alert_screen(context: Context, binding: DlVirtualscreenBinding) {

            var langSession = LanguageKeySession(context)

            binding.vahanServiceLable.text = langSession.getPrefsData(
                LanguageConstants.v_d_l_c,
                context.getString(R.string.dr_lic_alert)
            )

            binding.dlTextTitlle.text = langSession.getPrefsData(
                LanguageConstants.virtual_dl,
                context.getString(R.string.virtual_dl)
            )

            binding.stateCodeBadge.text = langSession.getPrefsData(
                LanguageConstants.LABEL_CHALLAN_STATE,
                context.getString(R.string.state)
            )

            binding.lastUpdateBadge.text = langSession.getPrefsData(
                LanguageConstants.last_update,
                context.getString(R.string.last_update)
            )

            binding.driverNameTxt.text = langSession.getPrefsData(
                LanguageConstants.label_challan_owner_name,
                context.getString(R.string.owner_name)
            )

            binding.relationNameBadge.text = langSession.getPrefsData(
                LanguageConstants.LABEL_SDF,
                context.getString(R.string.relation)
            )

            binding.presentAddressBadge.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_PRESENT_ADDR,
                context.getString(R.string.present_address)
            )

            binding.permanentAddressBadge.text = langSession.getPrefsData(
                LanguageConstants.permanent_address,
                context.getString(R.string.permanent_address)
            )

            binding.issueDateBadge.text = langSession.getPrefsData(
                LanguageConstants.issue_date,
                context.getString(R.string.issue_date)
            )

            binding.dlNo.text = langSession.getPrefsData(
                LanguageConstants.dl_number,
                context.getString(R.string.dl_no)
            )

            binding.validTillBadge.text = langSession.getPrefsData(
                LanguageConstants.valid_till,
                context.getString(R.string.valid_till)
            )

            binding.textValidTransportLicence.text = langSession.getPrefsData(
                LanguageConstants.valid_till_trans,
                context.getString(R.string.transport_validity_)
            )

            binding.dobBadge.text = langSession.getPrefsData(
                LanguageConstants.LBL_DOB,
                context.getString(R.string.dob)
            )

            binding.bloodBadge.text = langSession.getPrefsData(
                LanguageConstants.BLOOD_GROUP,
                context.getString(R.string.blood_group)
            )

            binding.rtoBadge.text = langSession.getPrefsData(
                LanguageConstants.registering_auth_title,
                context.getString(R.string.rto_code_l)
            )

            binding.vehicleClassBadge.text = langSession.getPrefsData(
                LanguageConstants.vehicle_class,
                context.getString(R.string.vehicle_class)
            )

            binding.rtoNameBadge.text = langSession.getPrefsData(
                LanguageConstants.registeringAuthTitle,
                context.getString(R.string.registering_auth_l)
            )

            binding.impoundStatusVehicleTextView.text = langSession.getPrefsData(
                LanguageConstants.tap_to_check,
                context.getString(R.string.driving_licence_tap_text)
            )

            binding.vehicleImpoundTextView.text = langSession.getPrefsData(
                LanguageConstants.driving_licence_impound,
                context.getString(R.string.driving_licence_impound)
            )

            binding.recentChallanDetailsTitle.text = langSession.getPrefsData(
                LanguageConstants.recent_challan,
                context.getString(R.string.recent_challan_details)
            )

            binding.noRecentChallan.text = langSession.getPrefsData(
                LanguageConstants.LABEL_NO_CHALLAN_FOUND,
                context.getString(R.string.no_challan_found)
            )

            binding.tvDlNote.text = langSession.getPrefsData(
                LanguageConstants.LABEL_NO_CHALLAN_FOUND,
                context.getString(R.string.dl_note)
            )

            binding.tapNotify.text = langSession.getPrefsData(
                LanguageConstants.tap_notify,
                context.getString(R.string.tap_notify)
            )

            binding.driverDetailsTitle.text = langSession.getPrefsData(
                LanguageConstants.holder_name,
                "DL Number Holder Name"
            )

        }

        fun dl_virtual_rc_screen(context: Context, binding: ActivityDLVirtualRcScreenBinding) {
            var langSession = LanguageKeySession(context)

            binding.vahanServiceLable.text = langSession.getPrefsData(
                LanguageConstants.LABEL_VIRTUAL_DL,
                context.getString(R.string.virtual_dl)
            )

            binding.stateCodeBadge.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_STATE,
                context.getString(R.string.state)
            )

            binding.lastUpdateTxt.text = langSession.getPrefsData(
                LanguageConstants.last_update,
                context.getString(R.string.last_update)
            )

            binding.driverDetailsTitle.text = langSession.getPrefsData(
                LanguageConstants.holder_name,
                context.getString(R.string.driver_details_)
            )

            binding.driverNameTxt.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_OWNER_NAME,
                context.getString(R.string.owner_name)
            )

            binding.relationNameBadge.text = langSession.getPrefsData(
                LanguageConstants.LABEL_SDF,
                context.getString(R.string.relation)
            )

            binding.presentAddressBadge.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_PRESENT_ADDR,
                context.getString(R.string.present_address)
            )

            binding.permanentAddressBadge.text = langSession.getPrefsData(
                LanguageConstants.PERMANENT_ADD_DETAILS,
                context.getString(R.string.permanent_address)
            )

            binding.issueDateBadge.text = langSession.getPrefsData(
                LanguageConstants.issue_date,
                context.getString(R.string.issue_date)
            )

            binding.validTillBadge.text = langSession.getPrefsData(
                LanguageConstants.makerTitle,
                context.getString(R.string.valid_upto_v3_)
            )

            binding.textValidTransportLicence.text = langSession.getPrefsData(
                LanguageConstants.makerTitle_t,
                context.getString(R.string.transport_validity)
            )

            binding.dobBadge.text = langSession.getPrefsData(
                LanguageConstants.LBL_DOB,
                context.getString(R.string.dob)
            )

            binding.bloodBadge.text = langSession.getPrefsData(
                LanguageConstants.BLOOD_GROUP,
                context.getString(R.string.blood_group)
            )

            binding.vehicleClassBadge.text = langSession.getPrefsData(
                LanguageConstants.vehicle_class,
                context.getString(R.string.vehicle_class)
            )

            binding.rtoBadge.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_RTO,
                context.getString(R.string.rto)
            )

            binding.rtoNameBadge.text = langSession.getPrefsData(
                LanguageConstants.registeringAuthTitle,
                context.getString(R.string.registering_auth_l)
            )

            binding.impoundStatusVehicleTextView.text = langSession.getPrefsData(
                LanguageConstants.tap_to_check,
                context.getString(R.string.driving_licence_tap_text)
            )

            binding.vehicleImpoundTextView.text = langSession.getPrefsData(
                LanguageConstants.driving_licence_impound,
                context.getString(R.string.driving_licence_impound)
            )

            binding.vehicleImpoundTextView.text = langSession.getPrefsData(
                LanguageConstants.driving_licence_impound,
                context.getString(R.string.driving_licence_impound)
            )

            binding.recentChallanDetailsTitle.text = langSession.getPrefsData(
                LanguageConstants.recent_challan,
                context.getString(R.string.recent_challan_details)
            )

            /*
                        binding.noRecentChallan.text = langSession.getPrefsData(
                            LanguageConstants.LABEL_NO_CHALLAN_FOUND,
                            context.getString(R.string.no_challan_found)
                        )
            */

            binding.tvDlNote.text = langSession.getPrefsData(
                LanguageConstants.NOTE_DL,
                context.getString(R.string.dl_note)
            )


            binding.moblienumber.text = langSession.getPrefsData(
                LanguageConstants.Mobile_No, "Mobile No."
            )

        }

        fun new_dl_search(context: Context, binding: ActivityNewDlSearchBinding) {
            var langSession = LanguageKeySession(context)

            binding.vahanServiceLable.text = langSession.getPrefsData(
                LanguageConstants.create_a_virtual_dl,
                context.getString(R.string.create_a_virtual_dl)
            )

            binding.tvDlNo.text = langSession.getPrefsData(
                LanguageConstants.dl_number,
                context.getString(R.string.dl_no)
            )

            binding.etSearchDl.hint = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_ENTER_DL,
                context.getString(R.string.other_driving_license)
            )

            binding.tvDob.text = langSession.getPrefsData(
                LanguageConstants.LBL_DOB,
                context.getString(R.string.date_of_birth)
            )

            binding.tvAddDl.text = langSession.getPrefsData(
                LanguageConstants.addMyDl,
                "Add My Driving Licence"
            )

            binding.tvMyVehicleList.text = langSession.getPrefsData(
                LanguageConstants.My_Virtual_DL,
                context.getString(R.string.my_virtual_dl)
            )

            binding.tvVehicleNo.text = langSession.getPrefsData(
                LanguageConstants.dl_number,
                context.getString(R.string.dl_no)
            )

            binding.viewdetails.text = langSession.getPrefsData(
                LanguageConstants.view_virtual_dl,
                context.getString(R.string.view_virtual_dl)
            )

            binding.tvAlertList.text = langSession.getPrefsData(
                LanguageConstants.view_alert,
                context.getString(R.string.alert)
            )

            binding.viewdetails.text = langSession.getPrefsData(
                LanguageConstants.MY_VIRTUAL_VIEW_DL,
                context.getString(R.string.view_virtual_dl)
            )


        }

        fun search_dl(context: Context, binding: ActivitySearchDlBinding) {
            var langSession = LanguageKeySession(context)

            if (langSession.getPrefsData(
                    LanguageConstants.dl_search_txt,
                    context.getString(R.string.dl_search_txt)
                ).equals("driving Licence Search", true)
            ) {
                binding.vahanServiceLable.text = "Driving Licence Search"
            } else {
                binding.vahanServiceLable.text = langSession.getPrefsData(
                    LanguageConstants.dl_search_txt,
                    context.getString(R.string.dl_search_txt)
                )
            }
            binding.tvDrivLicHolName.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_HOLDER_NAME,
                context.getString(R.string.owner_name_for_dl)
            )

            binding.vehicleClassTitle.text = langSession.getPrefsData(
                LanguageConstants.vehicle_class,
                context.getString(R.string.vehicle_class)
            )

            binding.vehclasstv.text = langSession.getPrefsData(
                LanguageConstants.vehicle_class,
                context.getString(R.string.vehicle_class)
            )

            binding.tvIssueDate.text = langSession.getPrefsData(
                LanguageConstants.issue_date,
                context.getString(R.string.issue_date)
            )

            binding.makerTitle.text = langSession.getPrefsData(
                LanguageConstants.makerTitle,
                context.getString(R.string.valid_upto_v3)
            )

            binding.registeringAuthTitle.text = langSession.getPrefsData(
                LanguageConstants.registeringAuthTitle,
                context.getString(R.string.rto_code_l)
            )

            binding.registrationDtTitle.text = langSession.getPrefsData(
                LanguageConstants.registeringAuthTitle,
                context.getString(R.string.registering_auth_l)
            )

            binding.txtVehicleImpound.text = langSession.getPrefsData(
                LanguageConstants.vehicle_impound,
                context.getString(R.string.vehicle_impound)
            )

            binding.tvTapCheckDl.text = langSession.getPrefsData(
                LanguageConstants.tap_to_check,
                context.getString(R.string.driving_licence_tap_text)
            )

            binding.tvCreatVirtDl.text = langSession.getPrefsData(
                LanguageConstants.create_a_virtual_dl,
                context.getString(R.string.create_a_virtual_dl)
            )

            binding.tvViewChallan.text = langSession.getPrefsData(
                LanguageConstants.label_view_challan,
                context.getString(R.string.view_challan)
            )

            binding.transValidity.text = langSession.getPrefsData(
                LanguageConstants.valid_till_trans,
                context.getString(R.string.transportValidity)
            )


        }


        fun virtual_doc_screen(context: Context, binding: VirtualDocumentLayoutBinding) {

            var langSession = LanguageKeySession(context)
            binding.vRD.text = langSession.getPrefsData(
                LanguageConstants.v_dl_l,
                context.getString(R.string.v_r_d)
            )
            binding.head1.text = langSession.getPrefsData(
                LanguageConstants.indian_lic,
                context.getString(R.string.indian_lic)
            )

            binding.issueDate.text = langSession.getPrefsData(
                LanguageConstants.issue_date,
                context.getString(R.string.issue_date)
            )

            binding.ntLable.text = langSession.getPrefsData(
                LanguageConstants.validity_nt,
                context.getString(R.string.validity_nt)
            )

            binding.tvalidLable.text = langSession.getPrefsData(
                LanguageConstants.validity_nt,
                context.getString(R.string.validity)
            )

            binding.name.text = langSession.getPrefsData(
                LanguageConstants.LABEL_NAME,
                context.getString(R.string.name)
            )

            binding.sdf.text = langSession.getPrefsData(
                LanguageConstants.LABEL_SDF,
                context.getString(R.string.relation)
            )

            binding.address.text = langSession.getPrefsData(
                LanguageConstants.address,
                context.getString(R.string.address)
            )

            binding.dobText.text = langSession.getPrefsData(
                LanguageConstants.DATE_OF_BIRTH,
                context.getString(R.string.dob)
            )

            binding.dob.text = langSession.getPrefsData(
                LanguageConstants.DATE_OF_BIRTH,
                context.getString(R.string.dob)
            )

            binding.bg.text = langSession.getPrefsData(
                LanguageConstants.BLOOD_GROUP,
                context.getString(R.string.blood_group)
            )

            binding.bg.text = langSession.getPrefsData(
                LanguageConstants.Licensing_authority,
                context.getString(R.string.registering_auth_l)
            )

            binding.vehicleClass.text = langSession.getPrefsData(
                LanguageConstants.vehicle_class,
                context.getString(R.string.vehicle_class)
            )

            binding.issuedatetext.text = langSession.getPrefsData(
                LanguageConstants.issue_date,
                context.getString(R.string.issue_date)
            )

            binding.aadhaarNo.text = langSession.getPrefsData(
                LanguageConstants.aadhaarNo,
                context.getString(R.string.aadhaar_no)
            )

            binding.authoritySign.text = langSession.getPrefsData(
                LanguageConstants.authority_sign,
                context.getString(R.string.authority_sign)
            )

            binding.btnMyVehicle.text = langSession.getPrefsData(
                LanguageConstants.My_Virtual_RC,
                context.getString(R.string.My_Virtual_RC)
            )

            binding.btnOtheVehicle.text = langSession.getPrefsData(
                LanguageConstants.My_Virtual_DL,
                context.getString(R.string.My_Virtual_DL)
            )

            binding.sharedRc.text = langSession.getPrefsData(
                LanguageConstants.share,
                context.getString(R.string.menu_share)
            )
            binding.lableService.text = langSession.getPrefsData(
                LanguageConstants.LABEL_VIRTUAL_DOUMENTS,
                "Virtual Documents"
            )

            binding.sharedRcText.text = langSession.getPrefsData(
                LanguageConstants.LABEL_SHARED_RC, context.getString(R.string.shared_rc)
            )
            binding.recivedRcText.text = langSession.getPrefsData(
                LanguageConstants.LABEL_RECEIVED_RC, context.getString(R.string.received_rc)
            )
            binding.myRcTxt.text = langSession.getPrefsData(
                LanguageConstants.MY_RC, context.getString(R.string.my_rc)
            )

        }

        //informational Service --
        fun multiLanguageHome(context: Context, root: View) {

            try {
                var langSession = LanguageKeySession(context)

                var welcome = root.findViewById<View>(R.id.welcome) as TextView
                var trans_services = root.findViewById<View>(R.id.trans_services) as TextView
                var my_docs = root.findViewById<View>(R.id.my_docs) as TextView
                var cit_sen = root.findViewById<View>(R.id.cit_sen) as TextView
                var inf_Serv = root.findViewById<View>(R.id.inf_Serv) as TextView
                var txt_ts = root.findViewById<View>(R.id.txt_ts) as TextView
                var txt_md = root.findViewById<View>(R.id.txt_md) as TextView
                var txt_cs = root.findViewById<View>(R.id.txt_cs) as TextView
                var txt_is = root.findViewById<View>(R.id.txt_is) as TextView
                var virtual_rc_textview =
                    root.findViewById<View>(R.id.virtual_rc_textview) as TextView
                var nodocument = root.findViewById<View>(R.id.nodocument) as TextView
                var virtual_dl_textview =
                    root.findViewById<View>(R.id.virtual_dl_textview) as TextView
                var txt_process = root.findViewById<View>(R.id.txt_process) as TextView
                var home = root.findViewById<View>(R.id.home) as TextView
                var payment = root.findViewById<View>(R.id.payment) as TextView
                var documents = root.findViewById<View>(R.id.documents) as TextView
                var settings = root.findViewById<View>(R.id.settings) as TextView
                var my_virtual_rc = root.findViewById<View>(R.id.my_virtual_rc) as TextView
                var my_virtual_dl = root.findViewById<View>(R.id.my_virtual_dl) as TextView
                var alerts_title = root.findViewById<View>(R.id.alerts_title) as TextView

                var about_nexgen = root.findViewById<View>(R.id.about_nexgen) as TextView
                var txt_virtual_rc = root.findViewById<View>(R.id.txt_virtual_rc) as TextView
                var txt_virtual_dl = root.findViewById<View>(R.id.txt_virtual_dl) as TextView
                var txt_shared_rc = root.findViewById<View>(R.id.txt_shared_rc) as TextView
                var txt_rcv_rc = root.findViewById<View>(R.id.txt_rcv_rc) as TextView
                var txt_rc_search = root.findViewById<View>(R.id.txt_rc_search) as TextView
                var txt_dl_search = root.findViewById<View>(R.id.txt_dl_search) as TextView
                var txt_dup_rc = root.findViewById<View>(R.id.txt_dup_rc) as TextView
                var txt_ht = root.findViewById<View>(R.id.txt_ht) as TextView

                var txt_too = root.findViewById<View>(R.id.txt_too) as TextView
                var txt_rc_pert = root.findViewById<View>(R.id.txt_rc_pert) as TextView
                var txt_coa = root.findViewById<View>(R.id.txt_coa) as TextView
                var txt_hp_end = root.findViewById<View>(R.id.txt_hp_end) as TextView
                var txt_hc = root.findViewById<View>(R.id.txt_hc) as TextView
                var txt_noc = root.findViewById<View>(R.id.txt_noc) as TextView
                var about_licence = root.findViewById<View>(R.id.about_licence) as TextView
                var txt_renewal = root.findViewById<View>(R.id.txt_renewal) as TextView
                var txt_dup_dl = root.findViewById<View>(R.id.txt_dup_dl) as TextView
                var txt_coa_dl = root.findViewById<View>(R.id.txt_coa_dl) as TextView
                var txt_idp = root.findViewById<View>(R.id.txt_idp) as TextView
                var txt_dl_extract = root.findViewById<View>(R.id.txt_dl_extract) as TextView
                var txt_replace_dl = root.findViewById<View>(R.id.txt_replace_dl) as TextView

                var txt_renewal2 = root.findViewById<View>(R.id.txt_renewal2) as TextView
                var txt_dup_dl2 = root.findViewById<View>(R.id.txt_dup_dl2) as TextView
                var aod = root.findViewById<View>(R.id.aod) as TextView
                var txt_idp2 = root.findViewById<View>(R.id.txt_idp2) as TextView
                var txt_idp3 = root.findViewById<View>(R.id.txt_idp3) as TextView
                var txt_dl_extract2 = root.findViewById<View>(R.id.txt_dl_extract2) as TextView
                var txt_dl_extract3 = root.findViewById<View>(R.id.txt_dl_extract3) as TextView
                var txt_replace_dl2 = root.findViewById<View>(R.id.txt_replace_dl2) as TextView

                var about_na = root.findViewById<View>(R.id.about_na) as TextView
                var txt_notification = root.findViewById<View>(R.id.txt_notification) as TextView
                var txt_advisory = root.findViewById<View>(R.id.txt_advisory) as TextView
                var txt_draft_not = root.findViewById<View>(R.id.txt_draft_not) as TextView
                var view_more = root.findViewById<View>(R.id.view_more) as TextView
                var view_more2 = root.findViewById<View>(R.id.view_more_2) as TextView
                var all_forms = root.findViewById<View>(R.id.all_forms) as TextView
                var txt_dl = root.findViewById<View>(R.id.txt_dl) as TextView
                var m_v_d = root.findViewById<View>(R.id.m_v_d) as TextView
                var permit = root.findViewById<View>(R.id.permit) as TextView
                var v_r = root.findViewById<View>(R.id.v_r) as TextView
                var vehicle_recall = root.findViewById<View>(R.id.vehicle_recall) as TextView

                var tr_text = root.findViewById<View>(R.id.tr_text) as TextView
                var ts_text = root.findViewById<View>(R.id.ts_text) as TextView
                var doc_text = root.findViewById<View>(R.id.doc_text) as TextView
                var doc_text2 = root.findViewById<View>(R.id.doc_text2) as TextView
                var is_text = root.findViewById<View>(R.id.is_text) as TextView
                var is_text2 = root.findViewById<View>(R.id.is_text2) as TextView
                var ld_text = root.findViewById<View>(R.id.ld_text) as TextView
                var vd_text = root.findViewById<View>(R.id.vd_text) as TextView
                var ap_text = root.findViewById<View>(R.id.ap_text) as TextView
                var act_text = root.findViewById<View>(R.id.act_text) as TextView
                var fee_text = root.findViewById<View>(R.id.fee_text) as TextView
                var fee_text2 = root.findViewById<View>(R.id.fee_text2) as TextView
                var fee_text3 = root.findViewById<View>(R.id.fee_text3) as TextView
                var manual_text = root.findViewById<View>(R.id.manual_text) as TextView
                var faq_text = root.findViewById<View>(R.id.faq_text) as TextView
                var about_vehicle = root.findViewById<View>(R.id.about_vehicle) as TextView
                var pay_tax_text = root.findViewById<View>(R.id.pay_tax_text) as TextView


                var pm_text = root.findViewById<View>(R.id.pm_text) as TextView
                var txt_road_accident = root.findViewById<View>(R.id.txt_road_accident) as TextView
                var txt_hn = root.findViewById<View>(R.id.txt_hn) as TextView
                var reportAccidentHistoryTv =
                    root.findViewById<View>(R.id.reportAccidentHistoryTv) as TextView
                var citzen_sentinal_title =
                    root.findViewById<View>(R.id.citzen_sentinal_title) as TextView
                var txtCs = root.findViewById<View>(R.id.txt_cs) as TextView
                var police_header_text =
                    root.findViewById<View>(R.id.police_header_text) as TextView
                var txt_gro = root.findViewById<View>(R.id.txt_gro) as TextView
                var contactDetailsTv = root.findViewById<View>(R.id.contactDetailsTv) as TextView
                var txt_scheme_guide = root.findViewById<View>(R.id.txt_scheme_guide) as TextView
                var txt_scheme = root.findViewById<View>(R.id.txt_scheme) as TextView
                var txt_kf = root.findViewById<View>(R.id.txt_kf) as TextView
                var txt_sop_pro = root.findViewById<View>(R.id.txt_sop_pro) as TextView
                var notificaionGuidelineTv =
                    root.findViewById<View>(R.id.notificaionGuidelineTv) as TextView
                var txt_faq = root.findViewById<View>(R.id.txt_faq) as TextView

                pm_text.text = langSession.getPrefsData(
                    LanguageConstants.pm_rahat_desc_heading,
                    context.getString(R.string.police_text)
                )
                txt_road_accident.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_REPORT_ACCIDENT,
                    context.getString(R.string.report_accident)
                )
                txt_hn.text = langSession.getPrefsData(
                    LanguageConstants.HOSP_NEAR_BY,
                    context.getString(R.string.near_hospital)
                )
                reportAccidentHistoryTv.text = langSession.getPrefsData(
                    LanguageConstants.cs_repAccdnt_regaccHistory,
                    context.getString(R.string.report_accident_history)
                )
                citzen_sentinal_title.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_REPORT_ACCIDENT,
                    context.getString(R.string.report_accident)
                )
                txtCs.text = langSession.getPrefsData(
                    LanguageConstants.Police_Response_Status,
                    context.getString(R.string.police_status)
                )
                police_header_text.text = langSession.getPrefsData(
                    LanguageConstants.Police_Response_Status,
                    context.getString(R.string.police_status)
                )
                txt_gro.text = langSession.getPrefsData(
                    LanguageConstants.grievance_redressal_officer,
                    context.getString(R.string.gro)
                )
                contactDetailsTv.text = langSession.getPrefsData(
                    LanguageConstants.contact_detail,
                    context.getString(R.string.grav_res)
                )
                txt_scheme_guide.text = langSession.getPrefsData(
                    LanguageConstants.scheme_guidelines,
                    context.getString(R.string.scheme_guide)
                )
                txt_scheme.text = langSession.getPrefsData(
                    LanguageConstants.scheme_notification,
                    context.getString(R.string.scheme_not)
                )
                txt_kf.text = langSession.getPrefsData(
                    LanguageConstants.key_feature_eligibility_criteria,
                    context.getString(R.string.kf_)
                )
                txt_sop_pro.text = langSession.getPrefsData(
                    LanguageConstants.standard_operating_procedures,
                    context.getString(R.string.sop_pro)
                )
                notificaionGuidelineTv.text = langSession.getPrefsData(
                    LanguageConstants.ministry_notification_guidelines,
                    context.getString(R.string.ministry_notifiction_guildlin)
                )
                txt_faq.text = langSession.getPrefsData(
                    LanguageConstants.faqs,
                    context.getString(R.string.faqs)
                )


                alerts_title.text = langSession.getPrefsData(LanguageConstants.view_alert, "Alerts")
                my_virtual_rc.text = langSession.getPrefsData(
                    LanguageConstants.My_Virtual_RC,
                    context.getString(R.string.My_Virtual_RC)
                )
                my_virtual_dl.text = langSession.getPrefsData(
                    LanguageConstants.My_Virtual_DL,
                    context.getString(R.string.My_Virtual_DL)
                )
                settings.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_SETTING,
                    context.getString(R.string.settings)
                )
                documents.text = langSession.getPrefsData(
                    LanguageConstants.documents,
                    context.getString(R.string.documents)
                )
                payment.text =
                    langSession.getPrefsData(LanguageConstants.LOGO_CHALLAN_PAYMENT, "Payment")
                home.text = langSession.getPrefsData(LanguageConstants.LABEL_HOME, "Home")
                txt_process.text = langSession.getPrefsData(
                    LanguageConstants.avail_soon,
                    "Available Soon\n(Under Development)"
                )
                welcome.text = langSession.getPrefsData(LanguageConstants.welcome, "Welcome")
                trans_services.text = langSession.getPrefsData(
                    LanguageConstants.trans_services,
                    context.getString(R.string.trans_services)
                )
                my_docs.text =
                    langSession.getPrefsData(
                        LanguageConstants.my_docs,
                        context.getString(R.string.my_docs)
                    )
                inf_Serv.text = langSession.getPrefsData(
                    LanguageConstants.inf_Serv,
                    context.getString(R.string.inf_Serv)
                )
                txt_ts.text = langSession.getPrefsData(
                    LanguageConstants.trans_services,
                    context.getString(R.string.trans_services)
                )
                txt_md.text =
                    langSession.getPrefsData(
                        LanguageConstants.txt_md,
                        context.getString(R.string.txt_md)
                    )
                txt_cs.text = langSession.getPrefsData(
                    LanguageConstants.txt_md,
                    context.getString(R.string.virtual_documents)
                )
                txt_is.text =
                    langSession.getPrefsData(
                        LanguageConstants.txt_is,
                        context.getString(R.string.inf_Serv)
                    )
                nodocument.text =
                    langSession.getPrefsData(
                        LanguageConstants.txt_is,
                        context.getString(R.string.no_doc)
                    )
                virtual_rc_textview.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_VIRTUAL_RC,
                    context.getString(R.string.virtual_rc)
                )
                virtual_dl_textview.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_VIRTUAL_DL,
                    context.getString(R.string.virtual_dl)
                )


                tr_text.text =
                    langSession.getPrefsData(LanguageConstants.LABEL_TRA, "Transport Services")
                ts_text.text =
                    langSession.getPrefsData(LanguageConstants.LABEL_TRA, "Transport Services")
                doc_text.text =
                    langSession.getPrefsData(LanguageConstants.LABEL_MY_DOCUMENTS, "My Documents")
                doc_text2.text =
                    langSession.getPrefsData(LanguageConstants.LABEL_MY_DOCUMENTS, "My Documents")
                is_text.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_INFORMATIONAL_SERVICES,
                    "Informational Services"
                )
                is_text2.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_INFORMATIONAL_SERVICES,
                    "Informational Services"
                )
                ld_text.text = langSession.getPrefsData(
                    LanguageConstants.LOGO_DL_DETAILS,
                    "Driving Licence Details"
                )
                vd_text.text =
                    langSession.getPrefsData(LanguageConstants.vehicle_details, "Vehicle Details")
                ap_text.text =
                    langSession.getPrefsData(LanguageConstants.About_Permit, "About Permit")
                act_text.text = langSession.getPrefsData(
                    LanguageConstants.Act_Rules_Policies,
                    "Act, Rules & Policies"
                )
                fee_text.text = langSession.getPrefsData(
                    LanguageConstants.Fees_User_Charges,
                    "Fees & User Charges"
                )
                fee_text2.text = langSession.getPrefsData(
                    LanguageConstants.License_Related_Fees_and_Charges,
                    "License Related Fees and Charges"
                )
                fee_text3.text = langSession.getPrefsData(
                    LanguageConstants.License_Related_Fees_and_Charges,
                    "License Related Fees and Charges"
                )
                manual_text.text = langSession.getPrefsData(LanguageConstants.faq_text, "FAQ")
                about_vehicle.text =
                    langSession.getPrefsData(LanguageConstants.LABEL_ABOUT_VEHICLE, "About Vehicle")
                faq_text.text = langSession.getPrefsData(LanguageConstants.manual, "Manual")
                pay_tax_text.text =
                    langSession.getPrefsData(LanguageConstants.LABEL_PAY_TAX, "Pay Your Tax")

                aod.text = langSession.getPrefsData(
                    LanguageConstants.Addition_of_Class,
                    "Addition_of_Class"
                )
                about_nexgen.text = langSession.getPrefsData(
                    LanguageConstants.about_nexgen,
                    "About NextGen mParivahan"
                )
                txt_virtual_rc.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_VIRTUAL_RC,
                    context.getString(R.string.virtual_rc)
                )
                txt_virtual_dl.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_VIRTUAL_DL,
                    context.getString(R.string.virtual_dl)
                )
                txt_shared_rc.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_SHARED_RC,
                    context.getString(R.string.share_rc)
                )
                txt_rcv_rc.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_RECEIVED_RC,
                    context.getString(R.string.received_rc)
                )
                txt_rc_search.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_RC_SEARCH,
                    context.getString(R.string.rc_switch)
                )
                txt_dl_search.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SEARCH,
                    context.getString(R.string.dl_switch)
                )
                txt_dup_rc.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_DUPLICATE_RC,
                    context.getString(R.string.duplicate_rc)
                )
                txt_ht.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_HYPOTHENTICATION_TERMINATION,
                    context.getString(R.string.vahan_hypothecation_termination)
                )

                txt_too.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_TRANSFER_OWNERSHIP,
                    "Transfer of Ownership"
                )
                txt_rc_pert.text = langSession.getPrefsData(
                    LanguageConstants.rc_perticular,
                    context.getString(R.string.rc_pert)
                )
                txt_coa.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_CHANGE_OF_ADDRESS,
                    context.getString(R.string.change_of_address)
                )
                txt_hp_end.text = langSession.getPrefsData(
                    LanguageConstants.Hypothetication_endorsement,
                    context.getString(R.string.hp_endorsment)
                )
                txt_hc.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_HYPOTHETICATION_CONTINUATION,
                    context.getString(R.string.vahan_hypothecation_continuation)
                )
                txt_noc.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_NOC,
                    context.getString(R.string.vahan_noc)
                )
                about_licence.text =
                    langSession.getPrefsData(LanguageConstants.LABEL_ABOUT_LICENCE, "About Licence")
                txt_renewal.text = langSession.getPrefsData(
                    LanguageConstants.TITLE_DL_SERV_RENEWAL,
                    context.getString(R.string.renewal_dl)
                )
                txt_dup_dl.text = langSession.getPrefsData(
                    LanguageConstants.TITLE_DL_SERV_DUPLICATE_DL,
                    context.getString(R.string.i_o_dl)
                )
                txt_coa_dl.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_COA_IN_DL,
                    context.getString(R.string.change_Add)
                )
                txt_idp.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_INTERNATIONAL_DRIV_PERMIT,
                    context.getString(R.string.international_driving_permit)
                )
                txt_dl_extract.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_EXTRACT,
                    context.getString(R.string.dlextract)
                )
                txt_replace_dl.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_REPLACEMENT,
                    context.getString(R.string.rep_of_dl)
                )

                txt_renewal2.text = langSession.getPrefsData(
                    LanguageConstants.TITLE_DL_SERV_RENEWAL,
                    context.getString(R.string.renewal_dl)
                )
                txt_dup_dl2.text = langSession.getPrefsData(
                    LanguageConstants.TITLE_DL_SERV_DUPLICATE_DL,
                    context.getString(R.string.i_o_dl)
                )
                txt_idp2.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_INTERNATIONAL_DRIV_PERMIT,
                    context.getString(R.string.international_driving_permit)
                )
                txt_idp3.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_INTERNATIONAL_DRIV_PERMIT,
                    context.getString(R.string.international_driving_permit)
                )
                txt_dl_extract2.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_EXTRACT,
                    context.getString(R.string.dlextract)
                )
                txt_dl_extract3.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_EXTRACT,
                    context.getString(R.string.dlextract)
                )
                txt_replace_dl2.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_REPLACEMENT,
                    context.getString(R.string.rep_of_dl)
                )

                about_na.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_NOTIFICATIONS,
                    context.getString(R.string.notifications)
                )
                txt_notification.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_NOTIFICATIONS,
                    context.getString(R.string.notifications)
                )
                txt_advisory.text = langSession.getPrefsData(
                    LanguageConstants.advisory,
                    context.getString(R.string.advisory_new)
                )
                txt_draft_not.text = langSession.getPrefsData(
                    LanguageConstants.Draft_Notifications,
                    context.getString(R.string.draft_not)
                )
                view_more.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_VIEW_MORE,
                    context.getString(R.string.view_more)
                )
                view_more2.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_VIEW_MORE,
                    context.getString(R.string.view_more)
                )
                all_forms.text = langSession.getPrefsData(
                    LanguageConstants.ALL_FORMS,
                    context.getString(R.string.rep_of_dl)
                )
                txt_dl.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_CHALLAN_STATUS,
                    context.getString(R.string.driving_license)
                )
                m_v_d.text = langSession.getPrefsData(
                    LanguageConstants.motor_vehicle_dealers,
                    context.getString(R.string.m_v_d)
                )
                permit.text = langSession.getPrefsData(
                    LanguageConstants.permit,
                    context.getString(R.string.permit)
                )
                v_r.text = langSession.getPrefsData(
                    LanguageConstants.vehicle_registration,
                    context.getString(R.string.v_reg)
                )
                vehicle_recall.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_REPLACEMENT,
                    context.getString(R.string.v_r)
                )


            } catch (e: Exception) {

            }
        }

        fun changeVahanMultiLang(
            context: Context,
            service_code: String,
            serve_value: String
        ): String {
            var languageKeySession = LanguageKeySession(context)
            if (service_code.equals("901")) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.LABEL_VIEW_FEE_RECEIPT,
                    serve_value
                )
                    .toString()
            }
            if (service_code.equals("902")) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.LABLE_VERIFY_PAYMENT_STATUS,
                    serve_value
                )
                    .toString()
            }

            if (service_code.equals(VContant.HYPOTHECATION_ADDITION_PURPOSE_CODE)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.HYPOTHECATION_ADDITION,
                    serve_value
                ).toString()
            }
            if (service_code.equals(VContant.HYPOTHICATION_TERMINATION_PURPOSE_CODE)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.HYPOTHECATION_TERMINATION,
                    serve_value
                ).toString()
            }

            if (service_code.equals(VContant.HYPOTHECATION_CONTINUATION_PURPOSE_CODE)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.HYPOTHECATION_CONTINUATION,
                    serve_value
                ).toString()
            }

            if (service_code.equals(VContant.RCPARTICULAR_PURPOSE_CODE)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.RC_Particulars_against_Fee,
                    serve_value
                ).toString()
            }
            if (service_code.equals(VContant.CHANGE_OF_ADDRESS_PURPOSE_CODE)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.CHANGE_OF_ADDRESS_IN_RC2,
                    serve_value
                ).toString()
            }
            if (service_code.equals(VContant.NOC_PURPOSE_CODE)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.NO_OBJECTION_CERTIFICATE_NOC,
                    serve_value
                ).toString()
            }
            if (service_code.equals("104")) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.update_Mobile_No,
                    serve_value
                ).toString()
            }

            if (service_code.equals(VContant.DUPLICATE_RC_PURPOSE_CODE)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.ISSUE_OF_DUPLICATE_RC,
                    serve_value
                ).toString()
            }

            if (service_code.equals("102")) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.VAHAN_DISPOSE_APPLICATION,
                    serve_value
                ).toString()
            }
            if (service_code.equals("103")) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.LABEL_APPLICATION_STATUS,
                    serve_value
                ).toString()
            }

            if (service_code.equals("903")) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.LABEL_VIEW_FORMS,
                    serve_value
                ).toString()
            }
            if (service_code.equals(VContant.DUPLICATE_FITNESS_PURPOSE_CODE)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.duplicate_FitnessCert,
                    serve_value
                ).toString()
            }
            if (service_code.equals(VContant.DUPLICATE_PERMIT_PURPOSE_CODE, true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.duplicate_Permit,
                    serve_value
                ).toString()
            }
            if (service_code.equals(VContant.RC_SURRENDER_PURPOSE_CODE, true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.rc_Surrender,
                    serve_value
                ).toString()
            }
            if (service_code.equals(VContant.RC_CACELLATION_PURPOSE_CODE, true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.rc_cancellation,
                    serve_value
                ).toString()
            }

            if (service_code.equals(VContant.Tax_PURPOSE_CODE, true) || service_code.equals(
                    "101",
                    true
                )
            ) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.pay_TaxService,
                    serve_value
                ).toString()
            }

            if (serve_value.equals("Tax Assessment", true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.tax_Assessment,
                    "Tax Assessment"
                ).toString()
            }
            if (service_code.equals(VContant.RC_RELEASE_PURPOSE_CODE, true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.rc_release,
                    serve_value
                ).toString()
            }
            if (service_code.equals(VContant.TempPermit_PURPOSE_CODE, true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.temporary_permit,
                    serve_value
                ).toString()
            }
            if (service_code.equals(VContant.RenewalNpAuthorization_CODE, true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.renewalNpAuthorization_Permit,
                    serve_value
                ).toString()
            }
            if (service_code.equals(VContant.RC_PERMIT_RENEWAL_PURPOSE_CODE, true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.rp_header_title,
                    serve_value
                ).toString()
            }
            if (service_code.equals(VContant.TRANFER_OF_OWNERSHIP_PURPOSE_CODE, true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.to_header,
                    serve_value
                ).toString()
            }
            if (service_code.equals(VContant.ALTERATION_PURPOSE_CODE, true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.ALTVH_SERVICENAME,
                    serve_value
                ).toString()
            }
            if (service_code.equals(VContant.MISELL_PURPOSE_CODE, true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.misc_FeePayment,
                    serve_value
                ).toString()
            }
            if (service_code.equals(VContant.NOMINEE_PURPOSE_CODE, true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.to_nominee_header,
                    serve_value
                ).toString()
            }
            if (service_code.equals("907", true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.download_Noc,
                    serve_value
                ).toString()
            }
            if (service_code.equals("904", true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.btn_Download_Appointment_Slip,
                    serve_value
                ).toString()
            }
            if (service_code.equals(VContant.MULTISERVICE_PURPOSE_CODE, true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.multipleServices,
                    serve_value
                ).toString()
            }

            if (service_code.equals("910", true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.download_fitness_cert,
                    serve_value
                ).toString()
            }

            if (service_code.equals(VContant.VAHAN_COMPOUNDFEE_PURPOSE_CODE, true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.comp_FeePayment,
                    serve_value
                ).toString()
            }
            if (service_code.equals(VContant.VEHICLE_FITNESS_TESTING_PURPOSE_CODE, true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.VEHICLE_FITNESS,
                    serve_value
                ).toString()
            }

            return serve_value
        }


        fun myDoc(context: Context, mBnding: NewMyDocActivityBinding) {

            var langSession = LanguageKeySession(context)

            mBnding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                LanguageConstants.txt_md,
                context.getString(R.string.txt_md)
            )

            mBnding.rcHistoryTxt.text = langSession.getPrefsData(
                LanguageConstants.Vehicle_Search_History,
                "Vehicle Search History"
            )
            mBnding.licHistorTxt.text = langSession.getPrefsData(
                LanguageConstants.Driving_Licence_Search_History,
                "Driving Licence Search History"

            )
            mBnding.vehicleTransaction.text = langSession.getPrefsData(
                LanguageConstants.Vehicle_Transactions,
                "Vehicle Transactions"
            )
            mBnding.dlTransaction.text = langSession.getPrefsData(
                LanguageConstants.Driving_Licence_Transactions,
                "Driving Licence Transactions"
            )
            mBnding.chllnTransaction.text = langSession.getPrefsData(
                LanguageConstants.Challan_Transactions,
                "Challan Transactions"
            )

        }

        fun dashboadBottom(context: Context, mBnding: DashboardBottomSheetDialogBinding) {

            var langSession = LanguageKeySession(context)

            mBnding.txtHome.text = langSession.getPrefsData(
                LanguageConstants.LABEL_HOME, context.getString(R.string.home)
            )

            mBnding.txtProfile.text = langSession.getPrefsData(
                LanguageConstants.my_profile,
                "My Profile"
            )
            mBnding.txtNearBy.text = langSession.getPrefsData(
                LanguageConstants.near_by,
                "Near By"
            )
            mBnding.textSetting.text = langSession.getPrefsData(
                LanguageConstants.LABEL_SETTING,
                "Settings"
            )
            mBnding.textHelp.text = langSession.getPrefsData(
                LanguageConstants.help,
                "Help"
            )

        }


        fun vahanTransactions(context: Context, mBnding: ActivityVehicleTranscationBinding) {

            var langSession = LanguageKeySession(context)

            mBnding.include3.serviceLabel.text = langSession.getPrefsData(
                LanguageConstants.Vehicle_Transactions, "Vehicle Transactions"
            )

            mBnding.tvvehicleno.text = langSession.getPrefsData(
                LanguageConstants.RADIO_BTN_VEHICLE_NO, "Vehicle Number"
            )
            mBnding.myApplicationNoTl.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_APPL_NO,
                "Application Number"
            )
            mBnding.applicationDateTl.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_APPLICATION_DATE,
                "Application Date"
            )
            mBnding.tvReceiptno.text = langSession.getPrefsData(
                LanguageConstants.lbl_Receipt_No,
                "Receipt Number"
            )
            mBnding.tvReceiptdate.text = langSession.getPrefsData(
                LanguageConstants.receipt_date,
                "Receipt Date"
            )

            mBnding.amount.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_AMOUNT,
                "Amount"
            )

            mBnding.tvTransactionname.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TRANSACTION_NAME,
                "Transaction Name"
            )


        }

        fun sarathiTransactions(context: Context, mBnding: ActivityDlTransactionBinding) {

            var langSession = LanguageKeySession(context)

            mBnding.include3.serviceLabel.text = langSession.getPrefsData(
                LanguageConstants.Driving_Licence_Transactions, "Driving Licence Transactions"
            )

            mBnding.tvdrivinglicNo.text = langSession.getPrefsData(
                LanguageConstants.label_challan_dl_number, "Driving Licence No."
            )
            mBnding.myApplicationNoTl.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_APPL_NO,
                "Application Number"
            )
            mBnding.applicationDateTl.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_APPLICATION_DATE,
                "Application Date"
            )
            mBnding.tvReceiptno.text = langSession.getPrefsData(
                LanguageConstants.lbl_Receipt_No,
                "Receipt Number"
            )
            mBnding.tvReceiptdate.text = langSession.getPrefsData(
                LanguageConstants.receipt_date,
                "Receipt Date"
            )

            mBnding.amount.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_AMOUNT,
                "Amount"
            )

            mBnding.tvTransactionname.text = langSession.getPrefsData(
                LanguageConstants.LABEL_TRANSACTION_NAME,
                "Transaction Name"
            )

        }

        fun challanTransactions(context: Context, mBnding: ActivityChallanTransactionBinding) {

            var langSession = LanguageKeySession(context)

            mBnding.topTitleTv.text = langSession.getPrefsData(
                LanguageConstants.Challan_Transactions, "Challan Transactions"
            )

            mBnding.tvvehicleno.text = langSession.getPrefsData(
                LanguageConstants.RADIO_BTN_CHALLAN_NO, "Challan No."
            )
            mBnding.challanDate.text = langSession.getPrefsData(
                LanguageConstants.LABEL_CHALLAN_DATE,
                "Challan Date"
            )
            mBnding.challanAmount.text = langSession.getPrefsData(
                LanguageConstants.LABEL_CHALLAN_AMOUNT,
                "Challan Amount"
            )
            mBnding.challanStatus.text = langSession.getPrefsData(
                LanguageConstants.LABEL_CHALLAN_STATUS,
                "Challan Status"
            )
            mBnding.challanState.text = langSession.getPrefsData(
                LanguageConstants.label_challan_state,
                "Challan State"
            )

            mBnding.amount.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_AMOUNT,
                "Amount"
            )

            mBnding.transationIdTxt.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TRANSACTION_ID,
                "Transaction ID"
            )

            mBnding.receiptNumberText.text = langSession.getPrefsData(
                LanguageConstants.lbl_Receipt_No,
                "Receipt Number"
            )

            mBnding.paymentDateText.text = langSession.getPrefsData(
                LanguageConstants.paymentDate,
                "Payment Date"
            )

            mBnding.vehicleNumber.text = langSession.getPrefsData(
                LanguageConstants.RADIO_BTN_VEHICLE_NO,
                "Vehicle Number"
            )

            mBnding.dlNumberTxt.text = langSession.getPrefsData(
                LanguageConstants.RADIO_BTN_DL_NO,
                "Driving Licence Number"
            )

        }

        fun sosHome(context: Context, binding: ActivitySosHomeScreenBinding) {
            var languageSession = LanguageKeySession(context)

            binding.serviceLabel.text = languageSession.getPrefsData(
                LanguageConstants.Emergency_Service, "Emergency Service"
            )

            binding.createEmergProfile.text = languageSession.getPrefsData(
                LanguageConstants.create_ep, "Create Emergency Profile"
            )

            binding.tvEmergNote.text = languageSession.getPrefsData(
                LanguageConstants.quick_access,
                "For quick access during an emergency, add emergency contact"
            )
            binding.tvReportTrafficViolation.text = languageSession.getPrefsData(
                LanguageConstants.manage_contact, "Manage Contact"
            )

            binding.tvCallAmbulance.text = languageSession.getPrefsData(
                LanguageConstants.Call_Ambulance,
                "Call Ambulance"
            )
            binding.tvTapDial.text = languageSession.getPrefsData(
                LanguageConstants.tap_102,
                "Tap here to dial 102"
            )

            binding.tvTapNotifyContact.text = languageSession.getPrefsData(
                LanguageConstants.tap_contacts,
                "Tap To Notify Contacts"
            )
        }

        fun addContact(context: Context, binding: ActivityAddContactScreenBinding) {

            var languageSession = LanguageKeySession(context)

            binding.addAlarmActionText.text = languageSession.getPrefsData(
                LanguageConstants.Emergency_Service, "Add Alarm"
            )

            binding.tvManageEmergContact.text = languageSession.getPrefsData(
                LanguageConstants.create_ep, "Manage your emergency contacts"
            )

            binding.tvAddEmergContact.text = languageSession.getPrefsData(
                LanguageConstants.add_emergency_contact, "Create Emergency Profile"
            )

            binding.tvHelpNote.text = languageSession.getPrefsData(
                LanguageConstants.i_can_help,
                "I can help best during critical moments if I have someone to reach out to. Go ahead and tap the (+) button to add someone."
            )

            binding.serviceLabel.text = languageSession.getPrefsData(
                LanguageConstants.Emergency_Contact, "Emergency Contact"
            )
        }

        fun transaction(context: Context, binding: FetchVahanTransactionsBinding) {
            var languageSession = LanguageKeySession(context)

            binding.statusTxt.text = languageSession.getPrefsData(
                LanguageConstants.LABEL_CHALLAN_NO_TRANS_FOUND,
                "No transaction found"
            )
            binding.statusTxt2.text = languageSession.getPrefsData(
                LanguageConstants.no_trans_history,
                "There is no Transaction (s) found \n for your account"
            )

        }

        fun userprofile(context: Context, binding: ActivityUserDetailsBinding) {
            var languageSession = LanguageKeySession(context)

            binding.viewProfile.text = languageSession.getPrefsData(
                LanguageConstants.view_profile,
                "View Profile"
            )
            binding.editProfile.text = languageSession.getPrefsData(
                LanguageConstants.edit_profile,
                "Edit Profile"
            )
            binding.mobileNo.text = languageSession.getPrefsData(
                LanguageConstants.EDIT_MOBILE_NO,
                "Mobile No."
            )

            binding.titleName.text = languageSession.getPrefsData(
                LanguageConstants.LABEL_NAME,
                "Name"
            )

            binding.titleEmail.text = languageSession.getPrefsData(
                LanguageConstants.Email_id,
                "Email Id"
            )

            binding.stateTxt.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_STATE,
                "State"
            )

            binding.topheader.serviceLabel.text =
                languageSession.getPrefsData(LanguageConstants.my_profile, "My Profile")
        }

        fun nearPlaces(context: Context, binding: ActivityNearByPlacesBinding) {
            var languageSession = LanguageKeySession(context)

            binding.tvPollutionChecking.text = languageSession.getPrefsData(
                LanguageConstants.tvPollutionChecking,
                "Nearest Pollution Checking Centre"
            )
            binding.tvRto.text = languageSession.getPrefsData(
                LanguageConstants.tvRto,
                "Nearest RTO"
            )
            binding.tvFuelPump.text = languageSession.getPrefsData(
                LanguageConstants.tvFuelPump,
                "Nearest Fuel Pump"
            )

            binding.tvHospital.text = languageSession.getPrefsData(
                LanguageConstants.tvHospital,
                "Nearest Hospital"
            )

            binding.tvPollutionView.text = languageSession.getPrefsData(
                LanguageConstants.view_map,
                "View map"
            )

            binding.tvRtoView.text = languageSession.getPrefsData(
                LanguageConstants.view_map,
                "View map"
            )
            binding.tvFuelView.text = languageSession.getPrefsData(
                LanguageConstants.view_map,
                "View map"
            )
            binding.tvHospView.text = languageSession.getPrefsData(
                LanguageConstants.view_map,
                "View map"
            )

            binding.topheader.serviceLabel.text = languageSession.getPrefsData(
                LanguageConstants.near_by,
                "Near By"
            )


        }

        fun settingView(context: Context, binding: SettingActivityBinding) {
            var languageSession = LanguageKeySession(context)

            binding.topHolder.vahanServiceLable.text = languageSession.getPrefsData(
                LanguageConstants.LABEL_SETTING,
                "Settings"
            )

            binding.virtualRcTv.text = languageSession.getPrefsData(
                LanguageConstants.change_mpain,
                "Change MPIN"
            )

            binding.deleteAcctTv.text = languageSession.getPrefsData(
                LanguageConstants.delete_account,
                "Delete My Account"
            )


        }

        fun changeMPIN(context: Context, binding: ChangeMpinBinding) {
            var languageSession = LanguageKeySession(context)

            binding.topTitleTv.text = languageSession.getPrefsData(
                LanguageConstants.change_mpain,
                "Change MPIN"
            )

            binding.oldMpinEt.hint = languageSession.getPrefsData(
                LanguageConstants.enter_old_pin,
                context.getString(R.string.enter_old_mpin)
            )
            binding.newMpinEt.hint = languageSession.getPrefsData(
                LanguageConstants.enter_new_pin,
                context.getString(R.string.enter_new_mpin)
            )
            binding.confirmMpinEt.hint = languageSession.getPrefsData(
                LanguageConstants.confirm_new_pin,
                context.getString(R.string.confirm_new_mpin)
            )
            binding.changeMpinTv.text = languageSession.getPrefsData(
                LanguageConstants.change_mpain,
                "Change MPIN"
            )
        }

        fun complain(context: Context, binding: ActivityComplaintBinding) {
            var languageSession = LanguageKeySession(context)

            binding.mvvHeader.serviceLabel.text = languageSession.getPrefsData(
                LanguageConstants.raise_complain,
                "Raise a complaint"
            )

            binding.vehicleNumberLayout.hint = languageSession.getPrefsData(
                LanguageConstants.RADIO_BTN_VEHICLE_NO,
                "Vehicle Number"
            )
            binding.applicationNumberLayout.hint = languageSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_APPL_NO,
                "Application Number"
            )
            binding.textInputLayoutDescription.hint = languageSession.getPrefsData(
                LanguageConstants.enter_remarks,
                "Enter Remarks"
            )
            binding.btnAttach.text = languageSession.getPrefsData(
                LanguageConstants.attach,
                "Attach"
            )

            binding.btnRaiseComplaint.text = languageSession.getPrefsData(
                LanguageConstants.raise_complain,
                "Raise a complaint"
            )
        }


        fun changeChallanMultiLang(
            context: Context,
            service_code: String,
            serve_value: String
        ): String {
            var languageKeySession = LanguageKeySession(context)
            if (service_code.equals("111")) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.LABEL_CHALLAN_STATUS,
                    serve_value
                )
                    .toString()
            }
            if (service_code.equals("112")) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.LABEL_CHALLAN_PAYMENT,
                    serve_value
                )
                    .toString()
            }

            if (service_code.equals("113")) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.LABEL_VERIFY_CHALLAN_PAYMENT,
                    serve_value
                ).toString()
            }
            if (service_code.equals("114")) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.label_challan_download,
                    serve_value
                ).toString()
            }
            if (service_code.equals("115")) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.View_Payment_Receipt,
                    serve_value
                ).toString()
            }

            return serve_value
        }


        fun vahanDisposeApplication(
            context: Context,
            binding: LayoutApplicationVehicleServicesBinding
        ) {
            var languageSession = LanguageKeySession(context)
            binding.appNo.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_APPLICATION_NO,
                context.getString(R.string.application_no)
            )

            binding.regNo.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_REGISTRATION_NO,
                context.getString(R.string.registration_no)
            )

            binding.chassisTv.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_CHASSIS_NO_LAST_FIVE,
                context.getString(R.string.chasis_no_last5_digits)
            )

            binding.idSubmit.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )

            binding.idCancel.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_CANCEL,
                context.getString(R.string.cancel)
            )

            binding.txtApplicationNo.hint = languageSession.getPrefsData(
                LanguageConstants.lbl_vahan_enter_application_number,
                "Enter application no."
            )

            binding.txtRegNo.hint = languageSession.getPrefsData(
                LanguageConstants.VAHAN_ENTER_REGISTRATION_NO,
                context.getString(R.string.enter_registration_no)
            )

            binding.txtChassisNo.hint = languageSession.getPrefsData(
                LanguageConstants.VAHAN_ENTER_CHASSIS_NO,
                "Enter chassis no."
            )


        }


        fun vahanApplicationStatus(context: Context, binding: ApplicationStatusNewBinding) {
            var languageSession = LanguageKeySession(context)
            binding.applicationStatusHeader.vahanServiceLable.text = languageSession.getPrefsData(
                LanguageConstants.LABEL_APPLICATION_STATUS,
                "Application Status"
            )

            binding.applicationNoRb.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_APPLICATION_NO,
                "Application Number"
            )

            binding.vehicleNoRb.text = languageSession.getPrefsData(
                LanguageConstants.RADIO_BTN_VEHICLE_NO,
                "Vehicle Number"
            )

            binding.applNoTv.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_APPLICATION_NO,
                context.getString(R.string.application_no)
            )

            binding.rcNoTv.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_REGISTRATION_NO,
                context.getString(R.string.registration_no)
            )

            binding.chassisTv.text = languageSession.getPrefsData(
                LanguageConstants.lbl_vahan_chassisNo_full,
                "Enter Full Chassis No."
            )


            binding.idSubmit.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )

            binding.idCancel.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_CANCEL,
                context.getString(R.string.cancel)
            )

            binding.txtApplicationNo.hint = languageSession.getPrefsData(
                LanguageConstants.lbl_vahan_enter_application_number,
                "Enter application no."
            )

            binding.txtRegNo.hint = languageSession.getPrefsData(
                LanguageConstants.VAHAN_ENTER_REGISTRATION_NO,
                context.getString(R.string.enter_registration_no)
            )

            binding.txtChassisNo.hint = languageSession.getPrefsData(
                LanguageConstants.VAHAN_ENTER_CHASSIS_NO,
                "Enter chassis no."
            )
        }

        // vahan application status details-->
        fun vahanApplicationStatusDeatils(
            context: Context,
            binding: LayoutAplicationTransactionStatusBinding
        ) {
            var languageSession = LanguageKeySession(context)
            binding.applicationStatusHeader.vahanServiceLable.text = languageSession.getPrefsData(
                LanguageConstants.LABEL_APPLICATION_STATUS,
                "Application Status"
            )


            binding.applicationNo.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_APPLICATION_NO,
                "Application Number"
            )


            binding.applicatName.text = languageSession.getPrefsData(
                LanguageConstants.LABEL_APPLICANT_NAME,
                "Applicant Name"
            )

            binding.applNoTv.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_APPLICATION_NO,
                context.getString(R.string.application_no)
            )

            binding.applicaDate.text = languageSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_APPL_DATE,
                context.getString(R.string.application_date)
            )

            binding.registrationNo.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_REGISTRATION_NO,
                context.getString(R.string.registration_no)
            )


            binding.stateName.text = languageSession.getPrefsData(
                LanguageConstants.lbl_State_Name,
                context.getString(R.string.state_name)
            )

            binding.rtoOffic.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_RTO_NAME,
                context.getString(R.string.rto)
            )

            binding.transApply.text = languageSession.getPrefsData(
                LanguageConstants.LABEL_TRANSACTION_S_APPLIED,
                context.getString(R.string.transaction_s_applied)
            )

            binding.transStatus.text = languageSession.getPrefsData(
                LanguageConstants.LABEL_TRANSACTION_STATUS,
                context.getString(R.string.transaction_status)
            )


            binding.feePaymentTitle.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_FEE_PAYMENT,
                context.getString(R.string.fee_payment)
            )

            binding.uploadDocTitle.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_UPLOAD_DOCUMENT,
                context.getString(R.string.upload_doc)
            )

            binding.slotBookingTitlr.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_SLOT_BOOKING,
                context.getString(R.string.slot_booking)
            )



            binding.feeText.text = languageSession.getPrefsData(
                LanguageConstants.label_challan_pending,
                context.getString(R.string.pending_1)
            )


            binding.slotText.text = languageSession.getPrefsData(
                LanguageConstants.label_challan_pending,
                context.getString(R.string.pending_1)
            )

            binding.uploadTxt.text = languageSession.getPrefsData(
                LanguageConstants.label_challan_pending,
                context.getString(R.string.pending_1)
            )


            binding.slotButton.text = languageSession.getPrefsData(
                LanguageConstants.lbl_Book_Appointment,
                context.getString(R.string.slot1)
            )



            binding.feePayment.text = languageSession.getPrefsData(
                LanguageConstants.BTN_PAY_NOW,
                context.getString(R.string.paynow)
            )

            binding.uploadButton.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_UPLOAD_DOCUMENT,
                context.getString(R.string.update_doc1)
            )


        }

        fun vahanVerifyPaymentStatus(
            context: Context,
            binding: ActivityVerifyPendingTransactionBinding
        ) {
            var languageSession = LanguageKeySession(context)
            binding.mHeader.serviceLabel.text = languageSession.getPrefsData(
                LanguageConstants.LABLE_VERIFY_PAYMENT_STATUS,
                "Verify Payment Status"
            )


            binding.transactionNoRb.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_APPLICATION_NO,
                "Application Number"
            )


            binding.firstInputTv.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_APPLICATION_NO,
                "Application Number"
            )

            binding.rcNoRb.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_REGISTRATION_NO,
                "Registration Number"
            )



            binding.chassisTv.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_CHASSIS_NO_LAST_FIVE,
                "Chassis No. (Last 5 digits)"
            )


            binding.getDetailsTv.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_GET_DETAILS,
                context.getString(R.string.get_details)
            )

            binding.inputEt.hint = languageSession.getPrefsData(
                LanguageConstants.lbl_vahan_enter_application_number,
                "Enter application no."
            )

            binding.inputChasisEt.hint = languageSession.getPrefsData(
                LanguageConstants.VAHAN_ENTER_CHASSIS_NO,
                "Enter chassis no."
            )

        }

        fun vahanPaymantStatus(context: Context, binding: ActivityVahanPaymentStatusScreenBinding) {
            var languageSession = LanguageKeySession(context)
            binding.applicationNoTv.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_APPLICATION_NO,
                "Application Number"
            )
            binding.amountTv.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_AMOUNT,
                context.getString(R.string.amount)
            )

            binding.receiptNoTv.text = languageSession.getPrefsData(
                LanguageConstants.lbl_Receipt_No,
                context.getString(R.string.receipt_no)
            )

            binding.ownerNameTv.text = languageSession.getPrefsData(
                LanguageConstants.label_challan_owner_name,
                context.getString(R.string.owner_name)
            )

            binding.registrationNo.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_REGISTRATION_NO,
                context.getString(R.string.registration_no)
            )

            binding.buttonTv.text = languageSession.getPrefsData(
                LanguageConstants.download_fee_receipt,
                "Download Fee Receipt"
            )

            binding.downloadFormsTv.text = languageSession.getPrefsData(
                LanguageConstants.view_forms,
                "View Forms"
            )

            binding.nextButton.text = languageSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_NEXT,
                "Next"
            )
        }

        //vahan DMS --
        fun vahanDms(context: Context, binding: VahanDmsActivityBinding) {
            var languageSession = LanguageKeySession(context)
            binding.uploadBt.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_UPLOAD_DOCUMENT,
                "Upload Document"
            )
            binding.next.text = languageSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_NEXT,
                "Next"
            )


            binding.textView.text = languageSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_UPLOAD_REQ_DOC,
                "Upload Required Documents"
            )

            binding.applicationNo.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_APPLICATION_NO,
                "Application Number"
            )

            binding.textView2.text = languageSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_ALLOW_FILE_SIZE,
                "Allow file types (JPEG/JPG/PDF) and Maximum File Size is 200KB."
            )

            binding.dmsLayout.vehicledetails.text =
                languageSession.getPrefsData(LanguageConstants.VAHAN_DETAILS, "Vehicle Details")
            binding.dmsLayout.feeDetails.text =
                languageSession.getPrefsData(LanguageConstants.FEE_DETAILS, "Fee Details")
            binding.dmsLayout.dms.text =
                languageSession.getPrefsData(LanguageConstants.DMS_UPLOAD, "DMS (Upload Docs)")

            binding.dmsLayout.slotbooking.text =
                languageSession.getPrefsData(LanguageConstants.APPOINMENT, "Appointment Booking")

        }

        // vahan Dms API Mult service-->
        fun vahanDmsMultiService(context: Context, binding: VahanMultiServiceDmsBinding) {
            var languageSession = LanguageKeySession(context)
            binding.uploadBt.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_UPLOAD_DOCUMENT,
                "Upload Document"
            )
            binding.next.text = languageSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_NEXT,
                "Next"
            )
            binding.textView.text = languageSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_UPLOAD_REQ_DOC,
                "Upload Required Documents"
            )

            binding.applicationNo.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_APPLICATION_NO,
                "Application Number"
            )

            binding.textView2.text = languageSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_ALLOW_FILE_SIZE,
                "Allow file types (JPEG/JPG/PDF) and Maximum File Size is 200KB."
            )

            binding.dmsLayout.vehicledetails.text =
                languageSession.getPrefsData(LanguageConstants.VAHAN_DETAILS, "Vehicle Details")
            binding.dmsLayout.feeDetails.text =
                languageSession.getPrefsData(LanguageConstants.FEE_DETAILS, "Fee Details")
            binding.dmsLayout.dms.text =
                languageSession.getPrefsData(LanguageConstants.DMS_UPLOAD, "DMS (Upload Docs)")

            binding.dmsLayout.slotbooking.text =
                languageSession.getPrefsData(LanguageConstants.APPOINMENT, "Appointment Booking")

        }

        fun vahanFormsStatus(context: Context, binding: DownloadFormsLieraBinding) {
            var languageSession = LanguageKeySession(context)
            binding.applicationStatusHeader.vahanServiceLable.text = languageSession.getPrefsData(
                LanguageConstants.download_forms,
                "Download Forms"
            )

            binding.applNoTv.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_APPLICATION_NO,
                context.getString(R.string.application_no)
            )

            binding.idSubmit.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )

            binding.idCancel.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_CANCEL,
                context.getString(R.string.cancel)
            )

            binding.txtApplicationNo.hint = languageSession.getPrefsData(
                LanguageConstants.lbl_vahan_enter_application_number,
                "Enter application no."
            )

        }

        fun vahanNOCStatus(context: Context, binding: DownloadFormsLieraBinding) {
            var languageSession = LanguageKeySession(context)
            binding.applicationStatusHeader.vahanServiceLable.text = languageSession.getPrefsData(
                LanguageConstants.download_Noc,
                "NOC Download"
            )

            binding.applNoTv.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_APPLICATION_NO,
                context.getString(R.string.application_no)
            )

            binding.idSubmit.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )

            binding.idCancel.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_CANCEL,
                context.getString(R.string.cancel)
            )

            binding.txtApplicationNo.hint = languageSession.getPrefsData(
                LanguageConstants.lbl_vahan_enter_application_number,
                "Enter application no."
            )

        }


        fun vahanAppoinStatus(context: Context, binding: DownloadFormsLieraBinding) {
            var languageSession = LanguageKeySession(context)
            binding.applicationStatusHeader.vahanServiceLable.text = languageSession.getPrefsData(
                LanguageConstants.DOWNLOAD_APPOINTMENT_RECEIPT,
                "Download Appointment Slip"
            )

            binding.applNoTv.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_APPLICATION_NO,
                context.getString(R.string.application_no)
            )

            binding.idSubmit.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )

            binding.idCancel.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_CANCEL,
                context.getString(R.string.cancel)
            )

            binding.txtApplicationNo.hint = languageSession.getPrefsData(
                LanguageConstants.lbl_vahan_enter_application_number,
                "Enter application no."
            )

        }

        //for showing the service name in multi-language--
        //for showing the service name in multi-language--
        fun changeMultiLang(
            context: Context,
            serve_value: String
        ): String {
            Log.e("ServeValue", serve_value)
            var languageKeySession = LanguageKeySession(context)
            if (serve_value.equals("View Fee Receipt")) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.LABEL_VIEW_FEE_RECEIPT,
                    serve_value
                )
                    .toString()
            }
            if (serve_value.equals("902")) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.LABLE_VERIFY_PAYMENT_STATUS,
                    serve_value
                )
                    .toString()
            }

            if (serve_value.equals("Hypothecation Addition", ignoreCase = true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.HYPOTHECATION_ADDITION,
                    serve_value
                ).toString()
            }
            if (serve_value.equals("Hypothecation Termination", ignoreCase = true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.HYPOTHECATION_TERMINATION,
                    serve_value
                ).toString()
            }

            if (serve_value.equals("Hypothecation Continuation", ignoreCase = true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.HYPOTHECATION_CONTINUATION,
                    serve_value
                ).toString()
            }

            if (serve_value.equals("RC Particulars against Fee")) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.RC_Particulars_against_Fee,
                    serve_value
                ).toString()
            }
            if (serve_value.equals("Change of Address in RC", ignoreCase = true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.CHANGE_OF_ADDRESS_IN_RC2,
                    serve_value
                ).toString()
            }
            if (serve_value.equals("No Objection Certificate (NOC)", ignoreCase = true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.NO_OBJECTION_CERTIFICATE_NOC,
                    serve_value
                ).toString()
            }
            if (serve_value.equals("104")) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.update_Mobile_No,
                    serve_value
                ).toString()
            }

            if (serve_value.equals("Issue of Duplicate RC", ignoreCase = true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.ISSUE_OF_DUPLICATE_RC,
                    serve_value
                ).toString()
            }

            if (serve_value.equals("Dispose Application")) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.VAHAN_DISPOSE_APPLICATION,
                    serve_value
                ).toString()
            }
            if (serve_value.equals("Application Status")) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.LABEL_APPLICATION_STATUS,
                    serve_value
                ).toString()
            }
            if (serve_value.equals("Application Status")) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.LABEL_APPLICATION_STATUS,
                    serve_value
                ).toString()
            }


            if (serve_value.equals("View Forms")) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.LABEL_VIEW_FORMS,
                    serve_value
                ).toString()
            }

            if (serve_value.equals(context.getString(R.string.duplicate_fitness))) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.duplicate_FitnessCert,
                    context.getString(R.string.duplicate_fitness)
                ).toString()
            }

            if (serve_value.equals("Duplicate Permit Certificate", true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.duplicate_Permit,
                    context.getString(R.string.duplicate_permit_certificate)
                ).toString()
            }

            if (serve_value.equals("RC Surrender", true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.rc_Surrender,
                    context.getString(R.string.rc_surrender)
                ).toString()
            }
            if (serve_value.equals("RC Cancellation", true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.rc_cancellation,
                    "RC Cancellation"
                ).toString()
            }

            if (serve_value.equals("Pay Tax", true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.pay_TaxService,
                    "Pay Tax"
                ).toString()
            }

            if (serve_value.equals("Tax Assessment", true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.tax_Assessment,
                    "Tax Assessment"
                ).toString()
            }

            if (serve_value.equals("RC Release", true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.rc_release,
                    "RC Release"
                ).toString()
            }


            if (serve_value.equals("Temporary Permit", true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.temporary_permit,
                    "Temporary Permit"
                ).toString()
            }

            if (serve_value.equals("Renewal of NP Authorization Permit", true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.renewalNpAuthorization_Permit,
                    "Renewal of NP Authorization Permit"
                ).toString()
            }

            if (serve_value.equals("Permit Renewal", true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.rp_header_title,
                    "Permit Renewal"
                ).toString()
            }

            if (serve_value.equals("Transfer of Ownership", true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.to_header,
                    "Transfer of Ownership"
                ).toString()
            }
            if (serve_value.equals("Alteration of Vehicle", true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.ALTVH_SERVICENAME,
                    "Alteration of Vehicle"
                ).toString()
            }

            if (serve_value.equals("Miscellaneous Fee Payment", true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.misc_FeePayment,
                    "Miscellaneous Fee Payment"
                ).toString()
            }
            if (serve_value.equals("Compounding Fee Payment", true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.comp_FeePayment,
                    "Compounding Fee Payment"
                ).toString()
            }

            if (serve_value.equals("Addition of Nominee", true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.to_nominee_header,
                    "Addition of Nominee"
                ).toString()
            }
            if (serve_value.equals("Update Mobile No", true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_UPDATE_MOB,
                    "Update Mobile No"
                ).toString()
            }
            if (serve_value.equals("RC Services", true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.rcServices,
                    "RC Services"
                ).toString()
            }

            if (serve_value.equals("Special Permit", true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.specialPermit,
                    "Special Permit"
                ).toString()
            }
            if (serve_value.equals("VehicleFitness", true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.VEHICLE_FITNESS,
                    "Vehicle Fitness Testing"
                ).toString()
            }
            if (serve_value.equals("TransferofPermit", true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.TRANSFEROFPERMITLANG,
                    "Transfer of Permit"
                ).toString()
            }
            return serve_value
        }


        fun slot_appointment_booking_activity(context: Context, binding: VahanSlotBookingBinding) {
            var languageSession = LanguageKeySession(context)
            // binding.tvCreateAccount.text = languageSession.getPrefsData(LanguageConstants.TITLE_CREATE_NEW,context.getString(R.string.create_account))

            binding.vehicleView.text = languageSession.getPrefsData(
                LanguageConstants.VIEW_VEHICLE_DETAILS,
                context.getString(R.string.view_vehicle_details)
            )
            binding.tvCurrentDate.text = languageSession.getPrefsData(
                LanguageConstants.FRIDAY_13_NOVEMBER,
                context.getString(R.string.friday_13_november)
            )
            binding.textView5.text = languageSession.getPrefsData(
                LanguageConstants.SELECTED_DATE,
                context.getString(R.string.selected_date)
            )
            binding.noSlotFoundTv.text = languageSession.getPrefsData(
                LanguageConstants.VIEW_DETAILS,
                context.getString(R.string.view_Details)
            )
            binding.include2.availableTv.text =
                languageSession.getPrefsData(LanguageConstants.LABEL_AVAIALBLE, "Available")
            binding.include2.bookedTv.text =
                languageSession.getPrefsData(LanguageConstants.LABEL_BOOKED, "Booked")
            binding.include2.holidayTv.text =
                languageSession.getPrefsData(LanguageConstants.LABEL_HOLIDAY, "Holiday")

            binding.topHolder.vahanServiceLable.text = languageSession.getPrefsData(
                LanguageConstants.lbl_Book_Appointment,
                "Book Appointment"
            )

        }


//    slot_successfull_booked_activity(this,binding)


        fun slot_successfull_booked_activity(
            context: Context,
            binding: VahanSlotSuccessBookedBinding
        ) {
            var languageSession = LanguageKeySession(context)
            binding.reprintRecipt.text = languageSession.getPrefsData(
                LanguageConstants.DOWNLOAD_APPOINTMENT_RECEIPT,
                context.getString(R.string.download_appointment_receipt)
            )
            binding.homeTv.text = languageSession.getPrefsData(
                LanguageConstants.LABEL_HOME,
                context.getString(R.string.home)
            )

            binding.topHolder.vahanServiceLable.text = languageSession.getPrefsData(
                LanguageConstants.DOWNLOAD_APPOINTMENT_RECEIPT,
                "Download Appointment Receipt"
            )

        }


        //Alert deatils Screen --
        fun alertDetailsScreen(context: Context, binding: DashboardAlertsBinding) {
            var languageSession = LanguageKeySession(context)

            binding.vahanServiceLable.text = languageSession.getPrefsData(
                LanguageConstants.vehicle_alerts, "Vehicle Alerts"
            )

            binding.tvVehicleNo.text = languageSession.getPrefsData(
                LanguageConstants.RADIO_BTN_VEHICLE_NO, "Vehicle Number"
            )

            binding.fitness.text = languageSession.getPrefsData(
                LanguageConstants.FITNESS_VALID_UPTO, "Fitness Valid Upto"
            )

            binding.taxBadge.text = languageSession.getPrefsData(
                LanguageConstants.TAX_VALID_UPTO, "Tax Valid Upto"
            )

            binding.insuranceUptoBadge.text = languageSession.getPrefsData(
                LanguageConstants.INSURANCE_VALID_UPTO, "Insurance Valid UpTo"
            )

            binding.puccValidatity.text = languageSession.getPrefsData(
                LanguageConstants.PUCC_VALID_UPTO, "PUCC Valid UpTo"
            )

            binding.tvPermitValidUpto.text = languageSession.getPrefsData(
                LanguageConstants.PERMIT_VALID_UPTO, "Permit Valid UpTo"
            )

            binding.tvNationalPermitUpto.text = languageSession.getPrefsData(
                LanguageConstants.NATIONAL_PERMIT_NO, "National Permit No."
            )

            binding.notifyText.text = languageSession.getPrefsData(
                LanguageConstants.tap_notify,
                "We will notify you 30 days before the any validity expiry."
            )
        }


        fun vahan_duplicate_Fitness_activity(
            context: Context,
            binding: ActivityDuplicateFitnessCertificateBinding
        ) {
            var langSession = LanguageKeySession(context)

            binding.vehicleNumberTv.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_NO_DLYYXX0000,
                context.getString(R.string.vehicle_no_dlyyxx0000)
            )
            binding.vehicleView.text = langSession.getPrefsData(
                LanguageConstants.VIEW_VEHICLE_DETAILS,
                context.getString(R.string.view_vehicle_details)
            )
//            binding.vahanDuplicateRc.text = langSession.getPrefsData(
//                LanguageConstants.ISSUE_OF_DUPLICATE_RC,
//                context.getString(R.string.vahan_duplicate_rc)
//            )

            binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                LanguageConstants.duplicate_FitnessCert,
                context.getString(R.string.duplicate_fitness)
            )

            binding.vahanDetailsDuplicateRc.text = langSession.getPrefsData(
                LanguageConstants.APPLY_FOR_DUPLICATE_FITNESS_CERTIFICATE,
                context.getString(R.string.apply_for_duplicate_fitness_certificate)
            )
            binding.vahanReason.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_REASON,
                    context.getString(R.string.vahan_reason)
                )


            binding.vahanReportNo.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_REPORT_NO,
                context.getString(R.string.vahan_report_no)
            )
            binding.firNoTv.hint = langSession.getPrefsData(
                LanguageConstants.VAHAN_REPORT_NO,
                context.getString(R.string.vahan_report_no)
            )
            binding.vahanFirDate.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FIR_DATE,
                context.getString(R.string.vahan_fir_date)
            )
            binding.firDateTv.hint = langSession.getPrefsData(
                LanguageConstants.VAHAN_FIR_DATE,
                context.getString(R.string.vahan_fir_date)
            )
            binding.vahanPoliceStation.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_POLICE_STATION,
                context.getString(R.string.vahan_police_station)
            )
            binding.policeStationTv.hint = langSession.getPrefsData(
                LanguageConstants.VAHAN_POLICE_STATION,
                context.getString(R.string.vahan_police_station)
            )

            binding.vahanRemark.text = langSession.getPrefsData(
                LanguageConstants.lbl_Remarks,
                context.getString(R.string.vahan_remark)
            )
            binding.remarkTv.hint = langSession.getPrefsData(
                LanguageConstants.lbl_Remarks,
                context.getString(R.string.vahan_remark)
            )
            binding.btnSubmit.text = langSession.getPrefsData(
                LanguageConstants.SUBMIT_REQUEST,
                context.getString(R.string.submit_request)
            )
        }

        fun vahan_duplicate_Permit_ativity(
            context: Context,
            binding: ActivityVahanDuplicatePermitActivityBinding
        ) {

            var langSession = LanguageKeySession(context)
            binding.vehicleNumberTv.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_NO_DLYYXX0000,
                context.getString(R.string.vehicle_no_dlyyxx0000)
            )
            binding.vehicleView.text = langSession.getPrefsData(
                LanguageConstants.VIEW_VEHICLE_DETAILS,
                context.getString(R.string.view_vehicle_details)
            )
            binding.topHoldermenu.vahanServiceLable.text = langSession.getPrefsData(
                LanguageConstants.duplicate_Permit,
                context.getString(R.string.duplicate_permit_certificate)
            )

            binding.ApplyForDupPermit.text = langSession.getPrefsData(
                LanguageConstants.APPLY_FOR_DUPLICATE_PERMIT_CERTIFICATE,
                context.getString(R.string.apply_for_duplicate_permit_certificate)
            )
            binding.vahanReason.text =
                langSession.getPrefsData(LanguageConstants.LABEL_DL_SERV_REASON, "")

            binding.vahanRequiredDocument.text = langSession.getPrefsData(
                LanguageConstants.REQUIRED_DOCUMENT,
                context.getString(R.string.required_document)
            )

            binding.vahanRemark.text = langSession.getPrefsData(
                LanguageConstants.lbl_Remarks,
                context.getString(R.string.vahan_remark)
            )
            binding.remarkTv.hint = langSession.getPrefsData(
                LanguageConstants.lbl_Remarks,
                context.getString(R.string.vahan_remark)
            )
            binding.vahanReportNo.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_REPORT_NO,
                context.getString(R.string.vahan_report_no)
            )
            binding.firNoTv.hint = langSession.getPrefsData(
                LanguageConstants.VAHAN_REPORT_NO,
                context.getString(R.string.vahan_report_no)
            )
            binding.vahanFirDate.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FIR_DATE,
                context.getString(R.string.vahan_fir_date)
            )
            binding.firDateTv.hint = langSession.getPrefsData(
                LanguageConstants.VAHAN_FIR_DATE,
                context.getString(R.string.vahan_fir_date)
            )
            binding.vahanPoliceStation.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_POLICE_STATION,
                context.getString(R.string.vahan_police_station)
            )
            binding.policeStationTv.hint = langSession.getPrefsData(
                LanguageConstants.VAHAN_POLICE_STATION,
                context.getString(R.string.vahan_police_station)
            )
            binding.btnSubmit.text = langSession.getPrefsData(
                LanguageConstants.SUBMIT_REQUEST,
                context.getString(R.string.submit_request)
            )


        }


        fun vahan_renewal_of_NP_authpermit_ativity(
            context: Context,
            binding: ActivityRenewalOfNpauthorizationPermitBinding
        ) {

            var langSession = LanguageKeySession(context)

            binding.vehicleNumberTv.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_NO_DLYYXX0000,
                context.getString(R.string.vehicle_no_dlyyxx0000)
            )
            binding.vehicleView.text = langSession.getPrefsData(
                LanguageConstants.VIEW_VEHICLE_DETAILS,
                context.getString(R.string.view_vehicle_details)
            )
            binding.authDetails.text = langSession.getPrefsData(
                LanguageConstants.AUTHORIZATION_DETAILS,
                context.getString(R.string.authorization_details)
            )
            binding.previousPermitNoTxt.text = langSession.getPrefsData(
                LanguageConstants.PREVIOUS_PERMIT_NO,
                context.getString(R.string.previous_permit_no)
            )
            binding.previousPermitNo.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_PREVIOUS_PERMIT_NO,
                context.getString(R.string.enter_previous_permit_no)
            )
            binding.previousRegistrationNo.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_PREVIOUS_REGISTRATION_NO,
                context.getString(R.string.enter_previous_registration_no)
            )
            binding.previousRegistrationNoTxt.text = langSession.getPrefsData(
                LanguageConstants.PREVIOUS_REGISTRATION_NO,
                context.getString(R.string.previous_registration_no)
            )

            binding.previousAuthorizationUptoTxt.text = langSession.getPrefsData(
                LanguageConstants.PREVIOUS_AUTHORIZATION_UPTO,
                context.getString(R.string.previous_authorization_upto)
            )

            binding.previousAuthorizationNo.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_PREVIOUS_AUTHORIZATION_ORDER_NO,
                context.getString(R.string.enter_previous_authorization_order_no)
            )
            binding.previousAuthorizationFormTxt.text = langSession.getPrefsData(
                LanguageConstants.PREVIOUS_AUTHORIZATION_FORM,
                context.getString(R.string.previous_authorization_form)
            )
            binding.previousAuthorizationForm.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_PREVIOUS_AUTHORIZATION_FORM,
                context.getString(R.string.enter_previous_authorization_form)
            )
            binding.previousAuthorizationFormTxt.text = langSession.getPrefsData(
                LanguageConstants.PREVIOUS_AUTHORIZATION_FORM,
                context.getString(R.string.previous_authorization_form)
            )
            binding.previousAuthorizationForm.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_PREVIOUS_AUTHORIZATION_FORM,
                context.getString(R.string.enter_previous_authorization_form)
            )
            binding.previousIssuingDateTxt.text = langSession.getPrefsData(
                LanguageConstants.PREVIOUS_ISSUING_DATE,
                context.getString(R.string.previous_issuing_date)
            )
            binding.previousIssuingDate.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_PREVIOUS_ISSUING_DATE,
                context.getString(R.string.enter_previous_issuing_date)
            )
            binding.periodDetails.text = langSession.getPrefsData(
                LanguageConstants.PREVIOUS_AUTHORIZATION_UPTO,
                context.getString(R.string.period_details)
            )

            binding.authUpto.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_AUTHORIZATION_UPTO,
                context.getString(R.string.enter_authorization_upto)
            )
            binding.allotOfficeTxt.text = langSession.getPrefsData(
                LanguageConstants.ALLOTMENT_OFFICE,
                context.getString(R.string.allotment_office)
            )
            binding.allotOffice.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_ALLOTMENT_OFFICE,
                context.getString(R.string.enter_allotment_office)
            )
            binding.btnSubmit.text = langSession.getPrefsData(
                LanguageConstants.SUBMIT_REQUEST,
                context.getString(R.string.submit_request)
            )
            binding.previousAuthorizationUpto.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_PREVIOUS_AUTHORIZATION_UPTO,
                context.getString(R.string.enter_previous_authorization_upto)
            )
            binding.authUptoTxt.text = langSession.getPrefsData(
                LanguageConstants.AUTHORIZATION_UPTO,
                context.getString(R.string.authorization_upto)
            )
            binding.previousAuthorizationNoTxt.text = langSession.getPrefsData(
                LanguageConstants.PREVIOUS_AUTHORIZATION_ORDER_NO,
                context.getString(R.string.previous_authorization_order_no)
            )

        }


        //   31st march work
        fun vahan_rcCancellation_ativity(context: Context, binding: RccanceltionBinding) {
            var langSession = LanguageKeySession(context)
            binding.vehicleNumberTv.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_NO_DLYYXX0000,
                context.getString(R.string.vehicle_no_dlyyxx0000)
            )
            binding.vehicleView.text = langSession.getPrefsData(
                LanguageConstants.VIEW_VEHICLE_DETAILS,
                context.getString(R.string.view_vehicle_details)
            )
            binding.appForRcCancellayion.text = langSession.getPrefsData(
                LanguageConstants.APPLY_FOR_RC_CANCELLATION,
                context.getString(R.string.apply_for_rc_cancellation)
            )

            binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                LanguageConstants.rc_cancellation,
                context.getString(R.string.rc_cancellation)
            )

            binding.vahanFirDate.text = langSession.getPrefsData(
                LanguageConstants.RC_CANCELLATION_DATE,
                context.getString(R.string.rc_cancellation_date)
            )
            binding.firDateTv.hint = langSession.getPrefsData(
                LanguageConstants.RC_CANCELLATION_DATE,
                context.getString(R.string.rc_cancellation_date)
            )
            binding.vahanRemark.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_REASON,
                context.getString(R.string.vahan_reason)
            )
            binding.remarkTv.hint = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_REASON,
                context.getString(R.string.vahan_reason)
            )
            binding.btnSubmit.text = langSession.getPrefsData(
                LanguageConstants.SUBMIT_REQUEST,
                context.getString(R.string.submit_request)
            )
        }


        fun vahan_rcRelease_ativity(context: Context, binding: ActivityRcreleaseBinding) {

            var langSession = LanguageKeySession(context)

            binding.vehicleNumberTv.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_NO_DLYYXX0000,
                context.getString(R.string.vehicle_no_dlyyxx0000)
            )
            binding.vehicleView.text = langSession.getPrefsData(
                LanguageConstants.VIEW_VEHICLE_DETAILS,
                context.getString(R.string.view_vehicle_details)
            )

            binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                LanguageConstants.rc_release,
                context.getString(R.string.rc_release)
            )

            binding.vahanDetailsDuplicateRc.text = langSession.getPrefsData(
                LanguageConstants.RELEASE_DETAILS,
                context.getString(R.string.release_details)
            )
            binding.releaseDate.text = langSession.getPrefsData(
                LanguageConstants.RELEASE_DATE,
                context.getString(R.string.release_date)
            )
            binding.enterReleaseDate.hint = langSession.getPrefsData(
                LanguageConstants.RELEASE_DATE,
                context.getString(R.string.release_date)
            )

            binding.fileRefernceNo.text = langSession.getPrefsData(
                LanguageConstants.FILE_REFERENCE_NO,
                context.getString(R.string.file_reference_no)
            )
            binding.fileRefernceNo.text = langSession.getPrefsData(
                LanguageConstants.FILE_REFERENCE_NO,
                context.getString(R.string.file_reference_no)
            )
            binding.enterFileReferenceNo.hint = langSession.getPrefsData(
                LanguageConstants.FILE_REFERENCE_NO,
                context.getString(R.string.file_reference_no)
            )
            binding.approvedBy.text = langSession.getPrefsData(
                LanguageConstants.APPROVED_BY,
                context.getString(R.string.approved_by)
            )
            binding.enterApprovedBy.hint = langSession.getPrefsData(
                LanguageConstants.APPROVED_BY,
                context.getString(R.string.approved_by)
            )
            binding.btnSubmit.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )
        }

        fun vahan_rcSurrender_ativity(context: Context, binding: ActivityVahanRcSurrenderBinding) {

            var langSession = LanguageKeySession(context)
            binding.vehicleNumberTv.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_NO_DLYYXX0000,
                context.getString(R.string.vehicle_no_dlyyxx0000)
            )
            binding.vehicleView.text = langSession.getPrefsData(
                LanguageConstants.VIEW_VEHICLE_DETAILS,
                context.getString(R.string.view_vehicle_details)
            )

            binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                LanguageConstants.rc_Surrender,
                context.getString(R.string.rc_surrender)
            )

            binding.vahanDetailsDuplicateRc.text = langSession.getPrefsData(
                LanguageConstants.APPLY_FOR_RC_SURRENDER,
                context.getString(R.string.apply_for_rc_surrender)
            )
            binding.vahanRemark.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_REASON,
                context.getString(R.string.vahan_reason)
            )
            binding.remarkTv.hint = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_REASON,
                context.getString(R.string.vahan_reason)
            )
            binding.optionalDetail.text = langSession.getPrefsData(
                LanguageConstants.RP_OPTIONAL_DETAILS,
                context.getString(R.string.optional_details)
            )
            binding.surrenderRc.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_LABEL_RC,
                context.getString(R.string.rc)
            )
            binding.fitnessCertificate.text = langSession.getPrefsData(
                LanguageConstants.FITNESS_CERTIFICATE,
                context.getString(R.string.fitness_certificate)
            )
            binding.permit.text = langSession.getPrefsData(
                LanguageConstants.RC_SURRENDER_PERMIT,
                context.getString(R.string.permit)
            )
            binding.applyTaxExemption.text = langSession.getPrefsData(
                LanguageConstants.APPLYING_FOR_TAX_EXEMPTION,
                context.getString(R.string.applying_for_tax_exemption)
            )
            binding.taxNo.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_YES,
                context.getString(R.string.yes)
            )
            binding.taxYes.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_NO,
                context.getString(R.string.no)
            )
            binding.btnSubmit.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )
            binding.enterRcSeraialNo.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_SERIAL_NO,
                "Enter rc serial no."
            )
            binding.enterFitnessCertificate.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_FITNESS_NO,
                "Enter Fitness certificate no"
            )
            binding.enterPermit.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_PERMIT_NO,
                "Enter permit no"
            )
        }


        fun vahan_checkpostReceiptDetails_ativity(
            context: Context,
            binding: ActivityCheckPostReceiptDetailsBinding
        ) {

            var langSession = LanguageKeySession(context)
            binding.topTitleTv.text = langSession.getPrefsData(
                LanguageConstants.CP_RECEIPT_DETAIL_HEADER,
                context.getString(R.string.checkpost_receipt_details)
            )
            binding.vehicleNumberTxt.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_NO,
                context.getString(R.string.vehicle_no)
            )
            binding.tvOwnerName.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_OWNER_NAME,
                context.getString(R.string.owner_name)
            )
            binding.receiptNumberText.text = langSession.getPrefsData(
                LanguageConstants.lbl_Receipt_No,
                context.getString(R.string.receipt_no)
            )
            binding.paymentDateText.text = langSession.getPrefsData(
                LanguageConstants.paymentDate,
                context.getString(R.string.payment_date)
            )
            binding.vehicleClassTxt.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_CLASS,
                context.getString(R.string.vehicle_class)
            )
            binding.vehcileTypeTxt.text = langSession.getPrefsData(
                LanguageConstants.CP_VEHICLE_TYPE,
                context.getString(R.string.vehicle_type)
            )
            binding.chassisNoTxt.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_CHASSIS_NO,
                context.getString(R.string.vehicle_type)
            )
            binding.taxFromText.text = langSession.getPrefsData(
                LanguageConstants.LBL_TAX_FROM,
                context.getString(R.string.tax_from)
            )
            binding.amountTxt.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_AMOUNT,
                context.getString(R.string.amount)
            )
            binding.paymentModeTxt.text = langSession.getPrefsData(
                LanguageConstants.CP_PAYMENT_MODE,
                context.getString(R.string.payment_mode)
            )
            binding.paymentStatusTxt.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_PAYMENT_STATUS,
                context.getString(R.string.payment_status)
            )

        }

        fun vahanTransferofOwnerShip(context: Context, binding: VahanTransferOwnershipBinding) {

            var langSession = LanguageKeySession(context)

            binding.vehicleNumberTv.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_NO,
                context.getString(R.string.vehicle_no)
            )

            binding.mvvHeader.serviceLabel.text = langSession.getPrefsData(
                LanguageConstants.to_header,
                "Transfer of OwnerShip"
            )

            binding.enterNewOwnerTxt.text = langSession.getPrefsData(
                LanguageConstants.to_newOwner_srNo,
                "New Owner Serial No."
            )
            binding.enterNewOwner.hint = langSession.getPrefsData(
                LanguageConstants.to_newOwner_srNo,
                "New Owner Serial No."
            )

            binding.purposeTxt.text = langSession.getPrefsData(
                LanguageConstants.to_purpose,
                "Purpose"
            )

            binding.ownershipTypeTxt.text = langSession.getPrefsData(
                LanguageConstants.to_ownership_type,
                "Ownership Type"
            )

            binding.newOwnerCategoryTxt.text = langSession.getPrefsData(
                LanguageConstants.to_owner_category,
                "New Owner Category"
            )

            binding.newOwnerNameTxt.text = langSession.getPrefsData(
                LanguageConstants.to_newOwner_name_buyer,
                "New Owner Name(Buyer)"
            )

            binding.newOwnerName.hint = langSession.getPrefsData(
                LanguageConstants.to_newOwner_name_buyer,
                "Enter new Owner Name(Buyer)"
            )

            binding.fatherHusbandNameTxt.text = langSession.getPrefsData(
                LanguageConstants.to_father_name,
                "Father/Husband Name"
            )

            binding.fatherHusbandName.hint = langSession.getPrefsData(
                LanguageConstants.to_father_name,
                "Father/Husband Name"
            )


            binding.saleAmountTxt.text = langSession.getPrefsData(
                LanguageConstants.to_sale_amount,
                "Sale Amount"
            )

            binding.saleAmount.hint = langSession.getPrefsData(
                LanguageConstants.to_sale_amount,
                "Sale Amount"
            )

            binding.saleDateTxt.text = langSession.getPrefsData(
                LanguageConstants.to_sale_date,
                "Sale Date"
            )
            binding.saleDate.hint = langSession.getPrefsData(
                LanguageConstants.to_sale_date,
                "Sale Date"
            )


            binding.mobileNumberTxt.text = langSession.getPrefsData(
                LanguageConstants.to_mobile_buyer,
                "Mobile No. (Buyer)"
            )

            binding.mobileNumber.hint = langSession.getPrefsData(
                LanguageConstants.to_mobile_buyer,
                "Mobile No. (Buyer)"
            )
            binding.panNumberTxt.text = langSession.getPrefsData(
                LanguageConstants.to_pan_number,
                "PAN Number"
            )

            binding.panNumber.hint = langSession.getPrefsData(
                LanguageConstants.to_pan_number,
                "PAN Number"
            )

            binding.emailIdTxt.text = langSession.getPrefsData(
                LanguageConstants.Email_id,
                "Email ID"
            )

            binding.emailId.hint = langSession.getPrefsData(
                LanguageConstants.Email_id,
                "Email ID"
            )

            binding.nextPage.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_NEXT,
                "Next"
            )

            binding.resetPage.text = langSession.getPrefsData(
                LanguageConstants.BTN_RESET,
                "Reset"
            )
        }


        //transfer of ownerdhip two -

        fun vahanTranAddressScreen(context: Context, binding: ActivityChangeOfAddressTooBinding) {

            var langSession = LanguageKeySession(context)

            binding.vehicleNumberTv.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_NO,
                context.getString(R.string.vehicle_no)
            )

            /*
                        binding.mvvHeader.serviceLabel.text = langSession.getPrefsData(
                            LanguageConstants.to_header,
                            "Transfer of OwnerShip")
            */

            binding.newCurrentAddressDetails.text =
                langSession.getPrefsData(
                    LanguageConstants.CURRENT_ADDRESS,
                    context.getString(R.string.current_address)
                )
            binding.houseStreetText.text =
                langSession.getPrefsData(
                    LanguageConstants.HOUSE_NO_AND_STREET_NAME,
                    context.getString(R.string.house_no_and_street_name)
                )

            binding.houseStreetEnter.hint =
                langSession.getPrefsData(
                    LanguageConstants.HOUSE_NO_AND_STREET_NAME,
                    context.getString(R.string.house_no_and_street_name)
                )

            binding.villageTownCity.text =
                langSession.getPrefsData(
                    LanguageConstants.VILLAGE_TOWN_CITY,
                    context.getString(R.string.village_town_city)
                )

            binding.currentVillageTown.hint =
                langSession.getPrefsData(
                    LanguageConstants.VILLAGE_TOWN_CITY,
                    context.getString(R.string.village_town_city)
                )

            binding.landmarkPoliceStation.text =
                langSession.getPrefsData(
                    LanguageConstants.LANDMARK_POLICE_STATION,
                    context.getString(R.string.landmark_police_station)
                )

            binding.currentLandmark.hint =
                langSession.getPrefsData(
                    LanguageConstants.LANDMARK_POLICE_STATION,
                    context.getString(R.string.landmark_police_station)
                )

            binding.pinCode.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_PINCODE,
                    context.getString(R.string.pincode)
                )

            binding.currentPinCode.hint =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_PINCODE,
                    context.getString(R.string.pincode)
                )
            binding.state.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_STATE,
                context.getString(R.string.state)
            )
            binding.distictTxt.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_DISTRICT,
                    context.getString(R.string.district)
                )
            binding.sameAsCurrent.text =
                langSession.getPrefsData(
                    LanguageConstants.SAME_AS_CURRENT_ADDRESS,
                    context.getString(R.string.same_as_current_address)
                )

            binding.permanentAddressDetails.text =
                langSession.getPrefsData(LanguageConstants.PERMANENT_ADDRESS, "Permanent Address")
            binding.perHouseStreetText.text =
                langSession.getPrefsData(
                    LanguageConstants.HOUSE_NO_AND_STREET_NAME,
                    context.getString(R.string.house_no_and_street_name)
                )

            binding.perHouseStreetEnter.hint =
                langSession.getPrefsData(
                    LanguageConstants.HOUSE_NO_AND_STREET_NAME,
                    context.getString(R.string.house_no_and_street_name)
                )

            binding.perVillageTownCity.text =
                langSession.getPrefsData(
                    LanguageConstants.VILLAGE_TOWN_CITY,
                    context.getString(R.string.village_town_city)
                )

            binding.perVillageTown.hint =
                langSession.getPrefsData(
                    LanguageConstants.VILLAGE_TOWN_CITY,
                    context.getString(R.string.village_town_city)
                )

            binding.perLandmarkPoliceStation.text =
                langSession.getPrefsData(
                    LanguageConstants.LANDMARK_POLICE_STATION,
                    context.getString(R.string.landmark_police_station)
                )

            binding.perLandmark.hint =
                langSession.getPrefsData(
                    LanguageConstants.LANDMARK_POLICE_STATION,
                    context.getString(R.string.landmark_police_station)
                )

            binding.perPincode.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_DISTRICT,
                context.getString(R.string.district)
            )

            binding.perEnterPincode.hint =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_PINCODE,
                    context.getString(R.string.pincode)
                )
            binding.perState.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_STATE,
                context.getString(R.string.state)
            )

            binding.distictTxt.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_DISTRICT,
                    context.getString(R.string.district)
                )

            binding.nextPage.text =
                langSession.getPrefsData(LanguageConstants.BTN_DL_SERV_NEXT, "Next")

            binding.previousPage.text =
                langSession.getPrefsData(LanguageConstants.to_btn_previous, "Previous")
        }


        fun vahanMultiLanguageTo(context: Context, binding: AadhaarToAddressBinding) {
            var langSession = LanguageKeySession(context)
            binding.vehicleNumberTv.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_NO,
                context.getString(R.string.vehicle_no)
            )

            /*
                        binding.mvvHeader.serviceLabel.text = langSession.getPrefsData(
                            LanguageConstants.to_header,
                            "Transfer of OwnerShip")
            */

            binding.newCurrentAddressDetails.text =
                langSession.getPrefsData(
                    LanguageConstants.CURRENT_ADDRESS,
                    context.getString(R.string.current_address)
                )
            binding.houseStreetText.text =
                langSession.getPrefsData(
                    LanguageConstants.HOUSE_NO_AND_STREET_NAME,
                    context.getString(R.string.house_no_and_street_name)
                )

            binding.houseStreetEnter.hint =
                langSession.getPrefsData(
                    LanguageConstants.HOUSE_NO_AND_STREET_NAME,
                    context.getString(R.string.house_no_and_street_name)
                )

            binding.villageTownCity.text =
                langSession.getPrefsData(
                    LanguageConstants.VILLAGE_TOWN_CITY,
                    context.getString(R.string.village_town_city)
                )

            binding.currentVillageTown.hint =
                langSession.getPrefsData(
                    LanguageConstants.VILLAGE_TOWN_CITY,
                    context.getString(R.string.village_town_city)
                )

            binding.landmarkPoliceStation.text =
                langSession.getPrefsData(
                    LanguageConstants.LANDMARK_POLICE_STATION,
                    context.getString(R.string.landmark_police_station)
                )

            binding.currentLandmark.hint =
                langSession.getPrefsData(
                    LanguageConstants.LANDMARK_POLICE_STATION,
                    context.getString(R.string.landmark_police_station)
                )

            binding.pinCode.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_PINCODE,
                    context.getString(R.string.pincode)
                )

            binding.currentPinCode.hint =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_PINCODE,
                    context.getString(R.string.pincode)
                )
            binding.state.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_STATE,
                context.getString(R.string.state)
            )
            binding.distictTxt.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_DISTRICT,
                    context.getString(R.string.district)
                )
            binding.sameAsCurrent.text =
                langSession.getPrefsData(
                    LanguageConstants.SAME_AS_CURRENT_ADDRESS,
                    context.getString(R.string.same_as_current_address)
                )

            binding.permanentAddressDetails.text =
                langSession.getPrefsData(LanguageConstants.PERMANENT_ADDRESS, "Permanent Address")
            binding.perHouseStreetText.text =
                langSession.getPrefsData(
                    LanguageConstants.HOUSE_NO_AND_STREET_NAME,
                    context.getString(R.string.house_no_and_street_name)
                )

            binding.perHouseStreetEnter.hint =
                langSession.getPrefsData(
                    LanguageConstants.HOUSE_NO_AND_STREET_NAME,
                    context.getString(R.string.house_no_and_street_name)
                )

            binding.perVillageTownCity.text =
                langSession.getPrefsData(
                    LanguageConstants.VILLAGE_TOWN_CITY,
                    context.getString(R.string.village_town_city)
                )

            binding.perVillageTown.hint =
                langSession.getPrefsData(
                    LanguageConstants.VILLAGE_TOWN_CITY,
                    context.getString(R.string.village_town_city)
                )

            binding.perLandmarkPoliceStation.text =
                langSession.getPrefsData(
                    LanguageConstants.LANDMARK_POLICE_STATION,
                    context.getString(R.string.landmark_police_station)
                )

            binding.perLandmark.hint =
                langSession.getPrefsData(
                    LanguageConstants.LANDMARK_POLICE_STATION,
                    context.getString(R.string.landmark_police_station)
                )

            binding.perPincode.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_DISTRICT,
                context.getString(R.string.district)
            )

            binding.perEnterPincode.hint =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_PINCODE,
                    context.getString(R.string.pincode)
                )
            binding.perState.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_STATE,
                context.getString(R.string.state)
            )

            binding.distictTxt.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_DISTRICT,
                    context.getString(R.string.district)
                )

            binding.nextPage.text =
                langSession.getPrefsData(LanguageConstants.BTN_DL_SERV_NEXT, "Next")

            binding.previousPage.text =
                langSession.getPrefsData(LanguageConstants.to_btn_previous, "Previous")
        }


        fun hillregion(context: Context, hillreg: ActivityHillReligionBinding) {

            var langSession = LanguageKeySession(context)


            hillreg.psl.dlDetails.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DETAILS,
                context.getString(R.string.dl_det)
            )

            hillreg.psl.dmsUploadDoc.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DMS_UPLOAD_DOC,
                context.getString(R.string.dms_upload_doc)
            )

            hillreg.psl.uploadPhotoSignature.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_UPLOAD_PHOTO_SIGN,
                context.getString(R.string.upload_photo_signature)
            )

            hillreg.psl.feeDetails.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_FEE_DETAILS,
                context.getString(R.string.fee_details)
            )

            hillreg.psl.textApp.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_APPOINTMENT_BOOK,
                context.getString(R.string.app_booking)
            )


            hillreg.tvDetailDuplDl.text = langSession.getPrefsData(
                LanguageConstants.endor_to_drive,
                context.getString(R.string.endor_to_drive)
            )

            hillreg.txtAppCategory.text = langSession.getPrefsData(
                LanguageConstants.certificate_number,
                context.getString(R.string.certificate_number)
            )

            hillreg.certificateNumber.hint = langSession.getPrefsData(
                LanguageConstants.enter_certificate_number,
                context.getString(R.string.enter_certificate_number)
            )

            hillreg.txtIssueDate.text = langSession.getPrefsData(
                LanguageConstants.doi,
                context.getString(R.string.issue_date)
            )

            hillreg.txtIssueDateVal.hint = langSession.getPrefsData(
                LanguageConstants.enter_issue_date,
                context.getString(R.string.enter_issue_date)
            )

            hillreg.txtValidUpto.text = langSession.getPrefsData(
                LanguageConstants.valid_to_date,
                context.getString(R.string.valid_to_date)
            )

            hillreg.txtValidTo.hint = langSession.getPrefsData(
                LanguageConstants.valid_to_date,
                context.getString(R.string.valid_to_date)
            )

            hillreg.tvReason.text = langSession.getPrefsData(
                LanguageConstants.issued_by,
                context.getString(R.string.issued_by)
            )

            hillreg.tvNoteOrganDonate.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_NOTE_DETAIL,
                context.getString(R.string.willing_to_donate)
            )

            hillreg.willingToDonate.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_YES,
                context.getString(R.string.yes)
            )

            hillreg.notWillingToDonate.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_NO,
                context.getString(R.string.no)
            )

            hillreg.orgMobNumber.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_EMER_CONT_NO,
                context.getString(R.string.emergency_contact)
            )

//            hillreg.reset.text = langSession.getPrefsData(
//                LanguageConstants.VAHAN_BTN_CANCEL,
//                context.getString(R.string.cancel)
//            )

            hillreg.idNextService.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )

            hillreg.tvCancel.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_CANCEL,
                context.getString(R.string.cancel)
            )

            hillreg.txtViewDetails.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_VIEW_DETAILS,
                context.getString(R.string.view_dl_details)
            )

        }

        fun dlDob(context: Context, dl_dob: ActivitySarthiDobChangeBinding) {

            var langSession = LanguageKeySession(context)

            dl_dob.psl.dlDetails.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DETAILS,
                context.getString(R.string.dl_det)
            )

            dl_dob.psl.dmsUploadDoc.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DMS_UPLOAD_DOC,
                context.getString(R.string.dms_upload_doc)
            )

            dl_dob.psl.uploadPhotoSignature.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_UPLOAD_PHOTO_SIGN,
                context.getString(R.string.upload_photo_signature)
            )

            dl_dob.psl.feeDetails.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_FEE_DETAILS,
                context.getString(R.string.fee_details)
            )

            dl_dob.psl.textApp.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_APPOINTMENT_BOOK,
                context.getString(R.string.app_booking)
            )

            dl_dob.txtViewDetails.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_VIEW_DETAILS,
                context.getString(R.string.view_dl_details)
            )

            dl_dob.changeDobDlTv.text = langSession.getPrefsData(
                LanguageConstants.change_dob_text,
                context.getString(R.string.change_of_dob_dl)
            )

            dl_dob.tvReason.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_REASON,
                context.getString(R.string.reason)
            )

            dl_dob.dobTv.text = langSession.getPrefsData(
                LanguageConstants.LBL_DOB,
                context.getString(R.string.date_of_birth)
            )

            dl_dob.dlDob.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_DOB,
                context.getString(R.string.enter_date_of_birth)
            )

            dl_dob.tvNoteOrganDonate.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_NOTE_DETAIL,
                context.getString(R.string.willing_to_donate)
            )

            dl_dob.willingToDonate.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_YES,
                context.getString(R.string.yes)
            )

            dl_dob.notWillingToDonate.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_NO,
                context.getString(R.string.no)
            )

            dl_dob.orgMobNumber.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_EMER_CONT_NO,
                context.getString(R.string.emergency_contact)
            )

            dl_dob.reset.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_CANCEL,
                context.getString(R.string.cancel)
            )

            dl_dob.idNextService.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )


        }

        fun changeNameInDl(context: Context, cn: ActivityChangeOfNameBinding) {

            var langSession = LanguageKeySession(context)


            cn.psl.dlDetails.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DETAILS,
                context.getString(R.string.dl_det)
            )

            cn.psl.dmsUploadDoc.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DMS_UPLOAD_DOC,
                context.getString(R.string.dms_upload_doc)
            )

            cn.psl.uploadPhotoSignature.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_UPLOAD_PHOTO_SIGN,
                context.getString(R.string.upload_photo_signature)
            )

            cn.psl.feeDetails.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_FEE_DETAILS,
                context.getString(R.string.fee_details)
            )

            cn.psl.textApp.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_APPOINTMENT_BOOK,
                context.getString(R.string.app_booking)
            )

            cn.txtViewDetails.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_VIEW_DETAILS,
                context.getString(R.string.view_dl_details)
            )

            cn.tvReason.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_REASON,
                context.getString(R.string.reason)
            )

            cn.tvLicDetail.text = langSession.getPrefsData(
                LanguageConstants.new_name,
                context.getString(R.string.new_name)
            )

            cn.txtFname.text = langSession.getPrefsData(
                LanguageConstants.first_name,
                context.getString(R.string.first_name)
            )

            cn.fnameVal.hint = langSession.getPrefsData(
                LanguageConstants.PLEASE_ENTER_FIRST_NAME,
                context.getString(R.string.first_name)
            )

            cn.txtMname.text = langSession.getPrefsData(
                LanguageConstants.middle_name,
                context.getString(R.string.middle_name)
            )

            cn.mNameVal.hint = langSession.getPrefsData(
                LanguageConstants.enter_mdl_name,
                context.getString(R.string.enter_middle_name)
            )

            cn.txtLname.text = langSession.getPrefsData(
                LanguageConstants.last_name,
                context.getString(R.string.last_name)
            )

            cn.lNameVal.hint = langSession.getPrefsData(
                LanguageConstants.PLEASE_ENTER_LAST_NAME,
                context.getString(R.string.enter_last_name)
            )

            cn.txtFullName.text = langSession.getPrefsData(
                LanguageConstants.full_name,
                context.getString(R.string.full_name_txt)
            )

            cn.txtFullNameVal.hint = langSession.getPrefsData(
                LanguageConstants.enter_full_name,
                context.getString(R.string.enter_full_name_as_per_record)
            )

            cn.txtRelation.text = langSession.getPrefsData(
                LanguageConstants.RELATION,
                context.getString(R.string.relation_is)
            )

            cn.txtFfname.text = langSession.getPrefsData(
                LanguageConstants.first_name,
                context.getString(R.string.first_name)
            )

            cn.rfnameVal.hint = langSession.getPrefsData(
                LanguageConstants.PLEASE_ENTER_FIRST_NAME,
                context.getString(R.string.first_name)
            )

            cn.txtMdName.text = langSession.getPrefsData(
                LanguageConstants.middle_name,
                context.getString(R.string.middle_name)
            )

            cn.rmNameVal.hint = langSession.getPrefsData(
                LanguageConstants.enter_mdl_name,
                context.getString(R.string.enter_middle_name)
            )

            cn.txtLastName.text = langSession.getPrefsData(
                LanguageConstants.last_name,
                context.getString(R.string.last_name)
            )

            cn.rlNameVal.hint = langSession.getPrefsData(
                LanguageConstants.PLEASE_ENTER_LAST_NAME,
                context.getString(R.string.enter_last_name)
            )

            cn.reset.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_CANCEL,
                context.getString(R.string.cancel)
            )

            cn.idNextService.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )

        }

        fun changeNameInCl(context: Context, cn: ActivityChangeNameClBinding) {

            var langSession = LanguageKeySession(context)

            cn.tvViewDetails.text = langSession.getPrefsData(
                LanguageConstants.view_cl_det,
                context.getString(R.string.view_cl_details)
            )

            cn.tvReason.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_REASON,
                context.getString(R.string.reason)
            )

            cn.tvLicDetail.text = langSession.getPrefsData(
                LanguageConstants.new_name,
                context.getString(R.string.new_name)
            )

            cn.txtFname.text = langSession.getPrefsData(
                LanguageConstants.first_name,
                context.getString(R.string.first_name)
            )

            cn.txtFnameVal.hint = langSession.getPrefsData(
                LanguageConstants.PLEASE_ENTER_FIRST_NAME,
                context.getString(R.string.first_name)
            )

            cn.txtMname.text = langSession.getPrefsData(
                LanguageConstants.middle_name,
                context.getString(R.string.middle_name)
            )

            cn.txtMnameVal.hint = langSession.getPrefsData(
                LanguageConstants.enter_mdl_name,
                context.getString(R.string.enter_middle_name)
            )

            cn.txtLname.text = langSession.getPrefsData(
                LanguageConstants.last_name,
                context.getString(R.string.last_name)
            )

            cn.txtLnameVal.hint = langSession.getPrefsData(
                LanguageConstants.PLEASE_ENTER_LAST_NAME,
                context.getString(R.string.enter_last_name)
            )

            cn.txtFullName.text = langSession.getPrefsData(
                LanguageConstants.full_name,
                context.getString(R.string.full_name_txt)
            )

            cn.txtFullNameVal.hint = langSession.getPrefsData(
                LanguageConstants.enter_full_name,
                context.getString(R.string.enter_full_name_as_per_record)
            )

            cn.txtRelation.text = langSession.getPrefsData(
                LanguageConstants.RELATION,
                context.getString(R.string.relation_is)
            )

            cn.txtFfname.text = langSession.getPrefsData(
                LanguageConstants.first_name,
                context.getString(R.string.first_name)
            )

            cn.txtNameVal.hint = langSession.getPrefsData(
                LanguageConstants.PLEASE_ENTER_FIRST_NAME,
                context.getString(R.string.first_name)
            )

            cn.txtMdName.text = langSession.getPrefsData(
                LanguageConstants.middle_name,
                context.getString(R.string.middle_name)
            )

            cn.txtMdNameVal.hint = langSession.getPrefsData(
                LanguageConstants.enter_mdl_name,
                context.getString(R.string.enter_middle_name)
            )

            cn.txtLastName.text = langSession.getPrefsData(
                LanguageConstants.last_name,
                context.getString(R.string.last_name)
            )

            cn.txtLastNameVal.hint = langSession.getPrefsData(
                LanguageConstants.PLEASE_ENTER_LAST_NAME,
                context.getString(R.string.enter_last_name)
            )

            cn.reset.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_CANCEL,
                context.getString(R.string.cancel)
            )

            cn.idNextService.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )

        }

        fun addressChangeCl(context: Context, cl_coa: ActivityChangeOfAddressClBinding) {

            var langSession = LanguageKeySession(context)

            cl_coa.tvViewDetails.text = langSession.getPrefsData(
                LanguageConstants.view_cl_det,
                context.getString(R.string.view_cl_details)
            )

            cl_coa.tvExistCurrAddress.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_EXIST_CURR_ADDR,
                context.getString(R.string.existing_current_address)
            )
            cl_coa.tvExistPermAddress.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_EXIST_PERM_ADDR,
                context.getString(R.string.existing_permanent_address)
            )
            cl_coa.tvState.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_STATE,
                "State"
            ) + " * "
            cl_coa.dlCurrentAddressStateEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_STATE,
                context.getString(R.string.select_state)
            )
            cl_coa.tvDistrict.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_DISTRICT,
                "District"
            ) + " * "
            cl_coa.dlCurrentAddressDistEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_DISTRICT,
                context.getString(R.string.select_district)
            )
            cl_coa.tvTalukaBlock.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_BLOCK,
                "Taluka / Block"
            ) + " * "
            cl_coa.dlCurrentAddressCityEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_BLOCK,
                context.getString(R.string.select_taluka)
            )
            cl_coa.townRb.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_TOWN,
                context.getString(R.string.town)
            )
            cl_coa.dlSelectVillaTownEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_TOWN,
                context.getString(R.string.select_v_t)
            )
            cl_coa.tvHouseDoorFlat.text = langSession.getPrefsData(
                LanguageConstants.LABEL_HOUSE_FLAT_DOOR,
                context.getString(R.string.house_door_flatno)
            )
            cl_coa.dlSelectHouseNumberEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_HOUS_DOOR_FLAT,
                context.getString(R.string.enter_h_d_f)
            )
            cl_coa.tvStreetLocality.text = langSession.getPrefsData(
                LanguageConstants.LABEL_STREET_LOC_PS,
                context.getString(R.string.street_local_ps)
            )
            cl_coa.dlSelectVillaTownStreetEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_STREE_LOCA_POLIC,
                context.getString(R.string.enter_s_l_p)
            )
            cl_coa.tvLandmark.text = langSession.getPrefsData(
                LanguageConstants.LABEL_LOC_MARK,
                "Location/Landmark (Address 3)"
            ) + " * "
            cl_coa.dlSelectVillaTownLandmarkEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_ENTER_LANDMARK,
                context.getString(R.string.enter_landmark)
            )
            cl_coa.tvPincode.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_PINCODE,
                "Pincode"
            ) + " * "
            cl_coa.dlSelectVillaTownPincodeEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_ENTER_PINCODE,
                context.getString(R.string.enter_pincode)
            )
            cl_coa.headerTitleCurrentAddressDetails.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_NEW_CURR_ADDR_DETAIL,
                context.getString(R.string.new_current_address_details)
            )
            cl_coa.sameAsCurrentAddressCb.text = langSession.getPrefsData(
                LanguageConstants.CHECK_DL_SERV_SAME_CURR_ADDR,
                context.getString(R.string.same_as_curr_add)
            )

            cl_coa.tvNewPermAddrDetail.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_NEW_PERM_ADDR,
                context.getString(R.string.perm_add_det)
            )
            cl_coa.tvNewPermAddrDetail.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_NEW_PERM_ADDR,
                context.getString(R.string.perm_add_det)
            )
            cl_coa.tvStateNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_STATE,
                "State"
            ) + " * "
            cl_coa.dlPermanentAddressStateEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_STATE,
                context.getString(R.string.select_state)
            )

            cl_coa.tvDistrictNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_DISTRICT,
                "District"
            ) + " * "
            cl_coa.dlPermanentAddressDistEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_DISTRICT,
                context.getString(R.string.select_district)
            )
            cl_coa.tvTalukaBlockNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_BLOCK,
                "Taluka / Block"
            ) + " * "
            cl_coa.dlPermanentAddressCityEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_BLOCK,
                context.getString(R.string.select_taluka)
            )
            cl_coa.dlPermanentVillageRb.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_VILLAGE,
                context.getString(R.string.village)
            )
            cl_coa.dlPermanentTownRb.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_TOWN,
                context.getString(R.string.taluka)
            )
            cl_coa.dlPermanentSelectVillaTownEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_TOWN,
                context.getString(R.string.select_v_t)
            )
            cl_coa.tvHouseDoorNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_HOUSE_FLAT_DOOR,
                context.getString(R.string.house_door_flatno)
            )
            cl_coa.dlParmanentHouseNumberEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_HOUS_DOOR_FLAT,
                context.getString(R.string.enter_h_d_f)
            )
            cl_coa.tvStreetLocalityNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_STREET_LOC_PS,
                context.getString(R.string.street_local_ps)
            )
            cl_coa.dlParmanentVillaTownStreetEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_STREE_LOCA_POLIC,
                context.getString(R.string.enter_s_l_p)
            )
            cl_coa.tvLandmarkNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_LOC_MARK,
                "Location/Landmark (Address 3)"
            ) + " * "
            cl_coa.dlParmanentVillaTownLandmarkEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_ENTER_LANDMARK,
                context.getString(R.string.enter_landmark)
            )
            cl_coa.tvPincodeNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_PINCODE,
                "Pincode"
            ) + " * "
            cl_coa.dlParmanentVillaTownPincodeEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_ENTER_PINCODE,
                context.getString(R.string.enter_pincode)
            )
            cl_coa.submitRequest.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.next)
            )
            cl_coa.tvNewCurrAddrDetail.text = langSession.getPrefsData(
                LanguageConstants.CURRENT_ADD_DETAILS,
                context.getString(R.string.current_address_details)
            )

            cl_coa.villageRb.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_VILLAGE,
                context.getString(R.string.village)
            )

            cl_coa.submitRequest.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.next)
            )


        }

        fun duplicateCl(context: Context, cl_dup: ActivityDuplicateClBinding) {

            var langSession = LanguageKeySession(context)

            cl_dup.tvViewDetails.text = langSession.getPrefsData(
                LanguageConstants.view_cl_det,
                context.getString(R.string.view_cl_details)
            )

            cl_dup.dupdlOptional.hint = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_REASON,
                context.getString(R.string.enter_reason_to_duplicate_cl)
            )

            cl_dup.tvReason.text = langSession.getPrefsData(
                LanguageConstants.reason_apply_dup_cl,
                context.getString(R.string.reason_to_duplicate_cl)
            )

            cl_dup.reset.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_CANCEL,
                context.getString(R.string.cancel)
            )

            cl_dup.idNextService.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )
        }

        fun renewalCl(context: Context, cl_renewal: ActivityRenewalClBinding) {

            var langSession = LanguageKeySession(context)

            cl_renewal.tvViewDetails.text = langSession.getPrefsData(
                LanguageConstants.view_cl_det,
                context.getString(R.string.view_cl_details)
            )

            cl_renewal.tvReason.text = langSession.getPrefsData(
                LanguageConstants.reason_apply_dup_cl,
                context.getString(R.string.renewal_cl_app)
            )

            cl_renewal.idCancelService.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_CANCEL,
                context.getString(R.string.cancel)
            )

            cl_renewal.idNextService.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )
        }

        fun newClOne(context: Context, cl_one: ActivityNewClOneBinding) {

            var langSession = LanguageKeySession(context)

            /*cl_one.stateRto.text = langSession.getPrefsData(
                LanguageConstants.select_state_rto,
                context.getString(R.string.state_rto)
            )*/

            cl_one.txtReqSubmit.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_STATE,
                "State"
            ) + " * "

            cl_one.txtReqSubmitRto.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_RTO,
                "RTO Name"
            ) + " * "

            cl_one.txtappdetails.text = langSession.getPrefsData(
                LanguageConstants.personal_details,
                context.getString(R.string.personal_details)
            )

            cl_one.txtApplicantName.text = langSession.getPrefsData(
                LanguageConstants.first_name,
                "First Name"
            ) + " * "

            cl_one.etApplicantName.hint = langSession.getPrefsData(
                LanguageConstants.PLEASE_ENTER_FIRST_NAME,
                context.getString(R.string.enter_first_name)
            )

            cl_one.txtApplicantmdlName.text = langSession.getPrefsData(
                LanguageConstants.middle_name,
                context.getString(R.string.middle_name)
            )

            cl_one.etApplicantmdlName.hint = langSession.getPrefsData(
                LanguageConstants.enter_mdl_name,
                context.getString(R.string.enter_middle_name)
            )

            cl_one.txtApplicantlastName.text = langSession.getPrefsData(
                LanguageConstants.last_name,
                "Last Name"
            )

            cl_one.etApplicantlastName.hint = langSession.getPrefsData(
                LanguageConstants.PLEASE_ENTER_LAST_NAME,
                context.getString(R.string.enter_last_name)
            )

            cl_one.txtRelation.text = langSession.getPrefsData(
                LanguageConstants.RELATION,
                context.getString(R.string.relation)
            )

            cl_one.txtrelfname.text = langSession.getPrefsData(
                LanguageConstants.first_name,
                "First Name"
            ) + " * "

            cl_one.txtrelfnameval.hint = langSession.getPrefsData(
                LanguageConstants.PLEASE_ENTER_FIRST_NAME,
                context.getString(R.string.enter_first_name)
            )

            cl_one.txtrelmname.text = langSession.getPrefsData(
                LanguageConstants.middle_name,
                context.getString(R.string.middle_name)
            )

            cl_one.txtrelmnameval.hint = langSession.getPrefsData(
                LanguageConstants.enter_mdl_name,
                context.getString(R.string.enter_middle_name)
            )

            cl_one.txtrellname.text = langSession.getPrefsData(
                LanguageConstants.last_name,
                "Last Name"
            )

            cl_one.txtrellnameval.hint = langSession.getPrefsData(
                LanguageConstants.PLEASE_ENTER_LAST_NAME,
                context.getString(R.string.enter_last_name)
            )

            cl_one.txtGender.text = langSession.getPrefsData(
                LanguageConstants.appl_gender,
                context.getString(R.string.gender)
            ) + " * "

            cl_one.maleRb.text = langSession.getPrefsData(
                LanguageConstants.appl_male,
                context.getString(R.string.male)
            )
            cl_one.femaleRb.text = langSession.getPrefsData(
                LanguageConstants.appl_female,
                context.getString(R.string.female)
            )
            cl_one.transgenderRb.text = langSession.getPrefsData(
                LanguageConstants.appl_trans,
                context.getString(R.string.transgender)
            )

            cl_one.txtDob.text = langSession.getPrefsData(
                LanguageConstants.LBL_DOB,
                context.getString(R.string.dob_txt)
            ) + " * "

//            cl_one.dlDob.text = langSession.getPrefsData(
//                LanguageConstants.EDIT_DL_SERV_DOB,
//                "Enter Date of Birth"
//            )

            cl_one.txtBirthPlace.text = langSession.getPrefsData(
                LanguageConstants.birth_place,
                "Birth Place"
            ) + " * "

            cl_one.txtReligion.text = langSession.getPrefsData(
                LanguageConstants.appl_religion,
                "Religion"
            ) + " * "

            cl_one.txtEducationQ.text = langSession.getPrefsData(
                LanguageConstants.education_qualification,
                "Education Qualification"
            ) + " * "

            cl_one.txtBloodGroup.text = langSession.getPrefsData(
                LanguageConstants.BLOOD_GROUP,
                "Blood Group"
            ) + " * "

            cl_one.txtPhoneNo.text = langSession.getPrefsData(
                LanguageConstants.phone_number,
                context.getString(R.string.phone_number1)
            )

            cl_one.etPhoneNo.hint = langSession.getPrefsData(
                LanguageConstants.enter_phone_number,
                context.getString(R.string.enter_phone_no)
            )

            cl_one.txtEmailId.text = langSession.getPrefsData(
                LanguageConstants.Email_id,
                context.getString(R.string.email_id)
            )

            cl_one.etEmailId.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_EMAIL,
                context.getString(R.string.enter_email)
            )

            cl_one.txtMobileNo.text = langSession.getPrefsData(
                LanguageConstants.EDIT_MOBILE_NO,
                "Mobile No."
            ) + " * "

            cl_one.etMobileNo.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_MOB_NO,
                context.getString(R.string.enter_mobile_number_hint)
            )

            cl_one.txtAltMobileNo.text = langSession.getPrefsData(
                LanguageConstants.alt_mob_number,
                context.getString(R.string.alt_mobile_no)
            )

            cl_one.etAltMobileNo.hint = langSession.getPrefsData(
                LanguageConstants.enter_alt_mob_number,
                context.getString(R.string.enter_alt_mobile_number_hint)
            )
            cl_one.txtIdentificationMark1.text = langSession.getPrefsData(
                LanguageConstants.MARK_ONE,
                "Identification Mark 1"
            )

            cl_one.txtIdentificationMark2.text = langSession.getPrefsData(
                LanguageConstants.MARK_TWO,
                "Identification Mark 2"
            )

            cl_one.etIdentificationMark1.hint = langSession.getPrefsData(
                LanguageConstants.MARK_TWO,
                context.getString(R.string.enter_identification_mark_1)
            )
            cl_one.etIdentificationMark2.hint = langSession.getPrefsData(
                LanguageConstants.MARK_TWO,
                context.getString(R.string.enter_identification_mark_1)
            )

            cl_one.btnNext.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_NEXT,
                context.getString(R.string.next)
            )

        }

        fun newClTwo(context: Context, cl_coa: ActivityNewClTwoBinding) {

            var langSession = LanguageKeySession(context)


            cl_coa.tvExistCurrAddress.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_EXIST_CURR_ADDR,
                context.getString(R.string.existing_current_address)
            )
            cl_coa.tvExistPermAddress.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_EXIST_PERM_ADDR,
                context.getString(R.string.existing_permanent_address)
            )
            cl_coa.tvState.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_STATE,
                "State"
            ) + " * "
            cl_coa.dlCurrentAddressStateEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_STATE,
                context.getString(R.string.select_state)
            )
            cl_coa.tvDistrict.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_DISTRICT,
                "District"
            ) + " * "

            cl_coa.dlCurrentAddressDistEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_DISTRICT,
                context.getString(R.string.select_district)
            )
            cl_coa.tvTalukaBlock.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_BLOCK,
                "Taluka / Block"
            ) + " * "

            cl_coa.dlCurrentAddressCityEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_BLOCK,
                context.getString(R.string.select_taluka)
            )
            cl_coa.townRb.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_TOWN,
                context.getString(R.string.town)
            )
            cl_coa.dlSelectVillaTownEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_TOWN,
                context.getString(R.string.select_v_t)
            )
            cl_coa.tvHouseDoorFlat.text = langSession.getPrefsData(
                LanguageConstants.LABEL_HOUSE_FLAT_DOOR,
                context.getString(R.string.house_door_flatno)
            )
            cl_coa.dlSelectHouseNumberEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_HOUS_DOOR_FLAT,
                context.getString(R.string.enter_h_d_f)
            )
            cl_coa.tvStreetLocality.text = langSession.getPrefsData(
                LanguageConstants.LABEL_STREET_LOC_PS,
                context.getString(R.string.street_local_ps)
            )
            cl_coa.dlSelectVillaTownStreetEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_STREE_LOCA_POLIC,
                context.getString(R.string.enter_s_l_p)
            )
            cl_coa.tvLandmark.text = langSession.getPrefsData(
                LanguageConstants.LABEL_LOC_MARK,
                "Location/Landmark (Address 3)"
            ) + " * "

            cl_coa.dlSelectVillaTownLandmarkEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_ENTER_LANDMARK,
                context.getString(R.string.enter_landmark)
            )
            cl_coa.tvPincode.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_PINCODE,
                "Pincode"
            ) + " * "

            cl_coa.dlSelectVillaTownPincodeEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_ENTER_PINCODE,
                context.getString(R.string.enter_pincode)
            )
            cl_coa.headerTitleCurrentAddressDetails.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_NEW_CURR_ADDR_DETAIL,
                context.getString(R.string.new_current_address_details)
            )
            cl_coa.sameAsCurrentAddressCb.text = langSession.getPrefsData(
                LanguageConstants.CHECK_DL_SERV_SAME_CURR_ADDR,
                context.getString(R.string.same_as_curr_add)
            )

            cl_coa.tvNewPermAddrDetail.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_NEW_PERM_ADDR,
                context.getString(R.string.perm_add_det)
            )
            cl_coa.tvNewPermAddrDetail.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_NEW_PERM_ADDR,
                context.getString(R.string.perm_add_det)
            )
            cl_coa.tvStateNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_STATE,
                "State"
            ) + " * "

            cl_coa.dlPermanentAddressStateEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_STATE,
                context.getString(R.string.select_state)
            )

            cl_coa.tvDistrictNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_DISTRICT,
                "District"
            ) + " * "

            cl_coa.dlPermanentAddressDistEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_DISTRICT,
                context.getString(R.string.select_district)
            )
            cl_coa.tvTalukaBlockNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_BLOCK,
                "Taluka / Block"
            ) + " * "

            cl_coa.dlPermanentAddressCityEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_BLOCK,
                context.getString(R.string.select_taluka)
            )
            cl_coa.dlPermanentVillageRb.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_VILLAGE,
                context.getString(R.string.village)
            )
            cl_coa.dlPermanentTownRb.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_TOWN,
                context.getString(R.string.taluka)
            )
            cl_coa.dlPermanentSelectVillaTownEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_TOWN,
                context.getString(R.string.select_v_t)
            )
            cl_coa.tvHouseDoorNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_HOUSE_FLAT_DOOR,
                context.getString(R.string.house_door_flatno)
            )
            cl_coa.dlParmanentHouseNumberEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_HOUS_DOOR_FLAT,
                context.getString(R.string.enter_h_d_f)
            )
            cl_coa.tvStreetLocalityNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_STREET_LOC_PS,
                context.getString(R.string.street_local_ps)
            )
            cl_coa.dlParmanentVillaTownStreetEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_STREE_LOCA_POLIC,
                context.getString(R.string.enter_s_l_p)
            )
            cl_coa.tvLandmarkNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_LOC_MARK,
                "Location/Landmark (Address 3)"
            ) + " * "

            cl_coa.dlParmanentVillaTownLandmarkEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_ENTER_LANDMARK,
                context.getString(R.string.enter_landmark)
            )
            cl_coa.tvPincodeNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_PINCODE,
                "Pincode"
            ) + " * "

            cl_coa.dlParmanentVillaTownPincodeEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_ENTER_PINCODE,
                context.getString(R.string.enter_pincode)
            )
            cl_coa.submitRequest.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.next)
            )
            cl_coa.tvNewCurrAddrDetail.text = langSession.getPrefsData(
                LanguageConstants.CURRENT_ADD_DETAILS,
                context.getString(R.string.current_address_details)
            )

            cl_coa.villageRb.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_VILLAGE,
                context.getString(R.string.village)
            )

            cl_coa.submitRequest.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_NEXT,
                context.getString(R.string.next)
            )

        }

        fun newClThree(context: Context, clf: ActivityNewClThreeBinding) {

            var langSession = LanguageKeySession(context)


            clf.txtFirstAidDetails.text = langSession.getPrefsData(
                LanguageConstants.first_aid_Details,
                context.getString(R.string.first_aid_details)
            )

            clf.txtFaIssuingInstName.text = langSession.getPrefsData(
                LanguageConstants.fa_issuing_name,
                "FA Issuing Institution Name"
            ) + " * "

            clf.etFaIssuingInstName.hint = langSession.getPrefsData(
                LanguageConstants.enter_in,
                context.getString(R.string.institute_name)
            )

            clf.txtCertificationNo.text = langSession.getPrefsData(
                LanguageConstants.certification_number,
                "Certification No."
            ) + " * "

            clf.etCertificationNo.hint = langSession.getPrefsData(
                LanguageConstants.enter_certification_no,
                context.getString(R.string.enter_certification_no)
            )

            clf.txtIssuedPlace.text = langSession.getPrefsData(
                LanguageConstants.place_of_issued,
                "Place of Issued"
            ) + " * "

            clf.etIssuedPlace.hint = langSession.getPrefsData(
                LanguageConstants.enter_place_issue,
                context.getString(R.string.enter_place_of_issued)
            )

            clf.txtIssueDate.text = langSession.getPrefsData(
                LanguageConstants.issue_date,
                "Issue Date"
            ) + " * "

            clf.txtPermanent.text = langSession.getPrefsData(
                LanguageConstants.is_it_perm,
                context.getString(R.string.is_it_permanent)
            )

            clf.maleRb.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_YES,
                context.getString(R.string.yes)
            )
            clf.femaleRb.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_NO,
                context.getString(R.string.no)
            )
            clf.txtMedicalFitnessDetails.text = langSession.getPrefsData(
                LanguageConstants.medical_fitt_details,
                context.getString(R.string.medical_fitness_details)
            )
            clf.txtFitnessCertNo.text = langSession.getPrefsData(
                LanguageConstants.fitness_Cert_no,
                "Fitness Certificate No."
            ) + " * "
            clf.etFitnessCertNo.hint = langSession.getPrefsData(
                LanguageConstants.enter_fitness_certificate,
                context.getString(R.string.enter_fitness_cert_no)
            )
            clf.txtDoctorName.text = langSession.getPrefsData(
                LanguageConstants.doc_name,
                "Doctor Name"
            ) + " * "

            clf.etDoctorName.hint = langSession.getPrefsData(
                LanguageConstants.enter_doc_name,
                context.getString(R.string.enter_doc_name)
            )

            clf.txtDoctorRegNo.text = langSession.getPrefsData(
                LanguageConstants.doctor_registeration,
                context.getString(R.string.doc_reg_no)
            )

            clf.etDoctorRegNo.hint = langSession.getPrefsData(
                LanguageConstants.enter_doc_reg_no,
                context.getString(R.string.reg_num_hint)
            )

            clf.txtClinicName.text = langSession.getPrefsData(
                LanguageConstants.clinic_name_place,
                "Clinic Name and Place"
            ) + " * "

            clf.etClinicName.hint = langSession.getPrefsData(
                LanguageConstants.enter_clinic_np,
                context.getString(R.string.enter_clinic_name_place)
            )

            clf.txtMedicalIssueDate.text = langSession.getPrefsData(
                LanguageConstants.issue_date,
                "Issue Date"
            ) + " * "

            clf.medicalIssueDate.text = langSession.getPrefsData(
                LanguageConstants.enter_issue_date,
                context.getString(R.string.enter_issue_date)
            )

            clf.txtDeclaration.text = langSession.getPrefsData(
                LanguageConstants.declaration,
                context.getString(R.string.declaration)
            )

            clf.willingToDonate.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_NOTE_DETAIL,
                context.getString(R.string.willing_to_donate)
            )
            clf.declare.text = langSession.getPrefsData(
                LanguageConstants.cl_submit_dec,
                context.getString(R.string.cl_declaration)
            )
            clf.btnSubmit.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )

        }

        fun submitCl(context: Context, st: ActivityNewClSubmitScreenBinding) {

            var langSession = LanguageKeySession(context)

            st.saveScreen.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_SAVE_IMAGE,
                context.getString(R.string.save_as_image)
            )

            st.saveContinueToNext.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_NEXT,
                context.getString(R.string.next)
            )

        }

        fun clDetails(context: Context, binding: ActivityClDetailsBinding) {

            var langSession = LanguageKeySession(context)

            binding.tvApplnDetail.text = langSession.getPrefsData(
                LanguageConstants.personal_details,
                context.getString(R.string.personal_details)
            )

            binding.txtName.text = langSession.getPrefsData(
                LanguageConstants.Name_text,
                context.getString(R.string.name)
            )

            binding.txtFatherName.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_FATHER_NAME,
                context.getString(R.string.father_name)
            )

            binding.txtMobNum.text = langSession.getPrefsData(
                LanguageConstants.EDIT_MOBILE_NO,
                context.getString(R.string.mobile_no)
            )

            binding.txtBlood.text = langSession.getPrefsData(
                LanguageConstants.BLOOD_GROUP,
                context.getString(R.string.blood_group)
            )

            binding.txtAdd.text = langSession.getPrefsData(
                LanguageConstants.address,
                context.getString(R.string.address)
            )

            binding.tvLicDetail.text = langSession.getPrefsData(
                LanguageConstants.licence_details,
                context.getString(R.string.licence_details)
            )

            binding.txtLicNum.text = langSession.getPrefsData(
                LanguageConstants.licence_details,
                context.getString(R.string.conductor_driving_license_numb)
            )

            binding.txtLicValidity.text = langSession.getPrefsData(
                LanguageConstants.validity_nt,
                context.getString(R.string.validity)
            )

            binding.txtDoi.text = langSession.getPrefsData(
                LanguageConstants.issue_date,
                context.getString(R.string.doi)
            )

            binding.txtDuration.text = langSession.getPrefsData(
                LanguageConstants.stay_duration,
                "Duration of stay at present Address"
            ) + " * "

            binding.txtYear.hint = langSession.getPrefsData(
                LanguageConstants.year_txt,
                context.getString(R.string.year)
            )

            binding.txtMonth.hint = langSession.getPrefsData(
                LanguageConstants.month_txt,
                context.getString(R.string.month)
            )

            binding.tvState.text = langSession.getPrefsData(
                LanguageConstants.mother_name,
                "Mother Name"
            )

            binding.edMotherName.hint = langSession.getPrefsData(
                LanguageConstants.enter_mother_name,
                context.getString(R.string.enter_mother_name)
            )

            binding.tvMarrStatus.text = langSession.getPrefsData(
                LanguageConstants.mar_status,
                "Marital Status"
            ) + " * "

            binding.tvRelig.text = langSession.getPrefsData(
                LanguageConstants.appl_religion,
                "Religion"
            ) + " * "

            binding.tvBp.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_BIRTH_PLACE,
                "Birth Place"
            ) + " * "

            binding.editPlaceOfBirth.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_ENTER_BIRTH_PLAC,
                context.getString(R.string.enterbirthplace)
            )

            binding.tvCategory.text = langSession.getPrefsData(
                LanguageConstants.category,
                "Category"
            ) + " * "

            binding.tvPs.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_POLICE_STATION,
                "Police Station"
            ) + " * "

            binding.tvCriminal.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_POLICE_STATION,
                "Criminal History"
            ) + " * "

            binding.btnReset.text = langSession.getPrefsData(
                LanguageConstants.BUTTON_CANCEL,
                context.getString(R.string.cancel)
            )

            binding.btnSubmit.text = langSession.getPrefsData(
                LanguageConstants.BUTTON_PROCEED,
                context.getString(R.string.proceed)
            )
        }

        fun clMainDetails(context: Context, binding: ActivityClDetailsTopBinding) {

            var langSession = LanguageKeySession(context)

            binding.tvPersonalInfoTitle.text = langSession.getPrefsData(
                LanguageConstants.personal_details,
                context.getString(R.string.personal_details)
            )

            binding.tvDlHolderName.text = langSession.getPrefsData(
                LanguageConstants.Name_text,
                context.getString(R.string.name)
            )

            binding.tvDlDob.text = langSession.getPrefsData(
                LanguageConstants.LBL_DOB,
                context.getString(R.string.dob)
            )

            binding.tvPermAddr.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_PERMN_ADDR,
                context.getString(R.string.permanent_address)
            )

            binding.tvDlInfoTitle.text = langSession.getPrefsData(
                LanguageConstants.con_lic_info,
                context.getString(R.string.coi)
            )

            binding.tvNtValidUpto.text = langSession.getPrefsData(
                LanguageConstants.validity_nt,
                context.getString(R.string.validity)
            )

            binding.tvIssueAuthority.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_ISSUE_AUTHORITY,
                context.getString(R.string.issue_authority)
            )

            binding.tvLastEndorRto.text = langSession.getPrefsData(
                EchallanLanguageConstants.LABEL_CHALLAN_PAY_STATUS,
                context.getString(R.string.status)
            )

            binding.tvLastEndorRto.text = langSession.getPrefsData(
                EchallanLanguageConstants.LABEL_CHALLAN_PAY_STATUS,
                context.getString(R.string.status)
            )

            binding.nextRequest.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_CLOSE,
                context.getString(R.string.close)
            )

        }

        fun clRtoSelect(context: Context, binding: ActivityClRtoSelectBinding) {

            var langSession = LanguageKeySession(context)

            binding.txtReqSubmit.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_REQ_SUB_STATE,
                context.getString(R.string.current_state)
            )

            binding.txtReqSubmitRto.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_REQ_SUB_RTO,
                context.getString(R.string.current_rto)
            )

            binding.txtServiceCancel.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_CANCEL,
                context.getString(R.string.cancel)
            )
            binding.txtServiceSubmit.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_NEXT,
                context.getString(R.string.next)
            )

        }

        fun clSearch(context: Context, binding: ActivityClServicesMsBinding) {

            var langSession = LanguageKeySession(context)

            binding.btnMyVehicleTwo.text = langSession.getPrefsData(
                LanguageConstants.enter_con_lic_number,
                context.getString(R.string.enter_conductor_driving_license_number)
            )

            binding.tvDlNo.text = langSession.getPrefsData(
                LanguageConstants.conductor_licence_no,
                context.getString(R.string.conductor_driving_license_number)
            )

            binding.clNumber.hint = langSession.getPrefsData(
                LanguageConstants.enter_con_lic_number,
                context.getString(R.string.enter_conductor_driving_license_number)
            )

            binding.dlDob.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_DOB,
                context.getString(R.string.enter_date_of_birth)
            )

            binding.chassiNumber.text = langSession.getPrefsData(
                LanguageConstants.LBL_DOB,
                context.getString(R.string.dob)
            )

            binding.btnReset.text = langSession.getPrefsData(
                LanguageConstants.BTN_RESET,
                context.getString(R.string.reset)
            )

            binding.btnSubmit.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )

        }

        fun clMobile(context: Context, binding: ActivityMobileOtpScreenBinding) {

            var langSession = LanguageKeySession(context)

            binding.tvDlNo.text = langSession.getPrefsData(
                LanguageConstants.conductor_licence_no,
                context.getString(R.string.conductor_driving_license_number)
            )

            binding.txtMobNumber.text = langSession.getPrefsData(
                LanguageConstants.EDIT_MOBILE_NO,
                context.getString(R.string.mobile_no)
            )

            binding.mobNumber.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_MOB_NO,
                context.getString(R.string.enter_mobile_number_hint)
            )

            binding.agreeTermCond.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_TERMS_COND,
                context.getString(R.string.agree_terms_cond)
            )

            binding.resetButton.text = langSession.getPrefsData(
                LanguageConstants.BTN_RESET,
                context.getString(R.string.reset)
            )
            binding.generateOtp.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_GEN_OTP,
                context.getString(R.string.generate_otp)
            )
        }

        fun clDocumentUpload(context: Context, dms: ActivityClDocumentsUploadBinding) {
            var langSession = LanguageKeySession(context)


            dms.psl.dlDet.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DETAILS,
                context.getString(R.string.dl_det)
            )

            dms.psl.dmsUploadDoc.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DMS_UPLOAD_DOC,
                context.getString(R.string.dms_upload_doc)
            )

            dms.psl.uploadPhotoSignature.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_UPLOAD_PHOTO_SIGN,
                context.getString(R.string.upload_photo_signature)
            )

            dms.psl.feeDetails.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_FEE_DETAILS,
                context.getString(R.string.fee_details)
            )

            dms.psl.textApp.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_APPOINTMENT_BOOK,
                context.getString(R.string.app_booking)
            )


            dms.skippedUploadDoc.text =
                langSession.getPrefsData(
                    LanguageConstants.BTN_DL_SERV_NEXT,
                    context.getString(R.string.next)
                )

            dms.tvApplnNo.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_APPL_NO,
                    context.getString(R.string.app_number)
                )
            dms.tvApplnDetail.text =
                langSession.getPrefsData(
                    LanguageConstants.TITLE_DL_SERV_APPLICANT_DETAIL,
                    context.getString(R.string.applicant_details)
                )
            dms.tvApplnDate.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_APPL_DATE,
                    context.getString(R.string.app_date)
                )
            dms.tvName.text = langSession.getPrefsData(
                LanguageConstants.LABEL_NAME,
                context.getString(R.string.your_name)
            )
            dms.tvSonDaughWife.text = langSession.getPrefsData(
                LanguageConstants.LABEL_SDF,
                context.getString(R.string.sdo_of)
            )
            dms.textView.text =
                langSession.getPrefsData(
                    LanguageConstants.TITLE_DL_SERV_UPLOAD_REQ_DOC,
                    context.getString(R.string.upload)
                )
            dms.textView2.text =
                langSession.getPrefsData(
                    LanguageConstants.TITLE_DL_SERV_ALLOW_FILE_SIZE,
                    context.getString(R.string.allow_file_types)
                )
            dms.uploadDocuments.text =
                langSession.getPrefsData(
                    LanguageConstants.BTN_DL_SERV_UPLOAD_DOC,
                    context.getString(R.string.upload_doc)
                )
            dms.tvDob.text = langSession.getPrefsData(
                LanguageConstants.LBL_DOB,
                context.getString(R.string.dob)
            )

        }

        fun clPhotoSignature(context: Context, ps: ActivityClPhotoSignatureBinding) {
            var langSession = LanguageKeySession(context)

            ps.psl.dlDet.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DETAILS,
                context.getString(R.string.dl_det)
            )

            ps.psl.dmsUploadDoc.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DMS_UPLOAD_DOC,
                context.getString(R.string.dms_upload_doc)
            )

            ps.psl.uploadPhotoSignature.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_UPLOAD_PHOTO_SIGN,
                context.getString(R.string.upload_photo_signature)
            )

            ps.psl.feeDetails.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_FEE_DETAILS,
                context.getString(R.string.fee_details)
            )

            ps.psl.appBooking.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_APPOINTMENT_BOOK,
                context.getString(R.string.app_booking)
            )

            ps.skipped.text =
                langSession.getPrefsData(
                    LanguageConstants.BTN_DL_SERV_NEXT,
                    context.getString(R.string.next)
                )

            ps.tvApplnDetail.text =
                langSession.getPrefsData(
                    LanguageConstants.TITLE_DL_SERV_APPLICANT_DETAIL,
                    context.getString(R.string.applicant_details)
                )
            ps.tvApplnNo.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_APPL_NO,
                    context.getString(R.string.app_number)
                )
            ps.tvApplnDate.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_APPL_DATE,
                    context.getString(R.string.application_date)
                )
            ps.tvName.text = langSession.getPrefsData(
                LanguageConstants.LABEL_NAME,
                context.getString(R.string.application_date)
            )
            ps.relationName.text = langSession.getPrefsData(
                LanguageConstants.LABEL_SDF,
                context.getString(R.string.sdo_of)
            )
            ps.tvDob.text = langSession.getPrefsData(
                LanguageConstants.LBL_DOB,
                context.getString(R.string.dob)
            )
            ps.tvRto.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_RTO,
                context.getString(R.string.rto)
            )
            ps.tvInstruction.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_INSTRUCTIONS,
                    context.getString(R.string.instructions)
                )
            ps.tvNoteCapturePhoto.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_INSTRUCTIONS_ONE,
                    context.getString(R.string.step1)
                )
            ps.tvNoteUplodPicSign.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_INSTRUCTIONS_THREE,
                    context.getString(R.string.step3)
                )
            ps.tvNoteUplodSign.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_INSTRUCTIONS_TWO,
                    context.getString(R.string.step2)
                )
            ps.tvSpecPhotoSign.text = langSession.getPrefsData(
                LanguageConstants.LABEL_SPEC_PS,
                context.getString(R.string.spec_ps)
            )
            ps.tvNotePhotoDimen.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_PHOTO_DIMENSIONS,
                    context.getString(R.string.val_one)
                )
            ps.tvNoteWarning.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_UPLOAD_CLEAR_PHOTO,
                    context.getString(R.string.val_two)
                )
            ps.titleUplodPicSign.text =
                langSession.getPrefsData(
                    LanguageConstants.LOGO_DL_UPLOAD_PHOTO_SIGN,
                    context.getString(R.string.upload_photo_signature)
                )
            ps.tvApplicPhoto.text = langSession.getPrefsData(
                LanguageConstants.LABEL_APP_PHOTO,
                context.getString(R.string.applicant_photo)
            )

            ps.tvApplicCapture.text = langSession.getPrefsData(
                LanguageConstants.LABEL_CAPTURE,
                context.getString(R.string.capture)
            )
            ps.tvApplicGallary.text = langSession.getPrefsData(
                LanguageConstants.LABEL_GALLERY,
                context.getString(R.string.gallery)
            )
            ps.tvApplicSignCapt.text = langSession.getPrefsData(
                LanguageConstants.LABEL_CAPTURE,
                context.getString(R.string.capture)
            )
            ps.tvApplicSignGally.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_GALLERY,
                    context.getString(R.string.gallery)
                )
            ps.uploadPhotosAndSign.text =
                langSession.getPrefsData(
                    LanguageConstants.LOGO_DL_UPLOAD_PHOTO_SIGN,
                    context.getString(R.string.upload_photo_signature)
                )

        }

        fun clSlotBooking(context: Context, slot: ActivityClSotsBinding) {
            var langSession = LanguageKeySession(context)

            slot.psl.dlDet.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DETAILS,
                context.getString(R.string.dl_det)
            )

            slot.psl.dmsUploadDoc.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DMS_UPLOAD_DOC,
                context.getString(R.string.dms_upload_doc)
            )

            slot.psl.uploadPhotoSignature.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_UPLOAD_PHOTO_SIGN,
                context.getString(R.string.upload_photo_signature)
            )

            slot.psl.feeDetails.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_FEE_DETAILS,
                context.getString(R.string.fee_details)
            )

            slot.psl.appBooking.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_APPOINTMENT_BOOK,
                context.getString(R.string.app_booking)
            )

            slot.availableGreenLabel.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_AVAIALBLE,
                    context.getString(R.string.available)
                )
            slot.bookedRedLabel.text = langSession.getPrefsData(
                LanguageConstants.LABEL_BOOKED,
                context.getString(R.string.booked)
            )
            slot.holidayBlueLabel.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_HOLIDAY,
                    context.getString(R.string.holiday)
                )
            slot.notYetGrayLabel.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_YET_TO_OPEN,
                    context.getString(R.string.yet_to_open)
                )
        }

        fun clSlotAck(context: Context, slot: ActivityDlSlotsAcknowBinding) {
            var langSession = LanguageKeySession(context)
            slot.dlDetailsTitle.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_AVAIALBLE,
                    context.getString(R.string.app_details)
                )
            slot.tvAppointBookSucc.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_APP_BOOKING_SUCCESSFULLY,
                    context.getString(R.string.app_booking_successful)
                )
            slot.tvAppointDate.text = langSession.getPrefsData(
                LanguageConstants.LABEL_APP_DATE,
                context.getString(R.string.app_date)
            )
            slot.tvAppointTime.text = langSession.getPrefsData(
                LanguageConstants.LABEL_APP_TIME,
                context.getString(R.string.app_time)
            )
            slot.downloadAcknow.text =
                langSession.getPrefsData(
                    LanguageConstants.VIEW_SLIP,
                    context.getString(R.string.app_slip)
                )
            slot.saveContinueToNext.text =
                langSession.getPrefsData(
                    LanguageConstants.BTN_DL_SERV_NEXT,
                    context.getString(R.string.next)
                )
        }

        fun llDocumentUpload(context: Context, dms: ActivityLlDocumentUploadBinding) {
            var langSession = LanguageKeySession(context)

            dms.psl.dlDet.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DETAILS,
                context.getString(R.string.dl_det)
            )

            dms.psl.dmsUploadDoc.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DMS_UPLOAD_DOC,
                context.getString(R.string.dms_upload_doc)
            )

            dms.psl.uploadPhotoSignature.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_UPLOAD_PHOTO_SIGN,
                context.getString(R.string.upload_photo_signature)
            )

            dms.psl.feeDetails.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_FEE_DETAILS,
                context.getString(R.string.fee_details)
            )

            dms.psl.textApp.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_APPOINTMENT_BOOK,
                context.getString(R.string.app_booking)
            )


            dms.skippedUploadDoc.text =
                langSession.getPrefsData(
                    LanguageConstants.BTN_DL_SERV_NEXT,
                    context.getString(R.string.next)
                )

            dms.tvApplnNo.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_APPL_NO,
                    context.getString(R.string.app_number)
                )
            dms.tvApplnDetail.text =
                langSession.getPrefsData(
                    LanguageConstants.TITLE_DL_SERV_APPLICANT_DETAIL,
                    context.getString(R.string.applicant_details)
                )
            dms.tvApplnDate.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_APPL_DATE,
                    context.getString(R.string.app_date)
                )
            dms.tvName.text = langSession.getPrefsData(
                LanguageConstants.LABEL_NAME,
                context.getString(R.string.your_name)
            )
            dms.tvSonDaughWife.text = langSession.getPrefsData(
                LanguageConstants.LABEL_SDF,
                context.getString(R.string.sdo_of)
            )
            dms.textView.text =
                langSession.getPrefsData(
                    LanguageConstants.TITLE_DL_SERV_UPLOAD_REQ_DOC,
                    context.getString(R.string.upload)
                )
            dms.textView2.text =
                langSession.getPrefsData(
                    LanguageConstants.TITLE_DL_SERV_ALLOW_FILE_SIZE,
                    context.getString(R.string.allow_file_types)
                )
            dms.uploadDocuments.text =
                langSession.getPrefsData(
                    LanguageConstants.BTN_DL_SERV_UPLOAD_DOC,
                    context.getString(R.string.upload_doc)
                )
            dms.tvDob.text = langSession.getPrefsData(
                LanguageConstants.LBL_DOB,
                context.getString(R.string.dob)
            )

        }

        fun llPhotoSignature(context: Context, ps: ActivityLlPhotoSignatureBinding) {
            var langSession = LanguageKeySession(context)

            ps.psl.dlDet.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DETAILS,
                context.getString(R.string.dl_det)
            )

            ps.psl.dmsUploadDoc.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DMS_UPLOAD_DOC,
                context.getString(R.string.dms_upload_doc)
            )

            ps.psl.uploadPhotoSignature.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_UPLOAD_PHOTO_SIGN,
                context.getString(R.string.upload_photo_signature)
            )

            ps.psl.feeDetails.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_FEE_DETAILS,
                context.getString(R.string.fee_details)
            )

            ps.psl.appBooking.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_APPOINTMENT_BOOK,
                context.getString(R.string.app_booking)
            )

            ps.skipped.text =
                langSession.getPrefsData(
                    LanguageConstants.BTN_DL_SERV_NEXT,
                    context.getString(R.string.next)
                )

            ps.tvApplnDetail.text =
                langSession.getPrefsData(
                    LanguageConstants.TITLE_DL_SERV_APPLICANT_DETAIL,
                    context.getString(R.string.applicant_details)
                )
            ps.tvApplnNo.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_APPL_NO,
                    context.getString(R.string.app_number)
                )
            ps.tvApplnDate.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_APPL_DATE,
                    context.getString(R.string.application_date)
                )
            ps.tvName.text = langSession.getPrefsData(
                LanguageConstants.LABEL_NAME,
                context.getString(R.string.application_date)
            )
            ps.relationName.text = langSession.getPrefsData(
                LanguageConstants.LABEL_SDF,
                context.getString(R.string.sdo_of)
            )
            ps.tvDob.text = langSession.getPrefsData(
                LanguageConstants.LBL_DOB,
                context.getString(R.string.dob)
            )
            ps.tvRto.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_RTO,
                context.getString(R.string.rto)
            )
            ps.tvInstruction.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_INSTRUCTIONS,
                    context.getString(R.string.instructions)
                )
            ps.tvNoteCapturePhoto.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_INSTRUCTIONS_ONE,
                    context.getString(R.string.step1)
                )
            ps.tvNoteUplodPicSign.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_INSTRUCTIONS_THREE,
                    context.getString(R.string.step3)
                )
            ps.tvNoteUplodSign.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_INSTRUCTIONS_TWO,
                    context.getString(R.string.step2)
                )
            ps.tvSpecPhotoSign.text = langSession.getPrefsData(
                LanguageConstants.LABEL_SPEC_PS,
                context.getString(R.string.spec_ps)
            )
            ps.tvNotePhotoDimen.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_PHOTO_DIMENSIONS,
                    context.getString(R.string.val_one)
                )
            ps.tvNoteWarning.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_UPLOAD_CLEAR_PHOTO,
                    context.getString(R.string.val_two)
                )
            ps.titleUplodPicSign.text =
                langSession.getPrefsData(
                    LanguageConstants.LOGO_DL_UPLOAD_PHOTO_SIGN,
                    context.getString(R.string.upload_photo_signature)
                )
            ps.tvApplicPhoto.text = langSession.getPrefsData(
                LanguageConstants.LABEL_APP_PHOTO,
                context.getString(R.string.applicant_photo)
            )

            ps.tvApplicCapture.text = langSession.getPrefsData(
                LanguageConstants.LABEL_CAPTURE,
                context.getString(R.string.capture)
            )
            ps.tvApplicGallary.text = langSession.getPrefsData(
                LanguageConstants.LABEL_GALLERY,
                context.getString(R.string.gallery)
            )
            ps.tvApplicSignCapt.text = langSession.getPrefsData(
                LanguageConstants.LABEL_CAPTURE,
                context.getString(R.string.capture)
            )
            ps.tvApplicSignGally.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_GALLERY,
                    context.getString(R.string.gallery)
                )
            ps.uploadPhotosAndSign.text =
                langSession.getPrefsData(
                    LanguageConstants.LOGO_DL_UPLOAD_PHOTO_SIGN,
                    context.getString(R.string.upload_photo_signature)
                )

        }

        fun llSlotBooking(context: Context, slot: ActivityLlAppointmentBinding) {
            var langSession = LanguageKeySession(context)

            slot.psl.dlDet.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DETAILS,
                context.getString(R.string.dl_det)
            )

            slot.psl.dmsUploadDoc.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DMS_UPLOAD_DOC,
                context.getString(R.string.dms_upload_doc)
            )

            slot.psl.uploadPhotoSignature.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_UPLOAD_PHOTO_SIGN,
                context.getString(R.string.upload_photo_signature)
            )

            slot.psl.feeDetails.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_FEE_DETAILS,
                context.getString(R.string.fee_details)
            )

            slot.psl.appBooking.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_APPOINTMENT_BOOK,
                context.getString(R.string.app_booking)
            )

            slot.availableGreenLabel.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_AVAIALBLE,
                    context.getString(R.string.available)
                )
            slot.bookedRedLabel.text = langSession.getPrefsData(
                LanguageConstants.LABEL_BOOKED,
                context.getString(R.string.booked)
            )
            slot.holidayBlueLabel.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_HOLIDAY,
                    context.getString(R.string.holiday)
                )
            slot.notYetGrayLabel.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_YET_TO_OPEN,
                    context.getString(R.string.yet_to_open)
                )
        }

        fun llSlotAck(context: Context, slot: ActivityLlStoltsAckBinding) {
            var langSession = LanguageKeySession(context)
            slot.dlDetailsTitle.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_AVAIALBLE,
                    context.getString(R.string.app_details)
                )
            slot.tvAppointBookSucc.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_APP_BOOKING_SUCCESSFULLY,
                    context.getString(R.string.app_booking_successful)
                )
            slot.tvAppointDate.text = langSession.getPrefsData(
                LanguageConstants.LABEL_APP_DATE,
                context.getString(R.string.app_date)
            )
            slot.tvAppointTime.text = langSession.getPrefsData(
                LanguageConstants.LABEL_APP_TIME,
                context.getString(R.string.app_time)
            )
            slot.downloadAcknow.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_YET_TO_OPEN,
                    context.getString(R.string.app_slip)
                )
            slot.saveContinueToNext.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_YET_TO_OPEN,
                    context.getString(R.string.next)
                )
        }

        fun llSearch(context: Context, binding: ActivityLlBinding) {

            var langSession = LanguageKeySession(context)

            binding.btnMyVehicleTwo.text = langSession.getPrefsData(
                LanguageConstants.ll_number_text,
                context.getString(R.string.enter_ll_driving_license)
            )

            binding.tvDlNo.text = langSession.getPrefsData(
                LanguageConstants.lrng_lic_number,
                context.getString(R.string.ll_driving_license_number)
            )

            binding.clNumber.hint = langSession.getPrefsData(
                LanguageConstants.edit_ll_number_text,
                context.getString(R.string.enter_ll_driving_license_number)
            )

            binding.chassiNumber.text = langSession.getPrefsData(
                LanguageConstants.LBL_DOB,
                context.getString(R.string.dob)
            )

            binding.btnReset.text = langSession.getPrefsData(
                LanguageConstants.BTN_RESET,
                context.getString(R.string.reset)
            )

            binding.btnSubmit.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )

        }

        fun llRtoSelect(context: Context, binding: ActivityLlRtoBinding) {

            var langSession = LanguageKeySession(context)

            binding.txtReqSubmit.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_REQ_SUB_STATE,
                context.getString(R.string.current_state)
            )

            binding.txtReqSubmitRto.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_REQ_SUB_RTO,
                context.getString(R.string.current_rto)
            )

            binding.txtServiceCancel.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_CANCEL,
                context.getString(R.string.cancel)
            )
            binding.txtServiceSubmit.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_NEXT,
                context.getString(R.string.next)
            )

            binding.tvLastEndorRto.text = langSession.getPrefsData(
                LanguageConstants.last_end_rto,
                context.getString(R.string.last_rto)
            )
            binding.tvLastEndorState.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_LAST_ENDOR_STATE,
                context.getString(R.string.last_state)
            )

        }

        fun llMobile(context: Context, binding: ActivityLlMobileOtpBinding) {

            var langSession = LanguageKeySession(context)

            binding.tvDlNo.text = langSession.getPrefsData(
                LanguageConstants.ll_number_text,
                context.getString(R.string.enter_ll_driving_license)
            )

            binding.txtMobNumber.text = langSession.getPrefsData(
                LanguageConstants.EDIT_MOBILE_NO,
                context.getString(R.string.mobile_no)
            )

            binding.mobNumber.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_MOB_NO,
                context.getString(R.string.enter_mobile_number_hint)
            )

            binding.agreeTermCond.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_TERMS_COND,
                context.getString(R.string.agree_terms_cond)
            )

            binding.resetButton.text = langSession.getPrefsData(
                LanguageConstants.BTN_RESET,
                context.getString(R.string.reset)
            )
            binding.generateOtp.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_GEN_OTP,
                context.getString(R.string.generate_otp)
            )
        }

        fun llMainDetails(context: Context, binding: ActivityLlDetailsBinding) {

            var langSession = LanguageKeySession(context)

            binding.tvDob.text = langSession.getPrefsData(
                LanguageConstants.LBL_DOB,
                context.getString(R.string.date_of_birth)
            )

            binding.tvBloodGroup.text = langSession.getPrefsData(
                LanguageConstants.BLOOD_GROUP,
                context.getString(R.string.blood_group_text)
            )

            binding.tvPersonalInfoTitle.text = langSession.getPrefsData(
                LanguageConstants.personal_details,
                context.getString(R.string.personal_details)
            )

            binding.tvDlHolderName.text = langSession.getPrefsData(
                LanguageConstants.ll_holder_name,
                context.getString(R.string.ll_holder_name)
            )

            binding.tvFatherName.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_FATHER_NAME,
                context.getString(R.string.father_name)
            )

            binding.tvDlDob.text = langSession.getPrefsData(
                LanguageConstants.LBL_DOB,
                context.getString(R.string.dob)
            )

            binding.txtDlBloodGroup.text = langSession.getPrefsData(
                LanguageConstants.BLOOD_GROUP,
                context.getString(R.string.blood_group_text)
            )

            binding.tvPermAddr.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_PERMN_ADDR,
                context.getString(R.string.permanent_address)
            )

            binding.tvDlInfoTitle.text = langSession.getPrefsData(
                LanguageConstants.ll_info,
                context.getString(R.string.ll_information)
            )

            binding.tvNtValidUpto.text = langSession.getPrefsData(
                LanguageConstants.validity_nt,
                context.getString(R.string.validity)
            )

            binding.tvDlIssueDate.text = langSession.getPrefsData(
                LanguageConstants.issue_date,
                context.getString(R.string.issue_date)
            )

            binding.tvLastEndorRto.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_LAST_ENDOR_RTO,
                context.getString(R.string.last_rto)
            )

            binding.tvLastEndorState.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_LAST_ENDOR_STATE,
                context.getString(R.string.last_state)
            )

            binding.tvClassVehicleTitle.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_CLASS_VEHICLE,
                context.getString(R.string.class_vehicle)
            )


            binding.nextRequest.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_CLOSE,
                context.getString(R.string.close)
            )

        }

        fun changeNameInLl(context: Context, cn: ActivityChangeNameLlBinding) {

            var langSession = LanguageKeySession(context)

            cn.tvViewDetails.text = langSession.getPrefsData(
                LanguageConstants.view_ll,
                context.getString(R.string.view_ll_details)
            )

            cn.tvReason.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_REASON,
                "Reason"
            ) + " * "

            cn.tvLicDetail.text = langSession.getPrefsData(
                LanguageConstants.new_name,
                context.getString(R.string.new_name)
            )

            cn.txtFname.text = langSession.getPrefsData(
                LanguageConstants.first_name,
                "First Name"
            ) + " * "

            cn.txtFnameVal.hint = langSession.getPrefsData(
                LanguageConstants.PLEASE_ENTER_FIRST_NAME,
                context.getString(R.string.first_name)
            )

            cn.txtMname.text = langSession.getPrefsData(
                LanguageConstants.middle_name,
                context.getString(R.string.middle_name)
            )

            cn.txtMnameVal.hint = langSession.getPrefsData(
                LanguageConstants.enter_mdl_name,
                context.getString(R.string.enter_middle_name)
            )

            cn.txtLname.text = langSession.getPrefsData(
                LanguageConstants.last_name,
                "Last Name"
            )

            cn.txtLnameVal.hint = langSession.getPrefsData(
                LanguageConstants.PLEASE_ENTER_LAST_NAME,
                context.getString(R.string.enter_last_name)
            )

            cn.txtFullName.text = langSession.getPrefsData(
                LanguageConstants.full_name,
                context.getString(R.string.full_name_txt)
            )

            cn.txtFullNameVal.hint = langSession.getPrefsData(
                LanguageConstants.enter_full_name,
                context.getString(R.string.enter_full_name_as_per_record)
            )

            cn.txtRelation.text = langSession.getPrefsData(
                LanguageConstants.RELATION,
                "Relation"
            ) + " * "

            cn.txtFfname.text = langSession.getPrefsData(
                LanguageConstants.first_name,
                "First Name"
            ) + " * "

            cn.txtNameVal.hint = langSession.getPrefsData(
                LanguageConstants.PLEASE_ENTER_FIRST_NAME,
                context.getString(R.string.first_name)
            )

            cn.txtMdName.text = langSession.getPrefsData(
                LanguageConstants.middle_name,
                context.getString(R.string.middle_name)
            )

            cn.txtMdNameVal.hint = langSession.getPrefsData(
                LanguageConstants.enter_mdl_name,
                context.getString(R.string.enter_middle_name)
            )

            cn.txtLastName.text = langSession.getPrefsData(
                LanguageConstants.last_name,
                "Last Name"
            )

            cn.txtLastNameVal.hint = langSession.getPrefsData(
                LanguageConstants.PLEASE_ENTER_LAST_NAME,
                context.getString(R.string.enter_last_name)
            )

            cn.reset.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_CANCEL,
                context.getString(R.string.cancel)
            )

            cn.idNextService.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )

        }

        fun addressChangeLl(context: Context, ll_coa: ActivityChangeAddressLlBinding) {

            var langSession = LanguageKeySession(context)

            ll_coa.tvViewDetails.text = langSession.getPrefsData(
                LanguageConstants.view_ll,
                context.getString(R.string.view_ll_details)
            )

            ll_coa.tvExistCurrAddress.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_EXIST_CURR_ADDR,
                context.getString(R.string.existing_current_address)
            )
            ll_coa.tvExistPermAddress.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_EXIST_PERM_ADDR,
                context.getString(R.string.existing_permanent_address)
            )
            ll_coa.tvState.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_STATE,
                "State"
            ) + " * "

            ll_coa.dlCurrentAddressStateEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_STATE,
                context.getString(R.string.select_state)
            )
            ll_coa.tvDistrict.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_DISTRICT,
                "District"
            ) + " * "

            ll_coa.dlCurrentAddressDistEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_DISTRICT,
                context.getString(R.string.select_district)
            )
            ll_coa.tvTalukaBlock.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_BLOCK,
                "Taluka / Block"
            ) + " * "

            ll_coa.dlCurrentAddressCityEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_BLOCK,
                context.getString(R.string.select_taluka)
            )
            ll_coa.townRb.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_TOWN,
                context.getString(R.string.town)
            )
            ll_coa.dlSelectVillaTownEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_TOWN,
                context.getString(R.string.select_v_t)
            )
            ll_coa.tvHouseDoorFlat.text = langSession.getPrefsData(
                LanguageConstants.LABEL_HOUSE_FLAT_DOOR,
                context.getString(R.string.house_door_flatno)
            )
            ll_coa.dlSelectHouseNumberEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_HOUS_DOOR_FLAT,
                context.getString(R.string.enter_h_d_f)
            )
            ll_coa.tvStreetLocality.text = langSession.getPrefsData(
                LanguageConstants.LABEL_STREET_LOC_PS,
                context.getString(R.string.street_local_ps)
            )
            ll_coa.dlSelectVillaTownStreetEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_STREE_LOCA_POLIC,
                context.getString(R.string.enter_s_l_p)
            )
            ll_coa.tvLandmark.text = langSession.getPrefsData(
                LanguageConstants.LABEL_LOC_MARK,
                "Location/Landmark (Address 3)"
            ) + " * "
            ll_coa.dlSelectVillaTownLandmarkEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_ENTER_LANDMARK,
                context.getString(R.string.enter_landmark)
            )
            ll_coa.tvPincode.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_PINCODE,
                "Pincode"
            ) + " * "
            ll_coa.dlSelectVillaTownPincodeEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_ENTER_PINCODE,
                context.getString(R.string.enter_pincode)
            )
            ll_coa.headerTitleCurrentAddressDetails.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_NEW_CURR_ADDR_DETAIL,
                context.getString(R.string.new_current_address_details)
            )
            ll_coa.sameAsCurrentAddressCb.text = langSession.getPrefsData(
                LanguageConstants.CHECK_DL_SERV_SAME_CURR_ADDR,
                context.getString(R.string.same_as_curr_add)
            )

            ll_coa.tvNewPermAddrDetail.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_NEW_PERM_ADDR,
                context.getString(R.string.perm_add_det)
            )
            ll_coa.tvNewPermAddrDetail.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_NEW_PERM_ADDR,
                context.getString(R.string.perm_add_det)
            )
            ll_coa.tvStateNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_STATE,
                "State"
            ) + " * "
            ll_coa.dlPermanentAddressStateEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_STATE,
                context.getString(R.string.select_state)
            )

            ll_coa.tvDistrictNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_DISTRICT,
                "District"
            ) + " * "
            ll_coa.dlPermanentAddressDistEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_DISTRICT,
                context.getString(R.string.select_district)
            )
            ll_coa.tvTalukaBlockNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_BLOCK,
                "Taluka / Block"
            ) + " * "
            ll_coa.dlPermanentAddressCityEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_BLOCK,
                context.getString(R.string.select_taluka)
            )
            ll_coa.dlPermanentVillageRb.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_VILLAGE,
                context.getString(R.string.village)
            )
            ll_coa.dlPermanentTownRb.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_TOWN,
                context.getString(R.string.taluka)
            )
            ll_coa.dlPermanentSelectVillaTownEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_TOWN,
                context.getString(R.string.select_v_t)
            )
            ll_coa.tvHouseDoorNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_HOUSE_FLAT_DOOR,
                context.getString(R.string.house_door_flatno)
            )
            ll_coa.dlParmanentHouseNumberEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_HOUS_DOOR_FLAT,
                context.getString(R.string.enter_h_d_f)
            )
            ll_coa.tvStreetLocalityNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_STREET_LOC_PS,
                context.getString(R.string.street_local_ps)
            )
            ll_coa.dlParmanentVillaTownStreetEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_STREE_LOCA_POLIC,
                context.getString(R.string.enter_s_l_p)
            )
            ll_coa.tvLandmarkNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_LOC_MARK,
                "Location/Landmark (Address 3)"
            ) + " * "
            ll_coa.dlParmanentVillaTownLandmarkEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_ENTER_LANDMARK,
                context.getString(R.string.enter_landmark)
            )
            ll_coa.tvPincodeNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_PINCODE,
                "Pincode"
            ) + " * "
            ll_coa.dlParmanentVillaTownPincodeEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_ENTER_PINCODE,
                context.getString(R.string.enter_pincode)
            )
            ll_coa.submitRequest.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.next)
            )
            ll_coa.tvNewCurrAddrDetail.text = langSession.getPrefsData(
                LanguageConstants.CURRENT_ADD_DETAILS,
                context.getString(R.string.current_address_details)
            )

            ll_coa.villageRb.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_VILLAGE,
                context.getString(R.string.village)
            )

            ll_coa.submitRequest.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.next)
            )


        }

        fun duplicateLl(context: Context, ll_dup: ActivityDuplicateLlBinding) {

            var langSession = LanguageKeySession(context)

            ll_dup.tvViewDetails.text = langSession.getPrefsData(
                LanguageConstants.view_ll,
                context.getString(R.string.view_ll_details)
            )

            ll_dup.dupdlOptional.hint = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_REASON,
                context.getString(R.string.enter_reason_to_duplicate_cl)
            )

            ll_dup.tvReason.text = langSession.getPrefsData(
                LanguageConstants.reason_app_duplicate_ll,
                context.getString(R.string.reason_to_duplicate_ll)
            )

            ll_dup.reset.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_CANCEL,
                context.getString(R.string.cancel)
            )

            ll_dup.idNextService.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )
        }

        fun eKyc_adhar(context: Context, ekyc: SarthiAdharLayoutBinding) {

            var langSession = LanguageKeySession(context)


            ekyc.adhrVidTxt.text = langSession.getPrefsData(
                LanguageConstants.enter_adhar_vid,
                context.getString(R.string.enter_adhar_vid)
            )

            ekyc.adharRadio.text = langSession.getPrefsData(
                LanguageConstants.AADHAR_NO,
                context.getString(R.string.aadhar_no)
            )

            ekyc.vidRadio.text = langSession.getPrefsData(
                LanguageConstants.VID,
                context.getString(R.string.vid)
            )

            ekyc.etOtp.hint = langSession.getPrefsData(
                LanguageConstants.enter_id_no,
                context.getString(R.string.enter_vid)
            )

            ekyc.adharTerm.hint = langSession.getPrefsData(
                LanguageConstants.adhar_vid_terms,
                context.getString(R.string.agree_with_terms)
            )

            ekyc.txtReset.text = langSession.getPrefsData(
                LanguageConstants.BTN_RESET,
                context.getString(R.string.reset)
            )

            ekyc.txtServiceSubmit.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_GEN_OTP,
                context.getString(R.string.generate_otp)
            )

        }

        fun elAddress(context: Context, ela: ActivityEditApplAddressBinding) {
            val langSession = LanguageKeySession(context)

            ela.tvNewCurrAddrDetail.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_PRESENT_ADDR,
                context.getString(R.string.present_address_sarthi)
            )
            ela.tvState.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_STATE,
                context.getString(R.string.state_coa)
            )

            ela.dlCurrentAddressStateEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_STATE,
                context.getString(R.string.select_state)
            )

            ela.tvDistrict.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_DISTRICT,
                context.getString(R.string.district_coa)
            )

            ela.dlCurrentAddressDistEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_DISTRICT,
                context.getString(R.string.select_district)
            )

            ela.tvTalukaBlock.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_BLOCK,
                context.getString(R.string.taluka_block)
            )

            ela.dlCurrentAddressCityEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_BLOCK,
                context.getString(R.string.select_taluka)
            )

            ela.townRb.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_TOWN,
                context.getString(R.string.town)
            )

            ela.dlSelectVillaTownEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_TOWN,
                context.getString(R.string.select_v_t)
            )

            ela.tvHouseDoorFlat.text = langSession.getPrefsData(
                LanguageConstants.LABEL_HOUSE_FLAT_DOOR,
                context.getString(R.string.house_door_flatno)
            )

            ela.dlSelectHouseNumberEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_HOUS_DOOR_FLAT,
                context.getString(R.string.enter_h_d_f)
            )

            ela.tvStreetLocality.text = langSession.getPrefsData(
                LanguageConstants.LABEL_STREET_LOC_PS,
                context.getString(R.string.street_local_ps)
            )

            ela.dlSelectVillaTownStreetEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_STREE_LOCA_POLIC,
                context.getString(R.string.enter_s_l_p)
            )

            ela.tvLandmark.text = langSession.getPrefsData(
                LanguageConstants.LABEL_LOC_MARK,
                context.getString(R.string.landmark_coa)
            )

            ela.dlSelectVillaTownLandmarkEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_ENTER_LANDMARK,
                context.getString(R.string.enter_landmark)
            )

            ela.tvPincode.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_PINCODE,
                context.getString(R.string.pincode_coa)
            )

            ela.dlSelectVillaTownPincodeEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_ENTER_PINCODE,
                context.getString(R.string.enter_pincode)
            )

            ela.sameAsCurrentAddressCb.text = langSession.getPrefsData(
                LanguageConstants.CHECK_DL_SERV_SAME_CURR_ADDR,
                context.getString(R.string.same_as_curr_add)
            )

            ela.tvNewPermAddrDetail.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_NEW_PERM_ADDR,
                context.getString(R.string.perm_add_det)
            )

            ela.tvStateNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_STATE,
                context.getString(R.string.state_coa)
            )
            ela.dlPermanentAddressStateEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_STATE,
                context.getString(R.string.select_state)
            )

            ela.tvTalukaBlockNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_BLOCK,
                context.getString(R.string.taluka_block)
            )
            ela.dlPermanentAddressCityEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_BLOCK,
                context.getString(R.string.select_taluka)
            )
            ela.dlPermanentVillageRb.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_VILLAGE,
                context.getString(R.string.village)
            )
            ela.dlPermanentTownRb.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_TOWN,
                context.getString(R.string.taluka)
            )
            ela.dlPermanentSelectVillaTownEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_TOWN,
                context.getString(R.string.select_v_t)
            )
            ela.tvHouseDoorNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_HOUSE_FLAT_DOOR,
                context.getString(R.string.house_door_flatno)
            )
            ela.dlParmanentHouseNumberEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_HOUS_DOOR_FLAT,
                context.getString(R.string.enter_h_d_f)
            )

            ela.tvStreetLocalityNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_STREET_LOC_PS,
                context.getString(R.string.street_local_ps)
            )

            ela.dlParmanentVillaTownStreetEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_STREE_LOCA_POLIC,
                context.getString(R.string.enter_s_l_p)
            )
            ela.tvLandmarkNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_LOC_MARK,
                context.getString(R.string.landmark_coa)
            )

            ela.dlParmanentVillaTownLandmarkEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_ENTER_LANDMARK,
                context.getString(R.string.enter_landmark)
            )

            ela.tvPincodeNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_PINCODE,
                context.getString(R.string.pincode_coa)
            )

            ela.back.text = langSession.getPrefsData(
                LanguageConstants.BUTTON_CANCEL,
                context.getString(R.string.cancel)
            )

            ela.dlParmanentVillaTownPincodeEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_ENTER_PINCODE,
                context.getString(R.string.enter_pincode)
            )

            ela.submitRequest.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.next)
            )

            ela.villageRb.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_VILLAGE,
                context.getString(R.string.village)
            )

            ela.durationTv.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_VILLAGE,
                context.getString(R.string.duration_stay_sarthi)
            )

            ela.yearEt.hint = langSession.getPrefsData(
                LanguageConstants.year_txt,
                context.getString(R.string.year)
            )
            ela.monthsEt.hint = langSession.getPrefsData(
                LanguageConstants.month_txt,
                context.getString(R.string.month)
            )


        }

        fun elOtp(context: Context, el_otp: ActivityEditAppOtpBinding) {
            val langSession = LanguageKeySession(context)

            el_otp.applTv.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_APPL_NO,
                context.getString(R.string.application_no)
            )

            el_otp.txtMobNumber.text = langSession.getPrefsData(
                LanguageConstants.EDIT_MOBILE_NO,
                context.getString(R.string.mobile_no)
            )

            el_otp.mobNumber.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_MOB_NO,
                context.getString(R.string.enter_mobile_no)
            )

            el_otp.cancelBtn.text = langSession.getPrefsData(
                LanguageConstants.BUTTON_CANCEL,
                context.getString(R.string.cancel)
            )

            el_otp.generateOtp.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_GEN_OTP,
                context.getString(R.string.generate_otp)
            )

        }

        fun elApp(context: Context, el_ap: ActivityEditLearnerApplBinding) {
            val langSession = LanguageKeySession(context)

            el_ap.applNoTv.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_APPLICATION_NO,
                context.getString(R.string.application_no)
            )

            el_ap.txtDob.text = langSession.getPrefsData(
                LanguageConstants.LBL_DOB,
                context.getString(R.string.dob_sarthi)
            )

            el_ap.submitTv.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )

            el_ap.resetTv.text = langSession.getPrefsData(
                LanguageConstants.BTN_RESET,
                context.getString(R.string.reset)
            )

            el_ap.applNoEt.hint = langSession.getPrefsData(
                LanguageConstants.VAHAN_ENTER_APPLICATION_NO,
                context.getString(R.string.enter_application_no)
            )

            el_ap.txtDobVal.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_DOB,
                context.getString(R.string.enter_date_of_birth)
            )
        }

        fun elPer(context: Context, elp: ActivityEditAppPersonalDetailsBinding) {
            val langSession = LanguageKeySession(context)

            elp.txtAppCategory.text = langSession.getPrefsData(
                LanguageConstants.appl_name,
                context.getString(R.string.name_of_applicant_ll)
            )

            elp.firstNameLl.hint = langSession.getPrefsData(
                LanguageConstants.first_name,
                context.getString(R.string.first_name)
            )

            elp.mdlNameLl.hint = langSession.getPrefsData(
                LanguageConstants.middle_name,
                context.getString(R.string.middle_name)
            )

            elp.lastNameLl.hint = langSession.getPrefsData(
                LanguageConstants.last_name,
                context.getString(R.string.last_name)
            )

            elp.txtFullName.text = langSession.getPrefsData(
                LanguageConstants.full_name,
                context.getString(R.string.full_name_as_per_record_ll)
            )

            elp.txtFullNameVal.hint = langSession.getPrefsData(
                LanguageConstants.enter_full_name,
                context.getString(R.string.new_full_name)
            )

            elp.txtRelation.text = langSession.getPrefsData(
                LanguageConstants.LABEL_RELATION,
                context.getString(R.string.relation_ll)
            )

            elp.firstNameRelLl.hint = langSession.getPrefsData(
                LanguageConstants.first_name,
                context.getString(R.string.first_name)
            )

            elp.mdlNameRelLl.hint = langSession.getPrefsData(
                LanguageConstants.middle_name,
                context.getString(R.string.middle_name)
            )

            elp.lastNameRelLl.hint = langSession.getPrefsData(
                LanguageConstants.last_name,
                context.getString(R.string.last_name)
            )

            elp.txtGender.hint = langSession.getPrefsData(
                LanguageConstants.appl_gender,
                context.getString(R.string.gender)
            )

            elp.radioFemale.text = langSession.getPrefsData(
                LanguageConstants.appl_female,
                context.getString(R.string.female)
            )
            elp.radioMale.text = langSession.getPrefsData(
                LanguageConstants.appl_male,
                context.getString(R.string.male)
            )

            elp.radiotrans.text = langSession.getPrefsData(
                LanguageConstants.appl_trans,
                context.getString(R.string.transgender)
            )

            elp.txtDob.text = langSession.getPrefsData(
                LanguageConstants.LBL_DOB,
                context.getString(R.string.dob)
            )

            elp.txtDobVal.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_DOB,
                context.getString(R.string.enter_date_of_birth)
            )

            elp.txtAge.text = langSession.getPrefsData(
                LanguageConstants.age_in_year,
                context.getString(R.string.age)
            )

            elp.txtPob.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_BIRTH_PLACE,
                context.getString(R.string.birthplace_ll)
            )

            elp.txtBirthCon.text = langSession.getPrefsData(
                LanguageConstants.country_birth,
                context.getString(R.string.country_birth_ll)
            )

            elp.txtQualication.text = langSession.getPrefsData(
                LanguageConstants.education_qualification,
                context.getString(R.string.education_qualification_ll)
            )

            elp.txtBloodGrp.text = langSession.getPrefsData(
                LanguageConstants.BLOOD_GROUP,
                context.getString(R.string.blood_group_sarthi)
            )

            elp.txtLandlineNumber.text = langSession.getPrefsData(
                LanguageConstants.BLOOD_GROUP,
                context.getString(R.string.landline_number_sarthi)
            )

            elp.txtEmailId.text = langSession.getPrefsData(
                LanguageConstants.Email_id,
                context.getString(R.string.email_id)
            )

            elp.txtAltMob.text = langSession.getPrefsData(
                LanguageConstants.alt_mob_number,
                context.getString(R.string.alt_mobile_no)
            )

            elp.txtEmerMob.text = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_EMER_CONT_NO,
                context.getString(R.string.emergency_mob_number_ll)
            )

            elp.txtMarks.text = langSession.getPrefsData(
                LanguageConstants.id_marks_ll,
                context.getString(R.string.id_marks_ll)
            )
            elp.reset.text = langSession.getPrefsData(
                LanguageConstants.BTN_RESET,
                context.getString(R.string.reset)
            )

            elp.idNextService.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_NEXT,
                context.getString(R.string.next)
            )

            elp.ageEt.hint = langSession.getPrefsData(
                LanguageConstants.age_in_year,
                context.getString(R.string.age)
            )

            elp.txtPobVal.hint = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_BIRTH_PLACE,
                context.getString(R.string.birthplace)
            )

            elp.txtAlternativeNumber.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_MOBILE_NO,
                context.getString(R.string.mobile_no)
            )

            elp.txtEmerMobNumber.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_MOBILE_NO,
                context.getString(R.string.mobile_no)
            )

            elp.txtMarksVal.hint = langSession.getPrefsData(
                LanguageConstants.ident_mark_1,
                context.getString(R.string.identification_mark_1)
            )

            elp.txtMarksValTwo.hint = langSession.getPrefsData(
                LanguageConstants.ident_mark_2,
                context.getString(R.string.identification_mark_2)
            )


        }

        fun elCov(context: Context, elp: EditApplSelectedCovDetailsBinding) {
            val langSession = LanguageKeySession(context)

            elp.txtAppCategory.text = langSession.getPrefsData(
                LanguageConstants.select_class_vehicle,
                context.getString(R.string.select_class_of_vehcile)
            )

            elp.selectedVehicleClassTv.text = langSession.getPrefsData(
                LanguageConstants.selelcted_class_vehicle,
                context.getString(R.string.selected_following_learner_class)
            )

            elp.tvNoteOrganDonate.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_NOTE_DETAIL,
                context.getString(R.string.willing_to_donate)
            )

            elp.willingToDonate.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_YES,
                context.getString(R.string.yes)
            )

            elp.notWillingToDonate.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_NO,
                context.getString(R.string.no)
            )

            elp.cancelTv.text = langSession.getPrefsData(
                LanguageConstants.BUTTON_CANCEL,
                context.getString(R.string.cancel)
            )
            elp.nextTv.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )

            elp.selfDeclartionTv.text = langSession.getPrefsData(
                LanguageConstants.here_by_declare,
                context.getString(R.string.self_declartion)
            )

            elp.orgMobNumber.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_EMER_CONT_NO,
                context.getString(R.string.emergency_contact)
            )

        }

        fun appDetails(context: Context, ad: ActivityLlAppDetailsBinding) {

            val langSession = LanguageKeySession(context)

            ad.myApplicationNo.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_APPLICANT_DETAIL,
                context.getString(R.string.applicant_name)
            )

            ad.appFatherName.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_FATHER_NAME,
                context.getString(R.string.father_name)
            )

            ad.appDob.text = langSession.getPrefsData(
                LanguageConstants.LBL_DOB,
                context.getString(R.string.dob)
            )

            ad.appGender.text = langSession.getPrefsData(
                LanguageConstants.appl_gender,
                context.getString(R.string.app_gender)
            )

            ad.ageTv.text = langSession.getPrefsData(
                LanguageConstants.age_in_year,
                context.getString(R.string.age)
            )

            ad.slotDateTv.text = langSession.getPrefsData(
                LanguageConstants.slot_date,
                context.getString(R.string.slot_date)
            )

            ad.slotTimeTv.text = langSession.getPrefsData(
                LanguageConstants.slot_time,
                context.getString(R.string.slot_time)
            )
            ad.proceedTv.text = langSession.getPrefsData(
                LanguageConstants.BUTTON_PROCEED,
                context.getString(R.string.proceed)
            )
            ad.cancelTv.text = langSession.getPrefsData(
                LanguageConstants.BUTTON_CANCEL,
                context.getString(R.string.cancel)
            )

        }

        fun appCancel(context: Context, ad: ActivityApplicationCancelBinding) {

            val langSession = LanguageKeySession(context)

            ad.myApplicationNo.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_APPLICATION_NO,
                context.getString(R.string.application_no_mend)
            )

            ad.applicationNoEt.hint = langSession.getPrefsData(
                LanguageConstants.VAHAN_ENTER_APPLICATION_NO,
                context.getString(R.string.enter_application_no)
            )

            ad.myDateOfBirth.text = langSession.getPrefsData(
                LanguageConstants.LBL_DOB,
                context.getString(R.string.dob)
            )

            ad.applicantDate.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_DOB,
                context.getString(R.string.enter_date_of_birth)
            )

            ad.submitTv.text =
                langSession.getPrefsData(
                    LanguageConstants.VAHAN_BTN_SUBMIT,
                    context.getString(R.string.submit)
                )

            ad.cancelTv.text =
                langSession.getPrefsData(
                    LanguageConstants.VAHAN_BTN_CANCEL,
                    context.getString(R.string.cancel)
                )
        }

        fun appCancelMob(context: Context, ad: ActivityApplCancelVerifyMobileBinding) {

            val langSession = LanguageKeySession(context)

            ad.tvDlNo.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_APPLICATION_NO,
                context.getString(R.string.application_no)
            )

            ad.txtMobNumber.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_MOBILE_NO,
                context.getString(R.string.mobile_no)
            )

            ad.mobNumber.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_MOB_NO,
                context.getString(R.string.enter_mobile_number_hint)
            )

            ad.resetButton.text = langSession.getPrefsData(
                LanguageConstants.BTN_RESET,
                context.getString(R.string.reset)
            )

            ad.generateOtp.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_GEN_OTP,
                context.getString(R.string.generate_otp)
            )
        }

        fun addCov(context: Context, ac: ActivityCovApplicationBinding) {

            var langSession = LanguageKeySession(context)

            ac.myApplicationNo.text =
                langSession.getPrefsData(
                    LanguageConstants.VAHAN_APPLICATION_NAME,
                    context.getString(R.string.application_no_mend)
                )
            ac.applicationNoEt.hint =
                langSession.getPrefsData(
                    LanguageConstants.VAHAN_ENTER_APPLICATION_NO,
                    context.getString(R.string.enter_application_no)
                )


            ac.myDateOfBirth.text =
                langSession.getPrefsData(
                    LanguageConstants.LBL_DOB,
                    "Date of Birth"
                )

            ac.applicantDate.hint =
                langSession.getPrefsData(
                    LanguageConstants.EDIT_DL_SERV_DOB,
                    "Enter Date of Birth"
                )

            ac.submitTv.text =
                langSession.getPrefsData(
                    LanguageConstants.VAHAN_BTN_SUBMIT,
                    context.getString(R.string.submit)
                )
            ac.cancelTv.text =
                langSession.getPrefsData(
                    LanguageConstants.VAHAN_BTN_CANCEL,
                    context.getString(R.string.cancel)
                )

        }

        fun addCovList(context: Context, ac: ActivityCovListBinding) {

            var langSession = LanguageKeySession(context)

            /*
                        ac.selectCovTxt.text =
                            langSession.getPrefsData(
                                LanguageConstants.select_cov,
                                context.getString(R.string.selected_covs)
                            )
            */
            ac.txtAppCategory.text =
                langSession.getPrefsData(
                    LanguageConstants.select_class_vehicle,
                    context.getString(R.string.select_class_of_vehcile)
                )
            ac.cancelTv.text =
                langSession.getPrefsData(
                    LanguageConstants.VAHAN_BTN_CANCEL,
                    context.getString(R.string.cancel)
                )
            ac.nextTv.text =
                langSession.getPrefsData(
                    LanguageConstants.VAHAN_BTN_SUBMIT,
                    context.getString(R.string.submit)
                )

        }

        fun covDetails(context: Context, ac: ActivityCovDetailsBinding) {

            var langSession = LanguageKeySession(context)

            ac.txtReqSubmit.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_STATE,
                    context.getString(R.string.state)
                )

            ac.txtReqSubmitRto.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_RTO,
                    context.getString(R.string.rto)
                )

            ac.txtappdetails.text =
                langSession.getPrefsData(
                    LanguageConstants.personal_details,
                    context.getString(R.string.personal_details)
                )

            ac.txtApplicantName.text =
                langSession.getPrefsData(
                    LanguageConstants.first_name,
                    context.getString(R.string.first_name)
                )

            ac.txtRelation.text =
                langSession.getPrefsData(
                    LanguageConstants.RELATION,
                    context.getString(R.string.relation_is)
                )

            ac.txtrelfname.text =
                langSession.getPrefsData(
                    LanguageConstants.RELATION,
                    context.getString(R.string.relative_name)
                )

            ac.txtGender.text =
                langSession.getPrefsData(
                    LanguageConstants.appl_gender,
                    context.getString(R.string.gender)
                )

            ac.maleRb.text = langSession.getPrefsData(
                LanguageConstants.appl_male,
                context.getString(R.string.male)
            )
            ac.femaleRb.text = langSession.getPrefsData(
                LanguageConstants.appl_female,
                context.getString(R.string.female)
            )
            ac.txtDob.text = langSession.getPrefsData(
                LanguageConstants.LBL_DOB,
                context.getString(R.string.dob_txt)
            )
            ac.txtBirthPlace.text = langSession.getPrefsData(
                LanguageConstants.birth_place,
                context.getString(R.string.birth_place)
            )
            ac.txtEducationQ.text = langSession.getPrefsData(
                LanguageConstants.education_qualification,
                context.getString(R.string.education_qualification)
            )
            ac.txtBloodGroup.text = langSession.getPrefsData(
                LanguageConstants.BLOOD_GROUP,
                context.getString(R.string.blood_group)
            )
            ac.txtEmailId.text = langSession.getPrefsData(
                LanguageConstants.Email_id,
                context.getString(R.string.email_id)
            )
            ac.txtMobileNo.text = langSession.getPrefsData(
                LanguageConstants.EDIT_MOBILE_NO,
                context.getString(R.string.mobile_number_txt)
            )
            ac.txtAltMobileNo.text = langSession.getPrefsData(
                LanguageConstants.alt_mob_number,
                context.getString(R.string.alt_mobile_no)
            )

            ac.txtCurrentAdd.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_PRESENT_ADDR,
                context.getString(R.string.present_address)
            )
            ac.tvState.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_STATE,
                context.getString(R.string.state)
            )
            ac.tvDistrict.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_DISTRICT,
                context.getString(R.string.district_coa)
            )
            ac.tvTalukaBlock.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_BLOCK,
                context.getString(R.string.taluka_block)
            )
            ac.tvHouseDoorFlat.text = langSession.getPrefsData(
                LanguageConstants.LABEL_HOUSE_FLAT_DOOR,
                context.getString(R.string.house_door_flatno)
            )
            ac.tvStreetLocality.text = langSession.getPrefsData(
                LanguageConstants.LABEL_STREET_LOC_PS,
                context.getString(R.string.street_local_ps)
            )
            ac.tvLandmark.text = langSession.getPrefsData(
                LanguageConstants.LABEL_LOC_MARK,
                context.getString(R.string.landmark_coa)
            )
            ac.tvPincode.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_PINCODE,
                context.getString(R.string.pincode_coa)
            )
            ac.txtPermAdd.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_PERMN_ADDR,
                context.getString(R.string.permanent_address)
            )
            ac.tvPState.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_STATE,
                context.getString(R.string.state)
            )
            ac.tvPermDistrict.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_DISTRICT,
                context.getString(R.string.district_coa)
            )
            ac.tvPermTalukaBlock.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_BLOCK,
                context.getString(R.string.taluka_block)
            )
            ac.tvPermHouseDoorFlat.text = langSession.getPrefsData(
                LanguageConstants.LABEL_HOUSE_FLAT_DOOR,
                context.getString(R.string.house_door_flatno)
            )
            ac.tvPermStreetLocality.text = langSession.getPrefsData(
                LanguageConstants.LABEL_STREET_LOC_PS,
                context.getString(R.string.street_local_ps)
            )
            ac.tvPermLandmark.text = langSession.getPrefsData(
                LanguageConstants.LABEL_LOC_MARK,
                context.getString(R.string.landmark_coa)
            )
            ac.tvPermPincode.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_PINCODE,
                context.getString(R.string.pincode_coa)
            )
            ac.btnNext.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_NEXT,
                context.getString(R.string.next)
            )

        }

        fun ViewDocAppDetails(context: Context, vd: ActivityAppDetailsScreenBinding) {

            var langSession = LanguageKeySession(context)

            vd.myApplicationNoTl.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_APPL_NO,
                    context.getString(R.string.application_no)
                )

            vd.applicantNameTl.text =
                langSession.getPrefsData(
                    LanguageConstants.VAHAN_APPLICATION_NAME,
                    context.getString(R.string.applicant_name)
                )
            vd.applicationDateTl.text =
                langSession.getPrefsData(
                    LanguageConstants.LBL_DOB,
                    context.getString(R.string.date_of_birth)
                )
            vd.stateNameTl.text = langSession.getPrefsData(
                LanguageConstants.LABEL_APPL_STATUS_RTO_CODE,
                "RTO Code"
            )
            vd.rtoNameTl.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_RTO_NAME,
                context.getString(R.string.rto_name_2)
            )
            vd.transAppliedTitleTv.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_TRANSACTION_S_APPLIED,
                    context.getString(R.string.transaction_s_applied)
                )

            vd.btnConfirm.text =
                langSession.getPrefsData(
                    LanguageConstants.BUTTON_PROCEED,
                    context.getString(R.string.proceed)
                )

            vd.btnCancel.text =
                langSession.getPrefsData(
                    LanguageConstants.VAHAN_BTN_CANCEL,
                    context.getString(R.string.cancel)
                )

        }

        fun ViewDocAppScreen(context: Context, vd: ActivityAppNumberScreenBinding) {

            var langSession = LanguageKeySession(context)

            vd.applicantDate.hint =
                langSession.getPrefsData(
                    LanguageConstants.EDIT_DL_SERV_DOB,
                    "Enter Date of Birth"
                )

            vd.myDateOfBirth.text =
                langSession.getPrefsData(
                    LanguageConstants.LBL_DOB,
                    "Date of Birth"
                )

            vd.myApplicationNo.text =
                langSession.getPrefsData(
                    LanguageConstants.VAHAN_APPLICATION_NO,
                    context.getString(R.string.application_no_mend)
                )

            vd.applicationNoEt.hint =
                langSession.getPrefsData(
                    LanguageConstants.VAHAN_ENTER_APPLICATION_NO,
                    context.getString(R.string.enter_application_no)
                )

            vd.submitTv.text =
                langSession.getPrefsData(
                    LanguageConstants.VAHAN_BTN_SUBMIT,
                    context.getString(R.string.submit)
                )

            vd.cancelTv.text =
                langSession.getPrefsData(
                    LanguageConstants.VAHAN_BTN_CANCEL,
                    context.getString(R.string.cancel)
                )

        }

        fun ViewDocScreen(context: Context, vd: ActivityViewDocScreenBinding) {

            var langSession = LanguageKeySession(context)

            vd.myApplicationNo.text =
                langSession.getPrefsData(
                    LanguageConstants.upload_doc_list,
                    context.getString(R.string.uploaded_doc_list)
                )

        }


        fun vahan_tempPermit_ativity(context: Context, binding: TemporaryPermitActivityBinding) {

            var langSession = LanguageKeySession(context)
            binding.vehicleNumberTv.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_NO_DLYYXX0000,
                context.getString(R.string.vehicle_no_dlyyxx0000)
            )
            binding.vehicleView.text = langSession.getPrefsData(
                LanguageConstants.VIEW_VEHICLE_DETAILS,
                context.getString(R.string.view_vehicle_details)
            )
            binding.vahanRequiredDocument.text = langSession.getPrefsData(
                LanguageConstants.ALLOTMENT_OFFICE,
                context.getString(R.string.allotment_office)
            )
            binding.vahanReason.text = langSession.getPrefsData(
                LanguageConstants.TEMP_PERIOD_MODE,
                context.getString(R.string.period_mode)
            )
            binding.vahanReportNo.text = langSession.getPrefsData(
                LanguageConstants.TEMP_SELECT_PERIOD,
                context.getString(R.string.period)
            )
            binding.vahanFirDate.text = langSession.getPrefsData(
                LanguageConstants.TEMP_VALIDFRMDATE,
                context.getString(R.string.valid_from_date)
            )
            binding.firDateTv.text = langSession.getPrefsData(
                LanguageConstants.TEMP_VALIDFRMDATE,
                context.getString(R.string.valid_from_date)
            )
            binding.travelFromTxt.text = langSession.getPrefsData(
                LanguageConstants.TEMP_TRVELFROM,
                context.getString(R.string.travel_from)
            )
            binding.travelFrom.hint = langSession.getPrefsData(
                LanguageConstants.TEMP_TRVELFROM,
                context.getString(R.string.travel_from)
            )
            binding.travelUptoTxt.text = langSession.getPrefsData(
                LanguageConstants.TEMP_TRVELUPTO,
                context.getString(R.string.travel_upto)
            )
            binding.travelUpto.hint = langSession.getPrefsData(
                LanguageConstants.TEMP_TRVELUPTO,
                context.getString(R.string.travel_upto)
            )
            binding.travelUptoTxt.text = langSession.getPrefsData(
                LanguageConstants.TEMP_TRVELUPTO,
                context.getString(R.string.travel_upto)
            )
            binding.natureOfGoodsTxt.text = langSession.getPrefsData(
                LanguageConstants.TEMP_NATUREGOODSCARRIED,
                context.getString(R.string.nature_of_goods_to_be_carried)
            )
            binding.goodTxt.text = langSession.getPrefsData(
                LanguageConstants.TEMP_GOODS,
                context.getString(R.string.goods)
            )
            binding.goodDetailTxt.text = langSession.getPrefsData(
                LanguageConstants.TEMP_GOODS_DETAILSDESC,
                context.getString(R.string.goods_details_if_goods_is_other_please_mention_here)
            )
            binding.goodsdetails.hint = langSession.getPrefsData(
                LanguageConstants.TEMP_GOODS_DETAILSDESC,
                context.getString(R.string.goods_details)
            )
            binding.routeDescTxt.text = langSession.getPrefsData(
                LanguageConstants.TEMP_GOODS_DETAILPLACEHOLDER,
                context.getString(R.string.goods_details)
            )
            binding.routedescription.hint = langSession.getPrefsData(
                LanguageConstants.TEMP_ROUTEDESC,
                context.getString(R.string.route_description)
            )
            binding.purposeOfJourneyTxt.text = langSession.getPrefsData(
                LanguageConstants.TEMP_PURPOSEJOURNEY,
                context.getString(R.string.purpose_of_journey)
            )
            binding.routeLengthTxt.text = langSession.getPrefsData(
                LanguageConstants.TEMP_ROUTLENGTH,
                context.getString(R.string.route_length)
            )
            binding.routeLength.hint = langSession.getPrefsData(
                LanguageConstants.TEMP_ROUTLENGTH,
                context.getString(R.string.route_length)
            )
            binding.servicesTypeTxt.text = langSession.getPrefsData(
                LanguageConstants.TEMP_SERVICETYPE,
                context.getString(R.string.services_types)
            )
            binding.addPasander.text = langSession.getPrefsData(
                LanguageConstants.ADD_PASSANGER_LIST,
                context.getString(R.string.add_passanger_list)
            )
            binding.btnSubmit.text = langSession.getPrefsData(
                LanguageConstants.SUBMIT_REQUEST,
                context.getString(R.string.submit_request)
            )
            binding.viewPassanger.text = langSession.getPrefsData(
                LanguageConstants.VIEW_ADDED_PASSANGER,
                context.getString(R.string.view_added_passanger)
            )
            binding.vahanPoliceStation.text = langSession.getPrefsData(
                LanguageConstants.TEMP_VALIDUPTODATE,
                context.getString(R.string.valid_upto_date)
            )
            binding.validUpto.text = langSession.getPrefsData(
                LanguageConstants.TEMP_VALIDUPTODATE,
                context.getString(R.string.valid_upto_date)
            )

        }

        fun vahan_renewal_of_permit1(
            context: Context,
            binding: ActivityRenewalOfPermitMainScreenBinding
        ) {

            var langSession = LanguageKeySession(context)
            binding.optionalDetails.text = langSession.getPrefsData(
                LanguageConstants.RP_PREVIOUSPERMIT_DETAIL,
                context.getString(R.string.previous_permit_details)
            )
            binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                LanguageConstants.Renewal_Permit,
                "Renewal of State Permit"
            )

            binding.permitNoTxt.text = langSession.getPrefsData(
                LanguageConstants.RP_PREVIOUSPERMIT_DETAIL,
                context.getString(R.string.permit_no)
            )
            binding.permitNo.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_PERMIT_NO,
                context.getString(R.string.enter_permit_no)
            )
            binding.permitValidFromTxt.text = langSession.getPrefsData(
                LanguageConstants.PERMIT_VALID_FROM,
                context.getString(R.string.permit_valid_from)
            )
            binding.permitValidFrom.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_PERMIT_VALID_FROM,
                context.getString(R.string.enter_permit_valid_from)
            )
            binding.permitValidUptoTxt.text = langSession.getPrefsData(
                LanguageConstants.PERMIT_VALID_UPTO,
                context.getString(R.string.permit_valid_upto)
            )
            binding.permitValidUpto.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_PERMIT_VALID_UPTO,
                context.getString(R.string.enter_permit_valid_upto)
            )
            binding.permitType.text = langSession.getPrefsData(
                LanguageConstants.PERMIT_TYPE,
                context.getString(R.string.permit_type)
            )
            binding.permitCategory.text = langSession.getPrefsData(
                LanguageConstants.RP_PERMITCATEGORY,
                context.getString(R.string.permit_category)
            )
            binding.yearlyModeTxt.text = langSession.getPrefsData(
                LanguageConstants.RP_MODE,
                context.getString(R.string.yearly_mode)
            )
            binding.periodTxt.text = langSession.getPrefsData(
                LanguageConstants.TEMP_SELECT_PERIOD,
                context.getString(R.string.period)
            )
            binding.periodEnter.text = langSession.getPrefsData(
                LanguageConstants.TEMP_SELECT_PERIOD,
                context.getString(R.string.period)
            )
            binding.allotmentOfficeTxt.text = langSession.getPrefsData(
                LanguageConstants.ALLOTMENT_OFFICE,
                context.getString(R.string.allotment_office)
            )
            binding.servicesTypeTxt.text = langSession.getPrefsData(
                LanguageConstants.SERVICES_TYPE,
                context.getString(R.string.services_type)
            )
            binding.natureGoodTxt.text = langSession.getPrefsData(
                LanguageConstants.TEMP_NATUREGOODSCARRIED,
                context.getString(R.string.nature_of_goods_to_be_carried)
            )
            binding.goodsTxt.text = langSession.getPrefsData(
                LanguageConstants.TEMP_GOODS,
                context.getString(R.string.goods)
            )
            binding.goodDetail.hint = langSession.getPrefsData(
                LanguageConstants.TEMP_GOODS_DETAILSDESC,
                context.getString(R.string.goods_detail_if_goods_is_other_please_mention_here)
            )
            binding.reset.text = langSession.getPrefsData(
                LanguageConstants.BTN_RESET,
                context.getString(R.string.reset)
            )
            binding.idNextService.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_NEXT,
                context.getString(R.string.next)
            )


        }

        fun vahan_renewal_of_permit2(context: Context, binding: ActivityRenewalOfPermitBinding) {

            var langSession = LanguageKeySession(context)

            binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                LanguageConstants.Renewal_Permit,
                "Renewal of State Permit"
            )

            binding.areaDetail.text = langSession.getPrefsData(
                LanguageConstants.RP_PREVIOUSPERMIT_DETAIL,
                context.getString(R.string.previous_permit_details)
            )
            binding.withinGujarat.text = langSession.getPrefsData(
                LanguageConstants.WITHIN_GUJARAT,
                context.getString(R.string.within_gujarat)
            )
            binding.otherArea.text = langSession.getPrefsData(
                LanguageConstants.RP_OTHERAREA,
                context.getString(R.string.other_area)
            )
            binding.areaSelected.text = langSession.getPrefsData(
                LanguageConstants.RP_OTHERAREA,
                context.getString(R.string.area_selected)
            )
            binding.optionalDetails.text = langSession.getPrefsData(
                LanguageConstants.RP_OPTIONAL_DETAILS,
                context.getString(R.string.optional_details)
            )
            binding.enterParkingTxt.text = langSession.getPrefsData(
                LanguageConstants.RP_PARKING_TITLE,
                context.getString(R.string.parking_place)
            )
            binding.enterParking.hint = langSession.getPrefsData(
                LanguageConstants.RP_PARKING,
                context.getString(R.string.enter_parking_place)
            )
            binding.purposeOfJourneyTxt.text = langSession.getPrefsData(
                LanguageConstants.RP_PURPOSE_TITLE,
                context.getString(R.string.purpose_of_journey)
            )
            binding.purposeOfJourney.hint = langSession.getPrefsData(
                LanguageConstants.RP_PURPOSE_JOURNEY,
                context.getString(R.string.enter_purpose_of_journey)
            )
            binding.reset.text = langSession.getPrefsData(
                LanguageConstants.BTN_RESET,
                context.getString(R.string.reset)
            )
            binding.idNextService.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )
        }

        fun nominee_activity(context: Context, binding: NomineeLayoutBinding) {

            var langSession = LanguageKeySession(context)
            binding.nomineeName.text = langSession.getPrefsData(
                LanguageConstants.ADD_NOMNNAME,
                context.getString(R.string.nominee_name)
            )
            binding.regNoEt.hint = langSession.getPrefsData(
                LanguageConstants.ENTERADD_NOMNNAME,
                context.getString(R.string.enter_nominee_name)
            )
            binding.chassisNo.text = langSession.getPrefsData(
                LanguageConstants.ADD_NOMNWITHRELATION,
                context.getString(R.string.relation_with_nominee)
            )
            binding.nominationDate.text = langSession.getPrefsData(
                LanguageConstants.ADD_NOMNDATE,
                context.getString(R.string.nomination_date)
            )
            binding.nominationdateSelection.text = langSession.getPrefsData(
                LanguageConstants.EDIT_ENTER_DOB,
                context.getString(R.string.dd_mm_yyyy)
            )
            binding.idSubmit.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )
            binding.idCancel.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_CANCEL,
                context.getString(R.string.cancel)
            )
        }

        fun compoundingFees(context: Context, binding: ActivityCompoundingFee2Binding) {

            var langSession = LanguageKeySession(context)
            binding.vehicleNumber.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_NO_DLYYXX0000,
                context.getString(R.string.vehicle_no_dlyyxx0000)
            )
            binding.vehicleView.text = langSession.getPrefsData(
                LanguageConstants.VIEW_VEHICLE_DETAILS,
                context.getString(R.string.view_vehicle_details)
            )
            binding.applNoTv.text = langSession.getPrefsData(
                LanguageConstants.FEE_AMOUNT,
                context.getString(R.string.fee_amount)
            )
            binding.fineAmountTv.text = langSession.getPrefsData(
                LanguageConstants.FINE_AMOUNT,
                context.getString(R.string.fine_amount)
            )
            binding.totalAmountTv.text = langSession.getPrefsData(
                LanguageConstants.TOTAL_AMOUNT,
                context.getString(R.string.total_amount)
            )
            binding.paynow.text = langSession.getPrefsData(
                LanguageConstants.BTN_PAY_NOW,
                context.getString(R.string.pay_now)
            )
        }

        fun missclaneousFees(context: Context, binding: ActivityMiscellaneousFeePaymentBinding) {

            var langSession = LanguageKeySession(context)
            binding.vehicleNumberTv.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_NO_DLYYXX0000,
                context.getString(R.string.vehicle_no_dlyyxx0000)
            )
            binding.missfeetobepaid.text = langSession.getPrefsData(
                LanguageConstants.MISC_FEETOBEPAID,
                context.getString(R.string.miscellaneous_fee_to_be_paid)
            )
            binding.feeAmountTxt.text = langSession.getPrefsData(
                LanguageConstants.FEE_AMOUNT,
                context.getString(R.string.fee_amount)
            )
            binding.feeAmount.hint = langSession.getPrefsData(
                LanguageConstants.MISC_ENTERFEE,
                context.getString(R.string.enter_fee_amount)
            )
            binding.fineAmountTxt.text = langSession.getPrefsData(
                LanguageConstants.FINE_AMOUNT,
                context.getString(R.string.fine_amount)
            )
            binding.fineAmount.hint = langSession.getPrefsData(
                LanguageConstants.MISC_ENTERFINE,
                context.getString(R.string.enter_fine_amount)
            )

            binding.totalAmountTxt.text = langSession.getPrefsData(
                LanguageConstants.TOTAL_AMOUNT,
                context.getString(R.string.total_amount)
            )
            binding.totalAmount.hint = langSession.getPrefsData(
                LanguageConstants.TOTAL_AMOUNT,
                context.getString(R.string.total_amount)
            )
            binding.notes.text = langSession.getPrefsData(
                LanguageConstants.MISC_FEENOTE,
                context.getString(R.string.note_please_enter_the_fee_details_to_be_paid)
            )
            binding.btnSubmit.text = langSession.getPrefsData(
                LanguageConstants.BTN_PAY_NOW,
                context.getString(R.string.pay_now)
            )
        }

        fun alterationOfVehicle(
            context: Context,
            binding: ActivityVahanAlterationOfVehicleBinding
        ) {

            var langSession = LanguageKeySession(context)
            binding.vehicleNumberTv.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_NO_DLYYXX0000,
                context.getString(R.string.vehicle_no_dlyyxx0000)
            )
            binding.vehicleView.text = langSession.getPrefsData(
                LanguageConstants.VIEW_VEHICLE_DETAILS,
                context.getString(R.string.view_vehicle_details)
            )
            binding.bodyTypeText.text = langSession.getPrefsData(
                LanguageConstants.ALTVH_BODYTYPE,
                context.getString(R.string.body_type)
            )
            binding.bodyType.hint = langSession.getPrefsData(
                LanguageConstants.ALTVH_BODYTYPE,
                context.getString(R.string.body_type)
            )
            binding.seatingCapacityTxt.text = langSession.getPrefsData(
                LanguageConstants.ALTVH_SEATCAP,
                context.getString(R.string.seating_capacity)
            )
            binding.seatingCapacity.hint = langSession.getPrefsData(
                LanguageConstants.ALTVH_SEATCAP,
                context.getString(R.string.seating_capacity)
            )
            binding.standingCapacityTxt.text = langSession.getPrefsData(
                LanguageConstants.ALTVH_STANDCAP,
                context.getString(R.string.standing_capacity)
            )
            binding.standingCapacity.hint = langSession.getPrefsData(
                LanguageConstants.ALTVH_STANDCAP,
                context.getString(R.string.standing_capacity)
            )
            binding.sleeperCapacityTxt.text = langSession.getPrefsData(
                LanguageConstants.ALTVH_SLEEPERCAP,
                context.getString(R.string.sleeper_capacity)
            )
            binding.sleeperCapacity.hint = langSession.getPrefsData(
                LanguageConstants.ALTVH_SLEEPERCAP,
                context.getString(R.string.sleeper_capacity)
            )
            binding.noOfCylindersTxt.text = langSession.getPrefsData(
                LanguageConstants.ALTVH_NOCYLND,
                context.getString(R.string.no_of_cylinders)
            )
            binding.noOfCylinders.hint = langSession.getPrefsData(
                LanguageConstants.ALTVH_NOCYLND,
                context.getString(R.string.no_of_cylinders)
            )
            binding.unladenWeightTxt.text = langSession.getPrefsData(
                LanguageConstants.ALTVH_UNLADENWGHT,
                context.getString(R.string.unladen_weight_kg)
            )
            binding.unladenWeight.hint = langSession.getPrefsData(
                LanguageConstants.ALTVH_UNLADENWGHT,
                context.getString(R.string.unladen_weight_kg)
            )
            binding.ladenWeightTxt.text = langSession.getPrefsData(
                LanguageConstants.ALTVH_LADENWGHT,
                context.getString(R.string.laden_weight_kg)
            )
            binding.ladenWeight.hint = langSession.getPrefsData(
                LanguageConstants.ALTVH_LADENWGHT,
                context.getString(R.string.laden_weight_kg)
            )
            binding.horsePowerTxt.text = langSession.getPrefsData(
                LanguageConstants.ALTVH_HORSEPOWER,
                context.getString(R.string.horse_power)
            )
            binding.horsePower.hint = langSession.getPrefsData(
                LanguageConstants.ALTVH_HORSEPOWER,
                context.getString(R.string.horse_power)
            )
            binding.fuelTxt.text = langSession.getPrefsData(
                LanguageConstants.ALTVH_FUEL,
                context.getString(R.string.fuel)
            )
            binding.colorTxt.text = langSession.getPrefsData(
                LanguageConstants.ALTVH_COLOR,
                context.getString(R.string.color)
            )
            binding.color.hint = langSession.getPrefsData(
                LanguageConstants.ALTVH_COLOR,
                context.getString(R.string.color)
            )
            binding.wheelbaseTxt.text = langSession.getPrefsData(
                LanguageConstants.ALTVH_WHEELBASE,
                context.getString(R.string.wheelbase)
            )
            binding.wheelbase.hint = langSession.getPrefsData(
                LanguageConstants.ALTVH_WHEELBASE,
                context.getString(R.string.wheelbase)
            )
            binding.cubicCapacityTxt.text = langSession.getPrefsData(
                LanguageConstants.ALTVH_CUBICCAP,
                context.getString(R.string.cubic_capacity)
            )
            binding.cubicCapacity.hint = langSession.getPrefsData(
                LanguageConstants.ALTVH_CUBICCAP,
                context.getString(R.string.cubic_capacity)
            )
            binding.acFittedTxt.text = langSession.getPrefsData(
                LanguageConstants.ALTVH_ACFITTED,
                context.getString(R.string.ac_fitted)
            )
            binding.audioFittedTxt.text = langSession.getPrefsData(
                LanguageConstants.ALTVH_AUDIOFITTED,
                context.getString(R.string.audio_fitted)
            )
            binding.videoFittedTxt.text = langSession.getPrefsData(
                LanguageConstants.ALTVH_VIDEOFITTED,
                context.getString(R.string.video_fitted)
            )
            binding.heightTxt.text = langSession.getPrefsData(
                LanguageConstants.ALTVH_HEIGTHMM,
                context.getString(R.string.height_mm)
            )
            binding.height.hint = langSession.getPrefsData(
                LanguageConstants.ALTVH_HEIGTHMM,
                context.getString(R.string.height_mm)
            )
            binding.lengthTxt.text = langSession.getPrefsData(
                LanguageConstants.ALTVH_LENGTHMM,
                context.getString(R.string.length_mm)
            )
            binding.length.hint = langSession.getPrefsData(
                LanguageConstants.ALTVH_LENGTHMM,
                context.getString(R.string.length_mm)
            )
            binding.widthTxt.text = langSession.getPrefsData(
                LanguageConstants.ALTVH_WIDTHMM,
                context.getString(R.string.width_mm)
            )
            binding.width.hint = langSession.getPrefsData(
                LanguageConstants.ALTVH_WIDTHMM,
                context.getString(R.string.width_mm)
            )
            binding.btnSubmit.text = langSession.getPrefsData(
                LanguageConstants.SUBMIT_REQUEST,
                context.getString(R.string.submit_request)
            )

        }

        fun allocate_status_detail(
            context: Context,
            binding: ActivityAllocateStatusDetailsBinding
        ) {

            var langSession = LanguageKeySession(context)
            binding.tvRegNo.text = langSession.getPrefsData(
                LanguageConstants.FANCYNO_REGNNO,
                context.getString(R.string.reg_no)
            )
            binding.ackNumberTxt.text = langSession.getPrefsData(
                LanguageConstants.FANCYNO_ACKNO,
                context.getString(R.string.acknowlegement_no)
            )
            binding.receiptNumberText.text = langSession.getPrefsData(
                LanguageConstants.CP_RECEIPT_NUMBER,
                context.getString(R.string.receipt_no)
            )
            binding.ownerNameText.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_OWNER_NAME,
                context.getString(R.string.owner_name)
            )
            binding.fatherNameTxt.text = langSession.getPrefsData(
                LanguageConstants.FANCYNO_FATHERNAME,
                context.getString(R.string.father_name)
            )
            binding.mobileNoTxt.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_MOB_NO,
                context.getString(R.string.mobile_no)
            )
            binding.addressTxt.text = langSession.getPrefsData(
                LanguageConstants.address,
                context.getString(R.string.address_l)
            )
            binding.pincodeText.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_PINCODE,
                context.getString(R.string.pincode)
            )
            binding.stateTxt.text = langSession.getPrefsData(
                LanguageConstants.label_challan_state,
                context.getString(R.string.state)
            )
            binding.rtoTxt.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_RTO,
                context.getString(R.string.rto)
            )
            binding.reserveAmtTxt.text = langSession.getPrefsData(
                LanguageConstants.FANCYNO_RESERVEEMDPRICE,
                context.getString(R.string.reserve_emd_price)
            )
            binding.auctionAmtTxt.text = langSession.getPrefsData(
                LanguageConstants.FANCYNO_FINALAUCTIONPRICE,
                context.getString(R.string.final_auction_price)
            )
            binding.bookDateTxt.text = langSession.getPrefsData(
                LanguageConstants.FANCYNO_BOOKINGDATE,
                context.getString(R.string.booking_date)
            )
            binding.allotedTxt.text = langSession.getPrefsData(
                LanguageConstants.FANCYNO_ALLOTMENTTYPE,
                context.getString(R.string.allotment_type)
            )
            binding.statusTxt.text = langSession.getPrefsData(
                LanguageConstants.BTN_CHALLAN_STATUS,
                context.getString(R.string.status)
            )
        }

        fun allotment_letter_activity(context: Context, binding: ActivityAllotmentLetterBinding) {

            var langSession = LanguageKeySession(context)
            binding.applicationNo.text = langSession.getPrefsData(
                LanguageConstants.lbl_Receipt_No,
                context.getString(R.string.receipt_no)
            )
            binding.txtRcptnumber.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_FANCYRECPNO,
                context.getString(R.string.enter_receipt_no)
            )
            binding.idSubmit.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )
            binding.idCancel.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_CANCEL,
                context.getString(R.string.cancel)
            )
        }

        fun allotment_letter_detail(
            context: Context,
            binding: ActivityAllotmentLetterDetailsBinding
        ) {

            var langSession = LanguageKeySession(context)
            binding.tvRegNo.text = langSession.getPrefsData(
                LanguageConstants.FANCYNO_REGNNO,
                context.getString(R.string.reg_no)
            )
            binding.ackNumberTxt.text = langSession.getPrefsData(
                LanguageConstants.FANCYNO_ACKNO,
                context.getString(R.string.acknowlegement_no)
            )
            binding.receiptNumberText.text = langSession.getPrefsData(
                LanguageConstants.CP_RECEIPT_NUMBER,
                context.getString(R.string.receipt_no)
            )
            binding.ownerNameText.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_OWNER_NAME,
                context.getString(R.string.owner_name)
            )
            binding.fatherNameTxt.text = langSession.getPrefsData(
                LanguageConstants.FANCYNO_FATHERNAME,
                context.getString(R.string.father_name)
            )
            binding.mobileNoTxt.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_MOB_NO,
                context.getString(R.string.mobile_no)
            )
            binding.addressTxt.text = langSession.getPrefsData(
                LanguageConstants.address,
                context.getString(R.string.address_l)
            )
            binding.pincodeText.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_PINCODE,
                context.getString(R.string.pincode)
            )
            binding.stateTxt.text = langSession.getPrefsData(
                LanguageConstants.label_challan_state,
                context.getString(R.string.state)
            )
            binding.rtoTxt.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_RTO,
                context.getString(R.string.rto)
            )
            binding.reserveAmtTxt.text = langSession.getPrefsData(
                LanguageConstants.FANCYNO_RESERVEEMDPRICE,
                context.getString(R.string.reserve_emd_price)
            )

            binding.bookDateTxt.text = langSession.getPrefsData(
                LanguageConstants.FANCYNO_BOOKINGDATE,
                context.getString(R.string.booking_date)
            )
            binding.allotedTxt.text = langSession.getPrefsData(
                LanguageConstants.FANCYNO_ALLOTMENTTYPE,
                context.getString(R.string.allotment_type)
            )
            binding.fancyNoTxt.text = langSession.getPrefsData(
                LanguageConstants.BTN_CHALLAN_STATUS,
                context.getString(R.string.fancy_no)
            )

        }

        fun auction_status(context: Context, binding: ActivityAuctionStatusBinding) {

            var langSession = LanguageKeySession(context)
            binding.applicationNo.text = langSession.getPrefsData(
                LanguageConstants.FANCYNO_ACKNO,
                context.getString(R.string.acknowledgement_no)
            )
            binding.txtAcknumber.hint = langSession.getPrefsData(
                LanguageConstants.FANCYNO_ENTERACKNO,
                context.getString(R.string.enter_acknowledgement_no)
            )
            binding.idSubmit.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )
            binding.idCancel.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_CANCEL,
                context.getString(R.string.cancel)
            )

        }

        fun available_fancy_number_list(
            context: Context,
            binding: ActivityAvailableFancyNumberListBinding
        ) {

            var langSession = LanguageKeySession(context)
            binding.numberEt.hint = langSession.getPrefsData(
                LanguageConstants.LABEL_SEARCH,
                context.getString(R.string.search)
            )
            binding.searchTv.text = langSession.getPrefsData(
                LanguageConstants.LABEL_SEARCH,
                context.getString(R.string.search)
            )
        }

        fun available_fancy_number_status(
            context: Context,
            binding: ActivityAvailableFancyNumberStatusBinding
        ) {

            var langSession = LanguageKeySession(context)
            binding.stateName.text = langSession.getPrefsData(
                LanguageConstants.lbl_State_Name,
                context.getString(R.string.state_name)
            )
            binding.vahanReason.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_RTO,
                context.getString(R.string.rto)
            )
            binding.btnSubmit.text = langSession.getPrefsData(
                LanguageConstants.BTN_CHALLAN_GET_DETAILS,
                context.getString(R.string.get_details)
            )
        }

        fun fancy_fee_receipt(context: Context, binding: ActivityFancyFeeReceiptBinding) {

            var langSession = LanguageKeySession(context)
            binding.stateName.text = langSession.getPrefsData(
                LanguageConstants.lbl_State_Name,
                context.getString(R.string.state_name)
            )
            binding.applicationNo.text = langSession.getPrefsData(
                LanguageConstants.lbl_Receipt_No,
                context.getString(R.string.receipt_no)
            )
            binding.txtRcptnumber.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_FANCYRECPNO,
                context.getString(R.string.enter_receipt_no)
            )
            binding.btnSubmit.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )
        }

        fun running_auction(context: Context, binding: ActivityRunningAuctionBinding) {
            var langSession = LanguageKeySession(context)
            binding.stateName.text = langSession.getPrefsData(
                LanguageConstants.lbl_State_Name,
                context.getString(R.string.state_name)
            )
            binding.vahanReason.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_RTO,
                context.getString(R.string.rto)
            )
            binding.btnSubmit.text = langSession.getPrefsData(
                LanguageConstants.BTN_CHALLAN_GET_DETAILS,
                context.getString(R.string.get_details)
            )
        }

        fun checkpost_receipt_details(
            context: Context,
            binding: ActivityCheckPostReceiptDetailsBinding
        ) {
            var langSession = LanguageKeySession(context)

            binding.include3.serviceLabel.text = langSession.getPrefsData(
                LanguageConstants.CHECKPOSTRECEIPTSTATUS,
                context.getString(R.string.verify_check_post_details)
            )

            binding.topTitleTv.text = langSession.getPrefsData(
                LanguageConstants.lbl_State_Name,
                context.getString(R.string.state_name)
            )
            binding.tvOwnerName.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_OWNER_NAME,
                context.getString(R.string.owner_name)
            )
            binding.vehicleNumberTxt.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_NO,
                context.getString(R.string.vehicle_no)
            )
            binding.receiptNumberText.text = langSession.getPrefsData(
                LanguageConstants.lbl_Receipt_No,
                context.getString(R.string.receipt_no)
            )
            binding.paymentDateText.text = langSession.getPrefsData(
                LanguageConstants.paymentDate,
                context.getString(R.string.payment_date)
            )
            binding.vehicleClassTxt.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_CLASS,
                context.getString(R.string.vehicle_class)
            )
            binding.vehcileTypeTxt.text = langSession.getPrefsData(
                LanguageConstants.CP_VEHICLE_TYPE,
                context.getString(R.string.vehcile_type)
            )
            binding.chassisNoTxt.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_CHASSIS_NO,
                context.getString(R.string.chasis_no)
            )
            binding.taxFromText.text = langSession.getPrefsData(
                LanguageConstants.LBL_TAX_FROM,
                context.getString(R.string.tax_from)
            )
            binding.taxUptoTxt.text = langSession.getPrefsData(
                LanguageConstants.TAX_UPTO,
                context.getString(R.string.tax_upto)
            )
            binding.amountTxt.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_AMOUNT,
                context.getString(R.string.amount)
            )
            binding.taxModeTxt.text = langSession.getPrefsData(
                LanguageConstants.TAX_MODE,
                context.getString(R.string.tax_mode)
            )
            binding.paymentModeTxt.text = langSession.getPrefsData(
                LanguageConstants.CP_PAYMENT_MODE,
                context.getString(R.string.payment_mode)
            )
            binding.paymentStatusTxt.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_PAYMENT_STATUS,
                context.getString(R.string.payment_status)
            )
        }

        fun checkpost_receipt_status(
            context: Context,
            binding: ActivityCheckPostReceiptStatusBinding
        ) {
            var langSession = LanguageKeySession(context)

            binding.topBack.vahanServiceLable.text = langSession.getPrefsData(
                LanguageConstants.CHECKPOSTRECEIPTSTATUS,
                context.getString(R.string.verify_check_post_details)
            )

            binding.noticeNoRb.text = langSession.getPrefsData(
                LanguageConstants.lbl_Receipt_No,
                context.getString(R.string.receipt_no)
            )
            binding.vehicleNoRb.text = langSession.getPrefsData(
                LanguageConstants.label_challan_vehicle_no,
                context.getString(R.string.vehicle_no)
            )
            binding.inputEt.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_FANCYRECPNO,
                context.getString(R.string.enter_receipt_no)
            )
            binding.taxhead.text = langSession.getPrefsData(
                LanguageConstants.CP_FOR_STATE,
                context.getString(R.string.for_state)
            )
            binding.enterVehicleNumber.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_VEHICLE_NO,
                context.getString(R.string.enter_vehicle_no)
            )

            binding.getDetailsTv.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_GET_DETAILS,
                context.getString(R.string.get_details)
            )
        }

        fun checkpost_search_list(context: Context, binding: ActivityCheckPostSearchListBinding) {
            var langSession = LanguageKeySession(context)

            binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                LanguageConstants.CHECKPOSTRECEIPTSTATUS,
                context.getString(R.string.verify_check_post_details)
            )
            binding.numberEt.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_FANCYRECPNO,
                context.getString(R.string.enter_receipt_number)
            )
            binding.searchTv.text = langSession.getPrefsData(
                LanguageConstants.LABEL_SEARCH,
                context.getString(R.string.search)
            )
            binding.totalNoticeCountTv.text = langSession.getPrefsData(
                LanguageConstants.TOTAL_CHECKPOST_STATUS,
                context.getString(R.string.total_checkpost_status)
            )
            binding.noNoticeFoundTv.text = langSession.getPrefsData(
                LanguageConstants.TOTAL_CHECKPOST_STATUS,
                context.getString(R.string.no_checkpost_receipt_found)
            )

        }


        fun download_checkpost_reciept(
            context: Context,
            binding: ActivityDownloadCheckPostReceipt2Binding
        ) {
            var langSession = LanguageKeySession(context)
            binding.forstateTv.text = langSession.getPrefsData(
                LanguageConstants.CP_FOR_STATE,
                context.getString(R.string.for_state)
            )
            binding.selectStateName.text = langSession.getPrefsData(
                LanguageConstants.FANCYNO_SELECTSTATENAME,
                context.getString(R.string.select_state_name)
            )
            binding.vehicleTv.text = langSession.getPrefsData(
                LanguageConstants.label_challan_vehicle_no,
                context.getString(R.string.vehicle_no)
            )
            binding.txtVehicleNo.hint = langSession.getPrefsData(
                LanguageConstants.LABEL_CHALLAN_ENTER_VEHICLE_NO,
                context.getString(R.string.enter_vehicle_number)
            )
            binding.reset.text = langSession.getPrefsData(
                LanguageConstants.BTN_RESET,
                context.getString(R.string.reset)
            )
            binding.idGetDetailsService.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_GET_DETAILS,
                context.getString(R.string.get_details)
            )

        }


        fun WithdrawnAppDetails(context: Context, sw: ServiceWithdrawnApplDetailsBinding) {

            var langSession = LanguageKeySession(context)

            sw.applicantDate.hint =
                langSession.getPrefsData(
                    LanguageConstants.EDIT_DL_SERV_DOB,
                    "Enter Date of Birth"
                )

            sw.myDateOfBirth.text =
                langSession.getPrefsData(
                    LanguageConstants.LBL_DOB,
                    "Date of Birth"
                )

            sw.myApplicationNo.text =
                langSession.getPrefsData(
                    LanguageConstants.VAHAN_APPLICATION_NAME,
                    context.getString(R.string.application_no_mend)
                )
            sw.applicationNoEt.hint =
                langSession.getPrefsData(
                    LanguageConstants.VAHAN_ENTER_APPLICATION_NO,
                    context.getString(R.string.enter_application_no)
                )

            sw.submitTv.text =
                langSession.getPrefsData(
                    LanguageConstants.VAHAN_BTN_SUBMIT,
                    context.getString(R.string.submit)
                )
            sw.cancelTv.text =
                langSession.getPrefsData(
                    LanguageConstants.VAHAN_BTN_CANCEL,
                    context.getString(R.string.cancel)
                )
        }

        fun WithdrawnOtp(context: Context, sw: ServiceWithdrawnOtpVerifyBinding) {

            var langSession = LanguageKeySession(context)

            sw.tvDlNo.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_NO,
                context.getString(R.string.driving_license_no)
            )

            sw.txtMobNumber.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_NO,
                context.getString(R.string.driving_license_no)
            )

            sw.txtMobNumber.text = langSession.getPrefsData(
                LanguageConstants.EDIT_MOBILE_NO,
                context.getString(R.string.mobile_no)
            )

            sw.mobNumber.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_MOB_NO,
                context.getString(R.string.enter_mobile_no)
            )

            sw.resetButton.text = langSession.getPrefsData(
                LanguageConstants.BUTTON_CANCEL,
                context.getString(R.string.cancel)
            )

            sw.generateOtp.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_GEN_OTP,
                context.getString(R.string.generate_otp)
            )

        }

        fun WithdrawnList(context: Context, sw: SelectedWithdrawnListBinding) {

            var langSession = LanguageKeySession(context)

            sw.applNo.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_APPLICATION_NO,
                context.getString(R.string.application_no)
            )

            sw.fullName.text = langSession.getPrefsData(
                LanguageConstants.LABEL_APPLICANT_NAME,
                context.getString(R.string.applicant_name)
            )

            sw.dob.text = langSession.getPrefsData(
                LanguageConstants.LBL_DOB,
                context.getString(R.string.dob)
            )

            sw.cancelBtn.text = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_MOB_NO,
                context.getString(R.string.enter_mobile_no)
            )

            sw.submitBtn.text = langSession.getPrefsData(
                LanguageConstants.BUTTON_CANCEL,
                context.getString(R.string.cancel)
            )
        }

        fun LLNoCheck(context: Context, binding: ActivityDlAppBinding) {
            val langSession = LanguageKeySession(context)
            binding.tvDlNo.text = langSession.getPrefsData(
                LanguageConstants.lrng_lic_number,
                context.getString(R.string.ll_driving_license_number)
            )

            binding.clNumber.hint = langSession.getPrefsData(
                LanguageConstants.edit_ll_number_text,
                context.getString(R.string.enter_ll_driving_license_number)
            )

            binding.chassiNumber.text = langSession.getPrefsData(
                LanguageConstants.LBL_DOB,
                context.getString(R.string.dob)
            )

            binding.btnReset.text = langSession.getPrefsData(
                LanguageConstants.BTN_RESET,
                context.getString(R.string.reset)
            )

            binding.btnSubmit.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )

            binding.dlDob.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_DOB,
                context.getString(R.string.enter_date_of_birth)
            )
        }

        fun dlPersonalDetails(context: Context, binding: ActivityDlPersonalDetailsBinding) {
            val langSession = LanguageKeySession(context)

            binding.txtappdetails.text = langSession.getPrefsData(
                LanguageConstants.personal_details,
                context.getString(R.string.personal_details)
            )

            binding.txtApplicantName.text = langSession.getPrefsData(
                LanguageConstants.name_of_applicant,
                context.getString(R.string.name_of_applicant_ll)
            )

            binding.etApplicantName.hint = langSession.getPrefsData(
                LanguageConstants.PLEASE_ENTER_FIRST_NAME,
                context.getString(R.string.enter_first_name)
            )
            binding.etApplicantmdlName.hint = langSession.getPrefsData(
                LanguageConstants.enter_mdl_name,
                context.getString(R.string.enter_middle_name)
            )
            binding.etApplicantlastName.hint = langSession.getPrefsData(
                LanguageConstants.PLEASE_ENTER_LAST_NAME,
                context.getString(R.string.enter_last_name)
            )
            binding.txtAppFullName.text = langSession.getPrefsData(
                LanguageConstants.full_name_as_per_records,
                context.getString(R.string.full_name_txt)
            )
            binding.txtFullNameVal.hint = langSession.getPrefsData(
                LanguageConstants.enter_full_name_as_record,
                context.getString(R.string.enter_full_name_as_per_record)
            )
            binding.txtRelation.text = langSession.getPrefsData(
                LanguageConstants.LABEL_RELATION,
                context.getString(R.string.relation_is)
            )
            binding.txtrelfnameval.hint = langSession.getPrefsData(
                LanguageConstants.PLEASE_ENTER_FIRST_NAME,
                context.getString(R.string.enter_first_name)
            )
            binding.txtrelmnameval.hint = langSession.getPrefsData(
                LanguageConstants.enter_mdl_name,
                context.getString(R.string.enter_middle_name)
            )
            binding.txtrellnameval.hint = langSession.getPrefsData(
                LanguageConstants.PLEASE_ENTER_LAST_NAME,
                context.getString(R.string.enter_last_name)
            )

            binding.txtGender.text = langSession.getPrefsData(
                LanguageConstants.appl_gender,
                context.getString(R.string.gender)
            )
            binding.femaleRb.text = langSession.getPrefsData(
                LanguageConstants.appl_female,
                context.getString(R.string.female)
            )
            binding.maleRb.text = langSession.getPrefsData(
                LanguageConstants.appl_male,
                context.getString(R.string.male)
            )

            binding.transgenderRb.text = langSession.getPrefsData(
                LanguageConstants.appl_trans,
                context.getString(R.string.transgender)
            )

            binding.txtDob.text = langSession.getPrefsData(
                LanguageConstants.LBL_DOB,
                context.getString(R.string.dob_txt)
            )
            binding.dlDob.text = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_DOB,
                context.getString(R.string.enter_date_of_birth)
            )
            binding.txtBirthPlace.text = langSession.getPrefsData(
                LanguageConstants.birth_place,
                context.getString(R.string.birth_place)
            )
            binding.etBirthPlace.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_ENTER_BIRTH_PLAC,
                context.getString(R.string.enter_birth_place)
            )
            binding.txtReligion.text = langSession.getPrefsData(
                LanguageConstants.country_of_birth,
                context.getString(R.string.country_birth_ll)
            )
            binding.etCountryName.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_COUNTRY,
                context.getString(R.string.select_country)
            )
            binding.txtEducationQ.text = langSession.getPrefsData(
                LanguageConstants.education_qualification,
                context.getString(R.string.education_qualification)
            )
            binding.txtBloodGroup.text = langSession.getPrefsData(
                LanguageConstants.BLOOD_GROUP,
                context.getString(R.string.blood_group)
            )
            binding.txtEmailId.text = langSession.getPrefsData(
                LanguageConstants.Email_id,
                context.getString(R.string.email_id)
            )
            binding.etEmailId.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_EMAIL,
                context.getString(R.string.enter_email)
            )
            binding.txtMobileNo.text = langSession.getPrefsData(
                LanguageConstants.EDIT_MOBILE_NO,
                context.getString(R.string.mobile_number_txt)
            )
            binding.etMobileNo.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_MOB_NO,
                context.getString(R.string.enter_mobile_number_hint)
            )
            binding.txtAltMobileNo.text = langSession.getPrefsData(
                LanguageConstants.emergency_mobile_no,
                context.getString(R.string.emergency_mob_number_ll)
            )
            binding.etAltMobileNo.hint = langSession.getPrefsData(
                LanguageConstants.enter_alt_mob_number,
                context.getString(R.string.enter_alt_mobile_number_hint)
            )

            binding.etAltMobileNo.hint = langSession.getPrefsData(
                LanguageConstants.enter_alt_mob_number,
                context.getString(R.string.enter_alt_mobile_number_hint)
            )
            binding.etAltMobileNo.hint = langSession.getPrefsData(
                LanguageConstants.enter_alt_mob_number,
                context.getString(R.string.enter_alt_mobile_number_hint)
            )

            binding.txtIdentificationMark1.text = langSession.getPrefsData(
                LanguageConstants.id_marks_ll,
                context.getString(R.string.id_marks_ll)
            )
            binding.txtIdentificationMark2.text = langSession.getPrefsData(
                LanguageConstants.ident_mark_2,
                context.getString(R.string.identification_mark_2)
            )

            binding.btnNext.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_NEXT,
                context.getString(R.string.next)
            )
        }

        fun dlAddressDetails(context: Context, binding: ActivityDlAddressDetailsBinding) {
            val langSession = LanguageKeySession(context)

            binding.tvNewCurrAddrDetail.text = langSession.getPrefsData(
                LanguageConstants.CURRENT_ADDRESS,
                context.getString(R.string.current_address)
            )
            binding.tvState.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_STATE,
                context.getString(R.string.state_coa)
            )
            binding.tvDistrict.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_DISTRICT,
                context.getString(R.string.district_coa)
            )
            binding.tvTalukaBlock.text = langSession.getPrefsData(
                LanguageConstants.select_state_rto,
                context.getString(R.string.taluka_block_sarthi)
            )
            binding.villageRb.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_VILLAGE,
                context.getString(R.string.village)
            )
            binding.townRb.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_TOWN,
                context.getString(R.string.town)
            )
            binding.tvHouseDoorFlat.text = langSession.getPrefsData(
                LanguageConstants.LABEL_HOUSE_FLAT_DOOR,
                context.getString(R.string.house_door_flatno)
            )
            binding.tvStreetLocality.text = langSession.getPrefsData(
                LanguageConstants.LABEL_STREET_LOC_PS,
                context.getString(R.string.street_local_ps)
            )
            binding.tvLandmark.text = langSession.getPrefsData(
                LanguageConstants.LABEL_LOC_MARK,
                context.getString(R.string.landmark_sarthi)
            )
            binding.tvPincode.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_PINCODE,
                context.getString(R.string.pincode_coa)
            )
            binding.durationTv.text = langSession.getPrefsData(
                LanguageConstants.stay_duration,
                context.getString(R.string.duration_stay_sarthi)
            )
            binding.yearEt.hint = langSession.getPrefsData(
                LanguageConstants.year_txt,
                context.getString(R.string.year)
            )
            binding.monthsEt.hint = langSession.getPrefsData(
                LanguageConstants.month_txt,
                context.getString(R.string.month)
            )
            binding.tvNewPermAddrDetail.text = langSession.getPrefsData(
                LanguageConstants.PERMANENT_ADDRESS,
                context.getString(R.string.permanent_address_sarthi)
            )
            binding.tvStateNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_STATE,
                context.getString(R.string.state_coa)
            )
            binding.tvDistrictNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_DISTRICT,
                context.getString(R.string.district_coa)
            )
            binding.tvTalukaBlockNew.text = langSession.getPrefsData(
                LanguageConstants.select_state_rto,
                context.getString(R.string.taluka_block_sarthi)
            )
            binding.dlPermanentVillageRb.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_VILLAGE,
                context.getString(R.string.village)
            )
            binding.dlPermanentTownRb.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_TOWN,
                context.getString(R.string.town)
            )
            binding.tvHouseDoorNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_HOUSE_FLAT_DOOR,
                context.getString(R.string.house_door_flatno)
            )
            binding.tvStreetLocalityNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_STREET_LOC_PS,
                context.getString(R.string.street_local_ps)
            )
            binding.tvLandmarkNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_LOC_MARK,
                context.getString(R.string.landmark_sarthi)
            )
            binding.tvPincodeNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_PINCODE,
                context.getString(R.string.pincode_coa)
            )

            binding.submitRequest.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_NEXT,
                context.getString(R.string.next)
            )
        }

        fun dlNewCov(context: Context, binding: ActivityDlCovBinding) {
            val langSession = LanguageKeySession(context)
            binding.stateTv.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_STATE,
                context.getString(R.string.state)
            )
            binding.rtoTv.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_RTO,
                context.getString(R.string.rto)
            )
            binding.txtAppCategory.text = langSession.getPrefsData(
                LanguageConstants.select_class_vehicle,
                context.getString(R.string.select_class_of_vehcile)
            )
            binding.selectedVehicleClassTv.text = langSession.getPrefsData(
                LanguageConstants.selelcted_class_vehicle,
                context.getString(R.string.selected_following_learner_class)
            )
            binding.addDrivingSchoolTv.text = langSession.getPrefsData(
                LanguageConstants.dl_add_driving_school,
                context.getString(R.string.add_driving_school)
            )
            binding.tvNoteOrganDonate.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_NOTE_DETAIL,
                context.getString(R.string.willing_to_donate)
            )
            binding.willingToDonate.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_YES,
                context.getString(R.string.yes)
            )
            binding.notWillingToDonate.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_NO,
                context.getString(R.string.no)
            )
            binding.selfFormTv.text = langSession.getPrefsData(
                LanguageConstants.here_by_declare,
                context.getString(R.string.self_declartion)
            )
            binding.cancelTv.text = langSession.getPrefsData(
                LanguageConstants.BUTTON_CANCEL,
                context.getString(R.string.cancel)
            )
            binding.nextTv.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )
        }

        fun addDrivingSchoolDetails(context: Context, binding: ActivityDlDrivingSchoolBinding) {
            val langSession = LanguageKeySession(context)
            binding.classOfVehicleForTrainingTv.text = langSession.getPrefsData(
                LanguageConstants.vehicle_class_training,
                context.getString(R.string.class_of_vehicle_for_which_training_taken)
            )
            binding.trainingVehicleSpinner.hint = langSession.getPrefsData(
                LanguageConstants.select_class_vehicle,
                context.getString(R.string.select_class_of_vehcile)
            )
            binding.stateWiseDSchoolListTv.text = langSession.getPrefsData(
                LanguageConstants.state_school_list,
                context.getString(R.string.state_wise_driving_school)
            )
            binding.drivingSchoolSpinner.hint = langSession.getPrefsData(
                LanguageConstants.select_d_school,
                context.getString(R.string.select_d_school)
            )
            binding.enrollmentNoTv.text = langSession.getPrefsData(
                LanguageConstants.enrollment_no,
                context.getString(R.string.enrollment_no)
            )
            binding.enrollmentNoEt.hint = langSession.getPrefsData(
                LanguageConstants.enter_enrollement_no,
                context.getString(R.string.enter_enrollment_no)
            )
            binding.enrollmentDateTv.text = langSession.getPrefsData(
                LanguageConstants.enrollement_date,
                context.getString(R.string.enrollment_date)
            )
            binding.enrollmentDateEt.hint = langSession.getPrefsData(
                LanguageConstants.enter_enrollement_date,
                context.getString(R.string.enter_enrollment_date)
            )
            binding.certificateNoTv.text = langSession.getPrefsData(
                LanguageConstants.certificate_no,
                context.getString(R.string.certificate_no)
            )
            binding.certificateNoEt.hint = langSession.getPrefsData(
                LanguageConstants.enter_certificate_number,
                context.getString(R.string.enter_certificate_number)
            )
            binding.certificateDateTv.text = langSession.getPrefsData(
                LanguageConstants.certificate_date,
                context.getString(R.string.certificate_date)
            )
            binding.certificateDateEt.hint = langSession.getPrefsData(
                LanguageConstants.enter_certificate_date,
                context.getString(R.string.enter_certificate_date)
            )
            binding.trainedFromTv.text = langSession.getPrefsData(
                LanguageConstants.trained_from,
                context.getString(R.string.trained_from)
            )
            binding.trainedFromEt.hint = langSession.getPrefsData(
                LanguageConstants.enter_trained_from,
                context.getString(R.string.enter_trained_from)
            )
            binding.trainedToTv.text = langSession.getPrefsData(
                LanguageConstants.trained_to,
                context.getString(R.string.trained_to)
            )
            binding.trainedToEt.hint = langSession.getPrefsData(
                LanguageConstants.enter_trained_to,
                context.getString(R.string.enter_trained_to)
            )
            binding.saveBtn.text = langSession.getPrefsData(
                LanguageConstants.save_add_more,
                context.getString(R.string.save_add_more)
            )
            binding.saveSingleBtn.text = langSession.getPrefsData(
                LanguageConstants.LABEL_SAVE,
                context.getString(R.string.save)
            )
            binding.backBtn.text = langSession.getPrefsData(
                LanguageConstants.BTN_GO_BACK,
                context.getString(R.string.back)
            )
        }

        fun download_checkpost_tax_reciept_list(
            context: Context,
            binding: ActivityDownloadCheckpostTaxReceiptListBinding
        ) {
            var langSession = LanguageKeySession(context)

            binding.vehicleNumberTv.text = langSession.getPrefsData(
                LanguageConstants.label_challan_vehicle_no,
                context.getString(R.string.vehicle_no)
            )
            binding.bodyTypeText.text = langSession.getPrefsData(
                LanguageConstants.lbl_Receipt_No,
                context.getString(R.string.receipt_no)
            )

        }


        fun puccCertificateDownload(context: Context, sw: ActivityPucccertificateDownloadBinding) {

            var langSession = LanguageKeySession(context)
            sw.vehicleNoTxt.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_NO,
                context.getString(R.string.vehicle_no)
            )
            sw.vehicleNo.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_RC_NO_FOR_PENDING_TRANSACTION,
                context.getString(R.string.enter_vehicle_no)
            )
            sw.chasisNo.hint = langSession.getPrefsData(
                LanguageConstants.VAHAN_CHASSIS_NO_LAST_FIVE,
                context.getString(R.string.chassis_no_last_5_digits)
            )
            sw.chasisNoTxt.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_CHASSIS_NO_LAST_FIVE,
                context.getString(R.string.chassis_no_last_5_digits)
            )

            sw.btnSubmit.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )
        }

        fun nominee_main_view_screen(context: Context, binding: NominesLayoutBinding) {
            var langSession = LanguageKeySession(context)
            binding.registrationNo.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_REGISTRATION_NO,
                context.getString(R.string.registration_no)
            )
            binding.regNoEt.hint = langSession.getPrefsData(
                LanguageConstants.VAHAN_ENTER_REGISTRATION_NO,
                context.getString(R.string.enter_registration_no)
            )
            binding.chassisNo.text = langSession.getPrefsData(
                LanguageConstants.lbl_vahan_chassisNo_full,
                context.getString(R.string.chassis_no_full)
            )
            binding.chassisNoEt.hint = langSession.getPrefsData(
                LanguageConstants.VAHAN_ENTER_CHASSIS_NO,
                context.getString(R.string.enter_chasis_no)
            )
            binding.engineNo.text = langSession.getPrefsData(
                LanguageConstants.LBL_VAHAN_ENGINENO_FULL,
                context.getString(R.string.engine_no_full)
            )
            binding.engineNoEt.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_ENGINE_NO,
                context.getString(R.string.enter_engine_no)
            )
            binding.registrationDt.text = langSession.getPrefsData(
                LanguageConstants.REGISTRATION_DATE,
                context.getString(R.string.registration_dt)
            )
            binding.registrationDateEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_ENTER_DOB,
                context.getString(R.string.dd_mm_yyyy)
            )
            binding.registrationUptoDate.text = langSession.getPrefsData(
                LanguageConstants.REGISTRATION_UPTO_DATE,
                context.getString(R.string.registration_upto_date)
            )
            binding.registrationUptoEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_ENTER_DOB,
                context.getString(R.string.dd_mm_yyyy)
            )
            binding.idSubmit.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )
            binding.idCancel.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_CANCEL,
                context.getString(R.string.cancel)
            )
        }

        fun to_nominee_and_insurance_detail(
            context: Context,
            nominee: ActivityNomineeAndInsuranceDetailBinding
        ) {

            var langSession = LanguageKeySession(context)

            nominee.addNomineeDetail.text = langSession.getPrefsData(
                LanguageConstants.TO_NOMINEE_HEADER,
                context.getString(R.string.add_nominee_detail_s)
            )
            nominee.addNomineeYes.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_YES,
                context.getString(R.string.yes)
            )
            nominee.addNomineeNo.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_NO,
                context.getString(R.string.no)
            )
            nominee.vahanType.text = langSession.getPrefsData(
                LanguageConstants.ADD_NOMNNAME,
                context.getString(R.string.nominee_name)
            )
            nominee.nomineeName.hint = langSession.getPrefsData(
                LanguageConstants.ENTERADD_NOMNNAME,
                context.getString(R.string.enter_nominee_name)
            )
            nominee.vahanFinancerName.text = langSession.getPrefsData(
                LanguageConstants.TO_NOMINEE_RELATION,
                context.getString(R.string.select_relation_with_nominee)
            )
            nominee.vahanFinancerAdd.text = langSession.getPrefsData(
                LanguageConstants.TO_NOMINEEDOB_TITLE,
                context.getString(R.string.nominee_date_of_birth)
            )
            nominee.nomineeDateOfBirth.text = langSession.getPrefsData(
                LanguageConstants.TO_NOMINEE_DOB,
                context.getString(R.string.enter_nominee_date_of_birth)
            )

        }


        fun pay_tax_activity(context: Context, payTax: ActivityTaxCalculateBinding) {

            var langSession = LanguageKeySession(context)

            payTax.ownerNameTxt.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_OWNER_NAME,
                context.getString(R.string.owner_name)
            )
            payTax.viewVehicleDetail.text = langSession.getPrefsData(
                LanguageConstants.VIEW_VEHICLE_DETAILS,
                "View Vehicle Details"
            )
            payTax.resetButton.text = langSession.getPrefsData(
                LanguageConstants.BTN_RESET,
                context.getString(R.string.reset)
            )
            payTax.tvVehicleno.text =
                langSession.getPrefsData(LanguageConstants.VEHICLE_NO2, "Vehicle No.:") + " "
            payTax.viewVehicleDetail.setPaintFlags(payTax.viewVehicleDetail.getPaintFlags() or Paint.UNDERLINE_TEXT_FLAG)
            payTax.vehicle.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_CLASS,
                context.getString(R.string.owner_name)
            )
            payTax.permitType.text = langSession.getPrefsData(
                LanguageConstants.PERMIT_TYPE,
                context.getString(R.string.permit_type)
            )
            payTax.taxFrom.text = langSession.getPrefsData(
                LanguageConstants.LBL_TAX_FROM,
                context.getString(R.string.tax_from_date)
            )
            payTax.taxupto.text = langSession.getPrefsData(
                LanguageConstants.TAX_UPTO,
                context.getString(R.string.tax_upto)
            )
            payTax.receiptdate.text = langSession.getPrefsData(
                LanguageConstants.receipt_date,
                context.getString(R.string.receipt_date)
            )
            payTax.calcTaxDetails.text = langSession.getPrefsData(
                LanguageConstants.CALCULATE_TAX_DETAILS,
                context.getString(R.string.calculate_tax_details)
            )
            payTax.selectYearView.text = langSession.getPrefsData(
                LanguageConstants.ENTER_THE_NO_OF_M_Y_Q,
                context.getString(R.string.select_no_of_m_y_q)
            )
            payTax.calculatetax.text = langSession.getPrefsData(
                LanguageConstants.CALCULATE_TAX,
                context.getString(R.string.calculate_tax)
            )
            payTax.pleaseWait.text = langSession.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                context.getString(R.string.please_wait)
            )
            payTax.usercharge.text = langSession.getPrefsData(
                LanguageConstants.USER_CHARGES,
                context.getString(R.string.user_charges)
            )
            payTax.userchargetv.text = langSession.getPrefsData(
                LanguageConstants.USER_CHARGES,
                context.getString(R.string.user_charges)
            )
            payTax.totalTransactionChrg.text = langSession.getPrefsData(
                LanguageConstants.TRANSACTION_CHARGES,
                context.getString(R.string.transaction_charges)
            )
            payTax.totalTransactionChrgtv.text = langSession.getPrefsData(
                LanguageConstants.TRANSACTION_CHARGES,
                context.getString(R.string.transaction_charges)
            )
            payTax.tvfinalamount.text = langSession.getPrefsData(
                LanguageConstants.FINAL_AMOUNT,
                context.getString(R.string.final_amount)
            )
            payTax.finalamount.text = langSession.getPrefsData(
                LanguageConstants.FINAL_AMOUNT,
                context.getString(R.string.final_amount)
            )
            payTax.tvcurrentTaxAmount.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_AMOUNT,
                context.getString(R.string.amount)
            )
        }

        fun changeOtherMultiLang(
            context: Context,
            service_code: String,
            serve_value: String
        ): String {
            var languageKeySession = LanguageKeySession(context)
            if (service_code.equals("2002")) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.FANCYNO_AVAILABLESTATUS,
                    serve_value
                )
                    .toString()
            }
            if (service_code.equals("2003")) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.FANCYNO_AUCSTATUS,
                    serve_value
                )
                    .toString()
            }
            if (service_code.equals("2004")) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.FANCYNO_FEERECEIPT,
                    serve_value
                )
                    .toString()
            }
            if (service_code.equals("2005")) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.FANCYNO_VIEWALLOTMENTLETTER,
                    serve_value
                )
                    .toString()
            }
            if (service_code.equals("2001")) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.PUCC_HEADER_DOWNLOAD,
                    serve_value
                )
                    .toString()
            }
            if (service_code.equals("2007")) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.CHECKPOSTRECEIPTSTATUS,
                    serve_value
                )
                    .toString()
            }
            if (service_code.equals("2008")) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.CP_HEADER_DOWNLOAD_RECEIPT,
                    serve_value
                ).toString()
            }
            if (service_code.equals("2006")) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.FANCYNO_SHOWAUCTIONSTATUS,
                    serve_value
                )
                    .toString()
            }
            return serve_value
        }


        fun vahan_MultService_confirmation_screen(
            context: Context,
            binding: MultiserviceConfirmationBinding
        ) {
            var langSession = LanguageKeySession(context)
            binding.confirmTxt.text = langSession.getPrefsData(
                LanguageConstants.CHANGE_OF_ADDRESS_IN_RC,
                context.getString(R.string.change_of_address_in_rc)
            )
            binding.okButton.text = langSession.getPrefsData(
                LanguageConstants.BTN_OK,
                context.getString(R.string.ok_text)
            )
        }

        fun vahanMultiSelection(
            context: Context,
            service_code: String,
            serve_value: String
        ): String {
            var languageKeySession = LanguageKeySession(context)
            if (service_code.equals(VContant.HYPOTHECATION_ADDITION_PURPOSE_CODE)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.HYPOTHECATION_ADDITION,
                    context.getString(R.string.hypothecation_addition)
                ).toString()
            }
            if (service_code.equals(VContant.HYPOTHICATION_TERMINATION_PURPOSE_CODE)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.HYPOTHECATION_TERMINATION,
                    "Hypothecation Termination"
                ).toString()
            }

            if (service_code.equals(VContant.HYPOTHECATION_CONTINUATION_PURPOSE_CODE)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.HYPOTHECATION_CONTINUATION,
                    context.getString(R.string.hypothecation_continuation)
                ).toString()
            }

            if (service_code.equals(VContant.CHANGE_OF_ADDRESS_PURPOSE_CODE)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.CHANGE_OF_ADDRESS_IN_RC2,
                    context.getString(R.string.change_of_address)
                ).toString()
            }
            if (service_code.equals(VContant.NOC_PURPOSE_CODE)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.NO_OBJECTION_CERTIFICATE_NOC,
                    serve_value
                ).toString()
            }
            if (service_code.equals(VContant.DUPLICATE_RC_PURPOSE_CODE)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.ISSUE_OF_DUPLICATE_RC,
                    "Issue of Duplicate RC"
                ).toString()
            }
            if (service_code.equals(VContant.TRANFER_OF_OWNERSHIP_PURPOSE_CODE, true)) {
                if (serve_value.equals("SM", true)) {
                    return languageKeySession.getPrefsData(
                        LanguageConstants.toSellerHeader,
                        context.getString(R.string.transfer_of_ownership_seller)
                    ).toString()

                } else {
                    return languageKeySession.getPrefsData(
                        LanguageConstants.to_header,
                        context.getString(R.string.transfer_of_ownership)
                    ).toString()

                }
            }
            if (serve_value.equals("S", true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.toSellerHeader,
                    context.getString(R.string.transfer_of_ownership_seller)
                ).toString()
            }
            if (serve_value.equals("B", true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.toBuyerHeader,
                    context.getString(R.string.transfer_of_ownership)
                ).toString()
            }
            return " "
        }

        fun vahanMultiSelectionBuyer(
            context: Context,
            service_code: String,
            serve_value: String
        ): String {
            var languageKeySession = LanguageKeySession(context)
            if (service_code.equals(VContant.HYPOTHECATION_ADDITION_PURPOSE_CODE)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.HYPOTHECATION_ADDITION,
                    context.getString(R.string.hypothecation_addition)
                ).toString()
            }
            if (service_code.equals(VContant.HYPOTHICATION_TERMINATION_PURPOSE_CODE)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.HYPOTHECATION_TERMINATION,
                    "Hypothecation Termination"
                ).toString()
            }

            if (service_code.equals(VContant.HYPOTHECATION_CONTINUATION_PURPOSE_CODE)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.HYPOTHECATION_CONTINUATION,
                    context.getString(R.string.hypothecation_continuation)
                ).toString()
            }

            if (service_code.equals(VContant.CHANGE_OF_ADDRESS_PURPOSE_CODE)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.CHANGE_OF_ADDRESS_IN_RC2,
                    context.getString(R.string.change_of_address)
                ).toString()
            }
            if (service_code.equals(VContant.NOC_PURPOSE_CODE)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.NO_OBJECTION_CERTIFICATE_NOC,
                    serve_value
                ).toString()
            }
            if (service_code.equals(VContant.DUPLICATE_RC_PURPOSE_CODE)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.ISSUE_OF_DUPLICATE_RC,
                    "Issue of Duplicate RC"
                ).toString()
            }
            if (service_code.equals(VContant.TRANFER_OF_OWNERSHIP_PURPOSE_CODE, true)) {
                return languageKeySession.getPrefsData(
                    LanguageConstants.toheader,
                    context.getString(R.string.transfer_of_ownership)
                ).toString()
            }

            return " "
        }


        fun learnerLicenceAadharScree(
            context: Context,
            binding: ActivityLearnerLicenceAadharBinding
        ) {
            val langSession = LanguageKeySession(context)
            binding.stateTv.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_STATE,
                context.getString(R.string.state)
            )

            binding.stateEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_STATE,
                context.getString(R.string.select_state)
            )

            binding.rtoTv.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_RTO,
                context.getString(R.string.rto)
            )

            binding.withoutAadharRb.text = langSession.getPrefsData(
                LanguageConstants.SubmitWithoutAadhar,
                context.getString(R.string.submit_without_aadhaar_authentication)
            )

            binding.withAadharRb.text = langSession.getPrefsData(
                LanguageConstants.SubmitWithAadhar,
                context.getString(R.string.submit_via_aadhaar_authentication)
            )

            binding.mobileNoTv.text = langSession.getPrefsData(
                LanguageConstants.ApplicantMobNo,
                "Applicant Mobile No."
            )
            binding.mobileNoTv.text = "Applicant Mobile No."

            binding.mobileNoEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_MOBILE_NO,
                context.getString(R.string.mobile_no)
            )

            binding.reset.text = langSession.getPrefsData(
                LanguageConstants.BTN_RESET,
                context.getString(R.string.reset)
            )

            binding.generateOtp.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )
            binding.enterAadharOrVidTv.text = langSession.getPrefsData(
                LanguageConstants.enter_adhar_vid,
                context.getString(R.string.enter_adhar_vid)
            )
            binding.adharRadio.text = langSession.getPrefsData(
                LanguageConstants.AADHAR_NO,
                context.getString(R.string.aadhar_no)
            )
            binding.vidRadio.text = langSession.getPrefsData(
                LanguageConstants.VID,
                context.getString(R.string.vid)
            )
            binding.etOtp.hint = langSession.getPrefsData(
                LanguageConstants.enter_id_no,
                context.getString(R.string.enter_vid)
            )
            //agree_with_adhar_terms
            //agree_with_terms
            binding.adharTerm.hint = langSession.getPrefsData(
                LanguageConstants.adhar_terms,
                context.getString(R.string.agree_with_aadhar_terms)
            )
        }

        @SuppressLint("SetTextI18n")
        fun learnerLicencePersonalDetailScreen(
            context: Context,
            binding: ActivityNewLearnerPersonalDetailsBinding
        ) {
            val langSession = LanguageKeySession(context)

            binding.txtAppCategory.text = langSession.getPrefsData(
                LanguageConstants.name_of_applicant,
                context.getString(R.string.name_of_applicant_ll)
            )

            binding.firstNameLl.hint = langSession.getPrefsData(
                LanguageConstants.PLEASE_ENTER_FIRST_NAME,
                context.getString(R.string.enter_first_name)
            )
            binding.mdlNameLl.hint = langSession.getPrefsData(
                LanguageConstants.enter_mdl_name,
                context.getString(R.string.enter_middle_name)
            )
            binding.lastNameLl.hint = langSession.getPrefsData(
                LanguageConstants.PLEASE_ENTER_LAST_NAME,
                context.getString(R.string.enter_last_name)
            )
            binding.txtFullName.text = langSession.getPrefsData(
                LanguageConstants.full_name_as_per_records,
                context.getString(R.string.full_name_txt)
            )
            binding.txtFullNameVal.hint = langSession.getPrefsData(
                LanguageConstants.enter_full_name_as_record,
                context.getString(R.string.enter_full_name_as_per_record)
            )
            binding.txtRelation.text = langSession.getPrefsData(
                LanguageConstants.LABEL_RELATION,
                context.getString(R.string.relation_is)
            ) + " *"
            binding.firstNameRelLl.hint = langSession.getPrefsData(
                LanguageConstants.PLEASE_ENTER_FIRST_NAME,
                context.getString(R.string.enter_first_name)
            )
            binding.mdlNameRelLl.hint = langSession.getPrefsData(
                LanguageConstants.enter_mdl_name,
                context.getString(R.string.enter_middle_name)
            )
            binding.lastNameRelLl.hint = langSession.getPrefsData(
                LanguageConstants.PLEASE_ENTER_LAST_NAME,
                context.getString(R.string.enter_last_name)
            )

            binding.txtGender.text = langSession.getPrefsData(
                LanguageConstants.appl_gender,
                context.getString(R.string.gender)
            ) + " *"
            binding.radioFemale.text = langSession.getPrefsData(
                LanguageConstants.appl_female,
                context.getString(R.string.female)
            )
            binding.radioMale.text = langSession.getPrefsData(
                LanguageConstants.appl_male,
                context.getString(R.string.male)
            )

            binding.radiotrans.text = langSession.getPrefsData(
                LanguageConstants.appl_trans,
                context.getString(R.string.transgender)
            )

            binding.txtDob.text = langSession.getPrefsData(
                LanguageConstants.LBL_DOB,
                context.getString(R.string.dob_txt)
            ) + " *"
            binding.txtDobVal.text = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_DOB,
                context.getString(R.string.enter_date_of_birth)
            )
            binding.txtPob.text = langSession.getPrefsData(
                LanguageConstants.PlaceOfBirth,
                context.getString(R.string.ll_birthplace)
            )
            binding.txtPobVal.hint = langSession.getPrefsData(
                LanguageConstants.PlaceOfBirth,
                context.getString(R.string.ll_birthplace)
            )
            binding.txtBirthCon.text = langSession.getPrefsData(
                LanguageConstants.country_of_birth,
                context.getString(R.string.country_birth_ll)
            )
            binding.txtQualication.text = langSession.getPrefsData(
                LanguageConstants.education_qualification,
                context.getString(R.string.education_qualification_ll)
            ) + " *"
            binding.txtBloodGrp.text = langSession.getPrefsData(
                LanguageConstants.BLOOD_GROUP,
                context.getString(R.string.blood_group_sarthi)
            ) + " *"

            binding.txtLandlineNumber.text = langSession.getPrefsData(
                LanguageConstants.landline_number,
                context.getString(R.string.landline_number_sarthi)
            )
            binding.txtEmailId.text = langSession.getPrefsData(
                LanguageConstants.Email_id,
                context.getString(R.string.email_id)
            )
            binding.txtEmailIdVal.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_EMAIL,
                context.getString(R.string.enter_email)
            )
/*
            binding.txtAltMob.text = langSession.getPrefsData(
                LanguageConstants.ApplicantMobNo,
                context.getString(R.string.applicant_mobile_no)
            ) + " *"
*/
            binding.txtAlternativeNumber.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_MOBILE_NO,
                context.getString(R.string.mobile_no)
            )
            binding.txtEmerMob.text = langSession.getPrefsData(
                LanguageConstants.emergency_mobile_no,
                context.getString(R.string.emergency_mob_number_ll)
            )
            binding.txtEmerMobNumber.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_MOBILE_NO,
                context.getString(R.string.mobile_no)
            )

            binding.txtMarks.text = langSession.getPrefsData(
                LanguageConstants.id_marks_ll,
                context.getString(R.string.id_marks_ll)
            )
            binding.txtMarksVal.hint = langSession.getPrefsData(
                LanguageConstants.ident_mark_1,
                context.getString(R.string.ll_identification_mark_1)
            )
            binding.txtMarksValTwo.hint =
                langSession.getPrefsData(
                    LanguageConstants.ident_mark_2,
                    context.getString(R.string.identification_mark_2)
                )

            binding.idNextService.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_NEXT,
                context.getString(R.string.next)
            )

            binding.reset.text = langSession.getPrefsData(
                LanguageConstants.BTN_RESET,
                context.getString(R.string.reset)
            )
        }

        @SuppressLint("SetTextI18n")
        fun learnerLicenceAddressScreen(
            context: Context,
            binding: ActivityLearnerLicenceAddressBinding
        ) {
            val langSession = LanguageKeySession(context)

            binding.tvNewCurrAddrDetail.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_PRESENT_ADDR,
                context.getString(R.string.present_address_sarthi)
            )
            binding.tvState.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_STATE,
                context.getString(R.string.state_coa)
            ) + " *"

            binding.dlCurrentAddressStateEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_STATE,
                context.getString(R.string.select_state)
            )

            binding.tvDistrict.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_DISTRICT,
                context.getString(R.string.district_coa)
            ) + " *"

            binding.dlCurrentAddressDistEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_DISTRICT,
                context.getString(R.string.select_district)
            )

            binding.tvTalukaBlock.text = langSession.getPrefsData(
                LanguageConstants.select_taluka_sarthi,
                context.getString(R.string.select_taluka_sarthi)
            ) + " *"

            binding.dlCurrentAddressCityEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_BLOCK,
                context.getString(R.string.select_taluka)
            )

            binding.townRb.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_TOWN,
                context.getString(R.string.town)
            )

            binding.dlSelectVillaTownEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_TOWN,
                context.getString(R.string.select_v_t)
            )

            binding.tvHouseDoorFlat.text = langSession.getPrefsData(
                LanguageConstants.LABEL_HOUSE_FLAT_DOOR,
                context.getString(R.string.house_door_flatno)
            )

            binding.dlSelectHouseNumberEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_HOUS_DOOR_FLAT,
                context.getString(R.string.enter_h_d_f)
            )

            binding.tvStreetLocality.text = langSession.getPrefsData(
                LanguageConstants.LABEL_STREET_LOC_PS,
                context.getString(R.string.street_local_ps)
            )

            binding.dlSelectVillaTownStreetEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_STREE_LOCA_POLIC,
                context.getString(R.string.enter_s_l_p)
            )

            binding.tvLandmark.text = langSession.getPrefsData(
                LanguageConstants.LABEL_LOC_MARK,
                context.getString(R.string.landmark_coa)
            ) + " *"

            binding.dlSelectVillaTownLandmarkEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_ENTER_LANDMARK,
                context.getString(R.string.enter_landmark)
            )

            binding.tvPincode.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_PINCODE,
                context.getString(R.string.pincode_coa)
            ) + " *"

            binding.dlSelectVillaTownPincodeEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_ENTER_PINCODE,
                context.getString(R.string.enter_pincode)
            )

            binding.sameAsCurrentAddressCb.text = langSession.getPrefsData(
                LanguageConstants.CHECK_DL_SERV_SAME_CURR_ADDR,
                context.getString(R.string.same_as_curr_add)
            )

            binding.tvNewPermAddrDetail.text = langSession.getPrefsData(
                LanguageConstants.PERMANENT_ADDRESS,
                context.getString(R.string.perm_add_det)
            )

            binding.tvStateNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_STATE,
                context.getString(R.string.state_coa)
            ) + " *"
            binding.dlPermanentAddressStateEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_STATE,
                context.getString(R.string.select_state)
            )

            binding.tvDistrictNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_DISTRICT,
                context.getString(R.string.district_coa)
            ) + " *"

            binding.dlPermanentAddressDistEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_DISTRICT,
                context.getString(R.string.select_district)
            )

            binding.tvTalukaBlockNew.text = langSession.getPrefsData(
                LanguageConstants.select_taluka_sarthi,
                context.getString(R.string.select_taluka_sarthi)
            ) + " *"
            binding.dlPermanentAddressCityEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_BLOCK,
                context.getString(R.string.select_taluka)
            )
            binding.dlPermanentVillageRb.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_VILLAGE,
                context.getString(R.string.village)
            )
            binding.dlPermanentTownRb.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_TOWN,
                context.getString(R.string.taluka)
            )
            binding.dlPermanentSelectVillaTownEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_TOWN,
                context.getString(R.string.select_v_t)
            )
            binding.tvHouseDoorNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_HOUSE_FLAT_DOOR,
                context.getString(R.string.house_door_flatno)
            )
            binding.dlParmanentHouseNumberEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_HOUS_DOOR_FLAT,
                context.getString(R.string.enter_h_d_f)
            )

            binding.tvStreetLocalityNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_STREET_LOC_PS,
                context.getString(R.string.street_local_ps)
            )

            binding.dlParmanentVillaTownStreetEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_STREE_LOCA_POLIC,
                context.getString(R.string.enter_s_l_p)
            )
            binding.tvLandmarkNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_LOC_MARK,
                context.getString(R.string.landmark_coa)
            ) + " *"

            binding.dlParmanentVillaTownLandmarkEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_ENTER_LANDMARK,
                context.getString(R.string.enter_landmark)
            )

            binding.tvPincodeNew.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_PINCODE,
                context.getString(R.string.pincode_coa)
            ) + " *"

            binding.back.text = langSession.getPrefsData(
                LanguageConstants.BUTTON_CANCEL,
                context.getString(R.string.cancel)
            )

            binding.dlParmanentVillaTownPincodeEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_ENTER_PINCODE,
                context.getString(R.string.enter_pincode)
            )

            binding.submitRequest.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.next)
            )

            binding.villageRb.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_VILLAGE,
                context.getString(R.string.village)
            )

            binding.durationTv.text = langSession.getPrefsData(
                LanguageConstants.stay_duration,
                context.getString(R.string.duration_stay_sarthi)
            )

            binding.yearEt.hint = langSession.getPrefsData(
                LanguageConstants.year_txt,
                context.getString(R.string.year)
            )
            binding.monthsEt.hint = langSession.getPrefsData(
                LanguageConstants.month_txt,
                context.getString(R.string.month)
            )


        }

        fun learnerLicenceTrainingScreen(
            context: Context,
            binding: ActivityNewLearnerTrainingBinding
        ) {
            val langSession = LanguageKeySession(context)

            binding.appCategory.text = langSession.getPrefsData(
                LanguageConstants.APP_CATEGORY,
                context.getString(R.string.app_category)
            ) + " *"

            binding.txtAppCategory.text = langSession.getPrefsData(
                LanguageConstants.select_class_vehicle,
                context.getString(R.string.select_class_of_vehcile)
            )

            binding.selectedVehicleClassTv.text = langSession.getPrefsData(
                LanguageConstants.selelcted_class_vehicle,
                context.getString(R.string.selected_following_learner_class)
            )

            binding.addDrivingSchoolTv.text = langSession.getPrefsData(
                LanguageConstants.dl_add_driving_school,
                context.getString(R.string.add_driving_school)
            )

            binding.tvNoteOrganDonate.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_NOTE_DETAIL,
                context.getString(R.string.willing_to_donate)
            )

            binding.willingToDonate.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_YES,
                context.getString(R.string.yes)
            )

            binding.notWillingToDonate.text = langSession.getPrefsData(
                LanguageConstants.RADIO_DL_SERV_NO,
                context.getString(R.string.no)
            )

            binding.selfFormTv.text = langSession.getPrefsData(
                LanguageConstants.here_by_declare,
                context.getString(R.string.self_declartion)
            )
            binding.cancelTv.text = langSession.getPrefsData(
                LanguageConstants.BUTTON_CANCEL,
                context.getString(R.string.cancel)
            )
            binding.nextTv.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )

            binding.orgMobNumber.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_EMER_CONT_NO,
                context.getString(R.string.emergency_contact)
            )
        }

        fun addLLSchoolDetails(context: Context, binding: ActivityDlDrivingSchoolBinding) {
            val langSession = LanguageKeySession(context)
            binding.classOfVehicleForTrainingTv.text = langSession.getPrefsData(
                LanguageConstants.vehicle_class_training,
                context.getString(R.string.class_of_vehicle_for_which_training_taken)
            )
            binding.trainingVehicleSpinner.hint = langSession.getPrefsData(
                LanguageConstants.select_class_vehicle,
                context.getString(R.string.select_class_of_vehcile)
            )
            binding.stateWiseDSchoolListTv.text = langSession.getPrefsData(
                LanguageConstants.state_school_list,
                context.getString(R.string.state_wise_driving_school)
            )
            binding.drivingSchoolSpinner.hint = langSession.getPrefsData(
                LanguageConstants.select_d_school,
                context.getString(R.string.select_d_school)
            )
            binding.enrollmentNoTv.text = langSession.getPrefsData(
                LanguageConstants.enrollment_no,
                context.getString(R.string.enrollment_no)
            )
            binding.enrollmentNoEt.hint = langSession.getPrefsData(
                LanguageConstants.enter_enrollement_no,
                context.getString(R.string.enter_enrollment_no)
            )
            binding.enrollmentDateTv.text = langSession.getPrefsData(
                LanguageConstants.enrollement_date,
                context.getString(R.string.enrollment_date)
            )
            binding.enrollmentDateEt.hint = langSession.getPrefsData(
                LanguageConstants.enter_enrollement_date,
                context.getString(R.string.enter_enrollment_date)
            )
            binding.certificateNoTv.text = langSession.getPrefsData(
                LanguageConstants.certificate_no,
                context.getString(R.string.certificate_no)
            )
            binding.certificateNoEt.hint = langSession.getPrefsData(
                LanguageConstants.enter_certificate_number,
                context.getString(R.string.enter_certificate_number)
            )
            binding.certificateDateTv.text = langSession.getPrefsData(
                LanguageConstants.certificate_date,
                context.getString(R.string.certificate_date)
            )
            binding.certificateDateEt.hint = langSession.getPrefsData(
                LanguageConstants.enter_certificate_date,
                context.getString(R.string.enter_certificate_date)
            )
            binding.trainedFromTv.text = langSession.getPrefsData(
                LanguageConstants.trained_from,
                context.getString(R.string.trained_from)
            )
            binding.trainedFromEt.hint = langSession.getPrefsData(
                LanguageConstants.enter_trained_from,
                context.getString(R.string.enter_trained_from)
            )
            binding.trainedToTv.text = langSession.getPrefsData(
                LanguageConstants.trained_to,
                context.getString(R.string.trained_to)
            )
            binding.trainedToEt.hint = langSession.getPrefsData(
                LanguageConstants.enter_trained_to,
                context.getString(R.string.enter_trained_to)
            )
            binding.saveBtn.text = langSession.getPrefsData(
                LanguageConstants.save_add_more,
                context.getString(R.string.save_add_more)
            )
            binding.saveSingleBtn.text = langSession.getPrefsData(
                LanguageConstants.LABEL_SAVE,
                context.getString(R.string.save)
            )
            binding.backBtn.text = langSession.getPrefsData(
                LanguageConstants.BTN_GO_BACK,
                context.getString(R.string.back)
            )
        }

        // For Vahan Multi Selection Screen -->
        fun vahan_Multi_Selection_screen(
            context: Context,
            binding: MultiservicelayoutBinding
        ) {
            var langSession = LanguageKeySession(context)
            var ServicetitleUnderLine = SpannableString(
                langSession.getPrefsData(
                    LanguageConstants.rcServices,
                    context.getString(R.string.rc_service)
                )
            )
            ServicetitleUnderLine.setSpan(UnderlineSpan(), 0, ServicetitleUnderLine.length, 0)
            binding.topHolder.vahanServiceLable.text = ServicetitleUnderLine

            binding.vahanTitle.text = langSession.getPrefsData(
                LanguageConstants.selectServiceToApply,
                context.getString(R.string.selectservice)
            )

            binding.submitButton.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )

            binding.resetButton.text = langSession.getPrefsData(
                LanguageConstants.BTN_RESET,
                context.getString(R.string.reset)
            )

        }

        //duplicate rc multi-selection --

        fun vahan_duplicate_rc_multiselection(
            context: Context,
            binding: IssueofduplicateRcMultiBinding
        ) {
            var langSession = LanguageKeySession(context)

            binding.vehicleNumberTv.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_NO_DLYYXX0000,
                context.getString(R.string.vehicle_no_dlyyxx0000)
            )
            binding.vehicleView.text = langSession.getPrefsData(
                LanguageConstants.VIEW_VEHICLE_DETAILS,
                context.getString(R.string.view_vehicle_details)
            )
            binding.vahanDuplicateRc.text = langSession.getPrefsData(
                LanguageConstants.ISSUE_OF_DUPLICATE_RC,
                context.getString(R.string.vahan_duplicate_rc)
            )
            binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                LanguageConstants.ISSUE_OF_DUPLICATE_RC,
                context.getString(R.string.vahan_duplicate_rc)
            )
            binding.vahanDetailsDuplicateRc.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_DETAILS_DUPLICATE_RC,
                context.getString(R.string.vahan_details_duplicate_rc)
            )
            binding.vahanReason.text =
                langSession.getPrefsData(LanguageConstants.LABEL_DL_SERV_REASON, "")
            binding.vahanRemark.text = langSession.getPrefsData(
                LanguageConstants.lbl_Remarks,
                context.getString(R.string.vahan_remark)
            )
            binding.remarkTv.hint = langSession.getPrefsData(
                LanguageConstants.lbl_Remarks,
                context.getString(R.string.vahan_remark)
            )
            binding.vahanReportNo.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_REPORT_NO,
                context.getString(R.string.vahan_report_no)
            )
            binding.firNoTv.hint = langSession.getPrefsData(
                LanguageConstants.VAHAN_REPORT_NO,
                context.getString(R.string.vahan_report_no)
            )
            binding.vahanFirDate.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FIR_DATE,
                context.getString(R.string.vahan_fir_date)
            )
            binding.firDateTv.hint = langSession.getPrefsData(
                LanguageConstants.VAHAN_FIR_DATE,
                context.getString(R.string.vahan_fir_date)
            )
            binding.vahanPoliceStation.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_POLICE_STATION,
                context.getString(R.string.vahan_police_station)
            )
            binding.policeStationTv.hint = langSession.getPrefsData(
                LanguageConstants.VAHAN_POLICE_STATION,
                context.getString(R.string.vahan_police_station)
            )
            binding.btnSubmit.text = langSession.getPrefsData(
                LanguageConstants.SUBMIT_REQUEST,
                context.getString(R.string.submit_request)
            )

            binding.rcInd.vehicledetails.text =
                langSession.getPrefsData(LanguageConstants.VAHAN_DETAILS, "Vehicle Details")
            binding.rcInd.feeDetails.text =
                langSession.getPrefsData(LanguageConstants.FEE_DETAILS, "Fee Details")
            binding.rcInd.dms.text =
                langSession.getPrefsData(LanguageConstants.DMS_UPLOAD, "DMS (Upload Docs)")

            binding.rcInd.slotbooking.text =
                langSession.getPrefsData(LanguageConstants.APPOINMENT, "Appointment Booking")

        }

        //termination multiservice -->
        fun hypothentication_termination_activity_multiService(
            context: Context,
            binding: HptterminationMultiServiceBinding
        ) {
            var langSession = LanguageKeySession(context)
            binding.vehicleNumberTv.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_NO_DLYYXX0000,
                context.getString(R.string.vehicle_no_dlyyxx0000)
            )
            binding.vehicleView.text = langSession.getPrefsData(
                LanguageConstants.VIEW_VEHICLE_DETAILS,
                context.getString(R.string.view_vehicle_details)
            )
            binding.vahanHypothecationTermination.text = langSession.getPrefsData(
                LanguageConstants.HYPOTHECATION_TERMINATION,
                context.getString(R.string.vahan_hypothecation_termination)
            )
            binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                LanguageConstants.HYPOTHECATION_TERMINATION,
                context.getString(R.string.vahan_hypothecation_termination)
            )

            binding.headerTitleHypoDetails.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_HYPOTHECATION_DETAILS,
                context.getString(R.string.vahan_hypothecation_details)
            )
            binding.vahanType.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TYPE,
                context.getString(R.string.vahan_type)
            )
            binding.vahanFinancerName.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCER_NAME,
                context.getString(R.string.vahan_financer_name)
            )
            binding.vahanFinancerBranch.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCER_BRANCH,
                context.getString(R.string.vahan_financer_branch)
            )
            binding.vahanFinancerAdd.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCER_ADD,
                context.getString(R.string.vahan_financer_add)
            )
            binding.vahanFinanceFromDate.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCE_FROM_DATE,
                context.getString(R.string.vahan_finance_from_date)
            )
            binding.headerTitleHypoTermination.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_HYPOTHECATION_TERMINATION_DETAILS,
                context.getString(R.string.vahan_hypothecation_termination_details)
            )
            binding.vahanTerminationBankName.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TERMINATION_BANK_NAME,
                context.getString(R.string.vahan_termination_bank_name)
            )
            binding.vahanTermBranchName.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TERM_BRANCH_NAME,
                context.getString(R.string.vahan_term_branch_name)
            )
            binding.vahanTermNocDate.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TERM_NOC_DATE,
                context.getString(R.string.vahan_term_noc_date)
            )
            binding.btnSubmit.text = langSession.getPrefsData(
                LanguageConstants.SUBMIT_REQUEST,
                context.getString(R.string.submit_request)
            )


            binding.rcInd.vehicledetails.text =
                langSession.getPrefsData(LanguageConstants.VAHAN_DETAILS, "Vehicle Details")
            binding.rcInd.feeDetails.text =
                langSession.getPrefsData(LanguageConstants.FEE_DETAILS, "Fee Details")
            binding.rcInd.dms.text =
                langSession.getPrefsData(LanguageConstants.DMS_UPLOAD, "DMS (Upload Docs)")

            binding.rcInd.slotbooking.text =
                langSession.getPrefsData(LanguageConstants.APPOINMENT, "Appointment Booking")
        }

        //for continuation -- >

        fun hypothentication_continuation_activityMulti(
            context: Context,
            binding: HypoContinustionMultiBinding
        ) {

            var langSession = LanguageKeySession(context)

            binding.vehicleNumberTv.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_NO_DLYYXX0000,
                context.getString(R.string.vehicle_no_dlyyxx0000)
            )
            binding.vehicleView.text = langSession.getPrefsData(
                LanguageConstants.VIEW_VEHICLE_DETAILS,
                context.getString(R.string.view_vehicle_details)
            )
            binding.vahanHypothecationContinuation.text = langSession.getPrefsData(
                LanguageConstants.HYPOTHECATION_CONTINUATION,
                context.getString(R.string.vahan_hypothecation_continuation)
            )

            binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                LanguageConstants.HYPOTHECATION_CONTINUATION,
                context.getString(R.string.vahan_hypothecation_continuation)
            )

            binding.headerTitleHypoDetails.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_HYPOTHECATION_DETAILS,
                context.getString(R.string.vahan_hypothecation_details)
            )
            binding.vahanType.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TYPE,
                context.getString(R.string.vahan_type)
            )
            binding.vahanFinancerName.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCER_NAME,
                context.getString(R.string.vahan_financer_name)
            )
            binding.vahanFinancerBranch.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCER_BRANCH,
                context.getString(R.string.vahan_financer_branch)
            )
            binding.vahanFinancerAdd.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCER_ADD,
                context.getString(R.string.vahan_financer_add)
            )
            binding.vahanFinanceFromDate.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCE_FROM_DATE,
                context.getString(R.string.vahan_finance_from_date)
            )
            binding.headerTitleHypoTermination.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_HYPOTHECATION_CONTINUATION_DETAILS,
                context.getString(R.string.vahan_hypothecation_continuation_details)
            )
            binding.vahanTerminationBankName.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TERMINATION_BANK_NAME,
                context.getString(R.string.vahan_termination_bank_name)
            )
            binding.vahanTermBranchName.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TERM_BRANCH_NAME,
                context.getString(R.string.vahan_term_branch_name)
            )
            binding.vahanTermBranchAdd.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TERM_BRANCH_ADD,
                context.getString(R.string.vahan_term_branch_add)
            )
            binding.vahanTermNocDate.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TERM_NOC_DATE,
                context.getString(R.string.vahan_term_noc_date)
            )
            binding.btnSubmit.text = langSession.getPrefsData(
                LanguageConstants.SUBMIT_REQUEST,
                context.getString(R.string.submit_request)
            )

            binding.rcInd.vehicledetails.text =
                langSession.getPrefsData(LanguageConstants.VAHAN_DETAILS, "Vehicle Details")
            binding.rcInd.feeDetails.text =
                langSession.getPrefsData(LanguageConstants.FEE_DETAILS, "Fee Details")
            binding.rcInd.dms.text =
                langSession.getPrefsData(LanguageConstants.DMS_UPLOAD, "DMS (Upload Docs)")

            binding.rcInd.slotbooking.text =
                langSession.getPrefsData(LanguageConstants.APPOINMENT, "Appointment Booking")
        }


        //HPA FOR MULTI SERVICE -
        fun vahan_Hpa_multiservice_view(
            context: Context,
            binding: HyptadditionMultiBinding
        ) {

            var langSession = LanguageKeySession(context)

            binding.vehicleNumberTv.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_NO_DLYYXX0000,
                context.getString(R.string.vehicle_no_dlyyxx0000)
            )
            binding.vehicleView.text = langSession.getPrefsData(
                LanguageConstants.VIEW_VEHICLE_DETAILS,
                context.getString(R.string.view_vehicle_details)
            )
            binding.vahanHypothecationAddition.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_HYPOTHECATION_ADDITION,
                context.getString(R.string.vahan_hypothecation_addition)
            )
            binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_HYPOTHECATION_ADDITION,
                context.getString(R.string.vahan_hypothecation_addition)
            )

            binding.vahanHypothecationAddDetails.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_HYPOTHECATION_ADD_DETAILS,
                context.getString(R.string.vahan_hypothecation_add_details)
            )
            binding.vahanType.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TYPE,
                context.getString(R.string.vahan_type)
            )
            binding.vahanFinancerName.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCER_NAME,
                context.getString(R.string.vahan_financer_name)
            )
            binding.financerNameTv.hint = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCER_NAME,
                context.getString(R.string.vahan_financer_name)
            )
            binding.vahanFinancerBranch.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCER_BRANCH,
                context.getString(R.string.vahan_financer_branch)
            )
            binding.financerBranchTv.hint = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCER_BRANCH,
                context.getString(R.string.vahan_financer_branch)
            )
            binding.vahanFinancerAdd.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCER_ADD,
                context.getString(R.string.vahan_financer_add)
            )
            binding.houseNoAndStreetName.text = langSession.getPrefsData(
                LanguageConstants.HOUSE_NO_AND_STREET_NAME,
                context.getString(R.string.house_no_and_street_name)
            )
            binding.houseNo.hint = langSession.getPrefsData(
                LanguageConstants.enter_the_house_no,
                context.getString(R.string.enter_the_house_no)
            )
            binding.villageTownCity.text = langSession.getPrefsData(
                LanguageConstants.VILLAGE_TOWN_CITY,
                context.getString(R.string.village_town_city)
            )
            binding.villageTown.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_THE_VILLAGE_TOWN_CITY,
                context.getString(R.string.enter_the_village_town_city)
            )
            binding.landmarkPoliceStation.text = langSession.getPrefsData(
                LanguageConstants.LANDMARK_POLICE_STATION,
                context.getString(R.string.landmark_police_station)
            )
            binding.landMark.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_THE_LANDMARK_POLICE_STATION,
                context.getString(R.string.enter_the_landmark_police_station)
            )
            binding.state.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_STATE,
                context.getString(R.string.state)
            )
            binding.district.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_DISTRICT,
                context.getString(R.string.district)
            )
            binding.pincode.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_PINCODE,
                context.getString(R.string.pincode)
            )
            binding.currentPincode.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_THE_PINCODE,
                context.getString(R.string.enter_the_pincode)
            )
            binding.vahanFinanceFromDate.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCE_FROM_DATE,
                context.getString(R.string.vahan_finance_from_date)
            )
            binding.financeFromDateTv.hint = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCE_FROM_DATE,
                context.getString(R.string.vahan_finance_from_date)
            )
            binding.btnSubmit.text = langSession.getPrefsData(
                LanguageConstants.SUBMIT_REQUEST,
                context.getString(R.string.submit_request)
            )

            binding.rcInd.vehicledetails.text =
                langSession.getPrefsData(LanguageConstants.VAHAN_DETAILS, "Vehicle Details")
            binding.rcInd.feeDetails.text =
                langSession.getPrefsData(LanguageConstants.FEE_DETAILS, "Fee Details")
            binding.rcInd.dms.text =
                langSession.getPrefsData(LanguageConstants.DMS_UPLOAD, "DMS (Upload Docs)")

            binding.rcInd.slotbooking.text =
                langSession.getPrefsData(LanguageConstants.APPOINMENT, "Appointment Booking")

        }

        //change of Address multi service --
        fun vahan_change_of_address_multiService(
            context: Context,
            binding: ChangeofaddressMultiBinding
        ) {
            var langSession = LanguageKeySession(context)

            binding.headerTitleVehicleDetails.text =
                langSession.getPrefsData(
                    LanguageConstants.TITLE_DL_SERV_EXIST_ADDR,
                    context.getString(R.string.existing_address)
                )
            binding.validForm.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_VALID_FROM,
                    context.getString(R.string.valid_from)
                )
            binding.newCurrentAddressDetails.text =
                langSession.getPrefsData(
                    LanguageConstants.TITLE_DL_SERV_NEW_CURR_ADDR_DETAIL,
                    context.getString(R.string.new_current_address_details)
                )
            binding.state.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_STATE,
                context.getString(R.string.state)
            )
            binding.district.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_DISTRICT,
                    context.getString(R.string.district)
                )
            binding.pincode.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_PINCODE,
                    context.getString(R.string.pincode)
                )
            binding.newPermanentAddressDetails.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_NEW_PERM_ADDR,
                context.getString(R.string.new_permanent_address_details)
            )
            binding.state2.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_STATE,
                context.getString(R.string.state)
            )
            binding.district.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_DISTRICT,
                    context.getString(R.string.district)
                )
            binding.pincode.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_PINCODE,
                    context.getString(R.string.pincode)
                )
            binding.vehicleNumber.text =
                langSession.getPrefsData(LanguageConstants.VEHICLE_NO_DLYYXX0000, "")
            binding.vehicleView.text =
                langSession.getPrefsData(
                    LanguageConstants.VIEW_VEHICLE_DETAILS,
                    context.getString(R.string.view_vehicle_details)
                )
            binding.topHolder.vahanServiceLable.text =
                langSession.getPrefsData(
                    LanguageConstants.CHANGE_OF_ADDRESS_IN_RC2,
                    context.getString(R.string.change_of_address_in_rc2)
                )
            binding.headerTitleVehicleDetails.text =
                langSession.getPrefsData(
                    LanguageConstants.EXISTING_ADDRESS,
                    context.getString(R.string.existing_address)
                )
            binding.currentAddressTxt.text =
                langSession.getPrefsData(
                    LanguageConstants.CURRENT_ADDRESS,
                    context.getString(R.string.current_address)
                )
            binding.permanentAddress.text =
                langSession.getPrefsData(
                    LanguageConstants.PERMANENT_ADDRESS,
                    context.getString(R.string.permanent_address)
                )
            binding.permanentAddress2.text =
                langSession.getPrefsData(
                    LanguageConstants.PERMANENT_ADDRESS,
                    context.getString(R.string.permanent_address)
                )
            binding.validFromTv.hint = langSession.getPrefsData(
                LanguageConstants.SELECT_DATE,
                context.getString(R.string.select_date)
            )
            binding.newCurrentAddress.text =
                langSession.getPrefsData(
                    LanguageConstants.HOUSE_NO_AND_STREET_NAME,
                    context.getString(R.string.house_no_and_street_name)
                )
            binding.villageTownCity.text =
                langSession.getPrefsData(
                    LanguageConstants.VILLAGE_TOWN_CITY,
                    context.getString(R.string.village_town_city)
                )
            binding.sameAsCurrent.text =
                langSession.getPrefsData(
                    LanguageConstants.SAME_AS_CURRENT_ADDRESS,
                    context.getString(R.string.same_as_current_address)
                )
            binding.landmarkPoliceStation.text =
                langSession.getPrefsData(
                    LanguageConstants.LANDMARK_POLICE_STATION,
                    context.getString(R.string.landmark_police_station)
                )
            binding.houseNoAndStreetName.text =
                langSession.getPrefsData(
                    LanguageConstants.HOUSE_NO_AND_STREET_NAME,
                    context.getString(R.string.house_no_and_street_name)
                )
            binding.villageTownCity2.text =
                langSession.getPrefsData(LanguageConstants.VILLAGE_TOWN_CITY, "Village/Town/City")
            binding.landmarkPoliceStation2.text =
                langSession.getPrefsData(
                    LanguageConstants.LANDMARK_POLICE_STATION,
                    context.getString(R.string.landmark_police_station)
                )
            binding.state2.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_STATE,
                context.getString(R.string.state)
            )
            binding.district2.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_DISTRICT,
                    context.getString(R.string.district)
                )
            binding.pincode2.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_SERV_PINCODE,
                    context.getString(R.string.pincode)
                )
            binding.submitCod.text =
                langSession.getPrefsData(
                    LanguageConstants.VAHAN_BTN_SUBMIT,
                    context.getString(R.string.submit)
                )

            binding.rcInd.vehicledetails.text =
                langSession.getPrefsData(LanguageConstants.VAHAN_DETAILS, "Vehicle Details")
            binding.rcInd.feeDetails.text =
                langSession.getPrefsData(LanguageConstants.FEE_DETAILS, "Fee Details")
            binding.rcInd.dms.text =
                langSession.getPrefsData(LanguageConstants.DMS_UPLOAD, "DMS (Upload Docs)")

            binding.rcInd.slotbooking.text =
                langSession.getPrefsData(LanguageConstants.APPOINMENT, "Appointment Booking")

        }

        // Fee details multi screen --
        fun fees_details_screen_multi(context: Context, binding: MultiserviceFeelayoutBinding) {

            var langSession = LanguageKeySession(context)
            binding.feeDetails.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_FEE_DETAILS,
                context.getString(R.string.fee_details)
            )
            binding.submitCod.text = langSession.getPrefsData(
                LanguageConstants.BTN_PAY_NOW,
                context.getString(R.string.pay_now)
            )
            binding.vehicleNumber.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_NO_DLYYXX0000,
                context.getString(R.string.vehicle_number)
            )
            binding.vehicleView.text = langSession.getPrefsData(
                LanguageConstants.VIEW_VEHICLE_DETAILS,
                context.getString(R.string.view_vehicle_details)
            )
            /*
                        binding.description.text = langSession.getPrefsData(
                            LanguageConstants.DESCRIPTION,
                            context.getString(R.string.description)
                        )
            */
            binding.serviceChargesTitle.text = langSession.getPrefsData(
                LanguageConstants.SERVICE_CHARGES,
                context.getString(R.string.service_charges)
            )
            binding.feeAmountTxt.text = langSession.getPrefsData(
                LanguageConstants.FEE_AMOUNT,
                context.getString(R.string.fee_amount)
            )
            binding.fineAmountTxt.text = langSession.getPrefsData(
                LanguageConstants.FINE_AMOUNT,
                context.getString(R.string.fine_amount)
            )
            binding.totalAmountTxt.text = langSession.getPrefsData(
                LanguageConstants.TOTAL_AMOUNT,
                context.getString(R.string.total_amount)
            )
            binding.newCurrentAddress.text = langSession.getPrefsData(
                LanguageConstants.NEW_CURRENT_ADDRESS,
                context.getString(R.string.new_current_address)
            )
            binding.newPermanentAddress.text = langSession.getPrefsData(
                LanguageConstants.NEW_PERMANENT_ADDRESS,
                context.getString(R.string.new_permanent_address)
            )
            binding.skipToDms.text = langSession.getPrefsData(
                LanguageConstants.SKIP,
                context.getString(R.string.skip)
            )
            binding.rcInd.vehicledetails.text =
                langSession.getPrefsData(LanguageConstants.VAHAN_DETAILS, "Vehicle Details")
            binding.rcInd.feeDetails.text =
                langSession.getPrefsData(LanguageConstants.FEE_DETAILS, "Fee Details")
            binding.rcInd.dms.text =
                langSession.getPrefsData(LanguageConstants.DMS_UPLOAD, "DMS (Upload Docs)")

            binding.rcInd.slotbooking.text =
                langSession.getPrefsData(LanguageConstants.APPOINMENT, "Appointment Booking")

        }

        fun vahan_main_view_screen_to(
            context: Context,
            binding: ActivityVahanMainViewScreenBinding
        ) {

            var langSession = LanguageKeySession(context)
            binding.vahanServiceLable.text = langSession.getPrefsData(LanguageConstants.PAY_TAX, "")
            binding.enterVehicleNo.text = langSession.getPrefsData(
                LanguageConstants.ENTER_VEHICLE_NO,
                context.getString(R.string.enter_vehicle_no)
            )
            binding.btnMyVehicle.text = langSession.getPrefsData(
                LanguageConstants.MY_VEHICLES,
                context.getString(R.string.my_vehicles)
            )
            binding.btnOtheVehicle.text = langSession.getPrefsData(
                LanguageConstants.OTHER_NEW_VEHICLE,
                context.getString(R.string.other_new_vehicle)
            )
            binding.vehicleNo.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_NO,
                context.getString(R.string.vehicle_no)
            )
            binding.chasisNoLastFiveDigits.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_CHASSIS_NO_LAST_FIVE,
                context.getString(R.string.chassis_no_last_five_digits)
            )
            binding.vehicleNumber.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_RC_NO_FOR_PENDING_TRANSACTION,
                context.getString(R.string.enter_rc_no_for_pending_transaction)
            )
            binding.chassiNumber.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_LAST_FIVE_DIGITS,
                context.getString(R.string.enter_last_five_digits)
            )
            binding.notes.text =
                langSession.getPrefsData(LanguageConstants.NOTES, context.getString(R.string.notes))
            binding.newNote.text = langSession.getPrefsData(
                LanguageConstants.DL_SERV_NOTE,
                context.getString(R.string.new_note)
            )
            binding.submitButton.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )
            binding.btnCancel.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_CANCEL,
                context.getString(R.string.cancel)
            )
            binding.resetButton.text = langSession.getPrefsData(
                LanguageConstants.BTN_RESET,
                context.getString(R.string.reset)
            )
        }

        // --
        fun sellerBuyerSelection(context: Context, binding: SellerBuyerSelectionActivityBinding) {
            var langSession = LanguageKeySession(context)
            binding.rcHistoryTxt.text =
                langSession.getPrefsData(LanguageConstants.toApplBySeller, "Application by Seller")
            binding.licHistorTxt.text =
                langSession.getPrefsData(LanguageConstants.toApplByBuyer, "Application by Buyer")
        }


        // --
        fun hypothentication_continuation_activity_multito(
            context: Context,
            binding: HypoContinustionMultiBinding
        ) {

            var langSession = LanguageKeySession(context)

            binding.vehicleNumberTv.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_NO_DLYYXX0000,
                context.getString(R.string.vehicle_no_dlyyxx0000)
            )
            binding.vehicleView.text = langSession.getPrefsData(
                LanguageConstants.VIEW_VEHICLE_DETAILS,
                context.getString(R.string.view_vehicle_details)
            )
            binding.vahanHypothecationContinuation.text = langSession.getPrefsData(
                LanguageConstants.HYPOTHECATION_CONTINUATION,
                context.getString(R.string.vahan_hypothecation_continuation)
            )

            binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                LanguageConstants.HYPOTHECATION_CONTINUATION,
                context.getString(R.string.vahan_hypothecation_continuation)
            )

            binding.headerTitleHypoDetails.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_HYPOTHECATION_DETAILS,
                context.getString(R.string.vahan_hypothecation_details)
            )
            binding.vahanType.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TYPE,
                context.getString(R.string.vahan_type)
            )
            binding.vahanFinancerName.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCER_NAME,
                context.getString(R.string.vahan_financer_name)
            )
            binding.vahanFinancerBranch.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCER_BRANCH,
                context.getString(R.string.vahan_financer_branch)
            )
            binding.vahanFinancerAdd.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCER_ADD,
                context.getString(R.string.vahan_financer_add)
            )
            binding.vahanFinanceFromDate.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCE_FROM_DATE,
                context.getString(R.string.vahan_finance_from_date)
            )
            binding.headerTitleHypoTermination.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_HYPOTHECATION_CONTINUATION_DETAILS,
                context.getString(R.string.vahan_hypothecation_continuation_details)
            )
            binding.vahanTerminationBankName.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TERMINATION_BANK_NAME,
                context.getString(R.string.vahan_termination_bank_name)
            )
            binding.vahanTermBranchName.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TERM_BRANCH_NAME,
                context.getString(R.string.vahan_term_branch_name)
            )
            binding.vahanTermBranchAdd.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TERM_BRANCH_ADD,
                context.getString(R.string.vahan_term_branch_add)
            )
            binding.vahanTermNocDate.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TERM_NOC_DATE,
                context.getString(R.string.vahan_term_noc_date)
            )
            binding.btnSubmit.text = langSession.getPrefsData(
                LanguageConstants.SUBMIT_REQUEST,
                context.getString(R.string.submit_request)
            )

            binding.rcInd.vehicledetails.text =
                langSession.getPrefsData(LanguageConstants.VAHAN_DETAILS, "Vehicle Details")
            binding.rcInd.feeDetails.text =
                langSession.getPrefsData(LanguageConstants.FEE_DETAILS, "Fee Details")
            binding.rcInd.dms.text =
                langSession.getPrefsData(LanguageConstants.DMS_UPLOAD, "DMS (Upload Docs)")

            binding.rcInd.slotbooking.text =
                langSession.getPrefsData(LanguageConstants.APPOINMENT, "Appointment Booking")
        }

        // termination -->

        fun hypothentication_termination_activity_to(
            context: Context,
            binding: HptterminationMultiServiceBinding
        ) {

            var langSession = LanguageKeySession(context)

            binding.vehicleNumberTv.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_NO_DLYYXX0000,
                context.getString(R.string.vehicle_no_dlyyxx0000)
            )
            binding.vehicleView.text = langSession.getPrefsData(
                LanguageConstants.VIEW_VEHICLE_DETAILS,
                context.getString(R.string.view_vehicle_details)
            )
            binding.vahanHypothecationTermination.text = langSession.getPrefsData(
                LanguageConstants.HYPOTHECATION_TERMINATION,
                context.getString(R.string.vahan_hypothecation_termination)
            )
            binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                LanguageConstants.HYPOTHECATION_TERMINATION,
                context.getString(R.string.vahan_hypothecation_termination)
            )

            binding.headerTitleHypoDetails.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_HYPOTHECATION_DETAILS,
                context.getString(R.string.vahan_hypothecation_details)
            )
            binding.vahanType.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TYPE,
                context.getString(R.string.vahan_type)
            )
            binding.vahanFinancerName.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCER_NAME,
                context.getString(R.string.vahan_financer_name)
            )
            binding.vahanFinancerBranch.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCER_BRANCH,
                context.getString(R.string.vahan_financer_branch)
            )
            binding.vahanFinancerAdd.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCER_ADD,
                context.getString(R.string.vahan_financer_add)
            )
            binding.vahanFinanceFromDate.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FINANCE_FROM_DATE,
                context.getString(R.string.vahan_finance_from_date)
            )
            binding.headerTitleHypoTermination.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_HYPOTHECATION_TERMINATION_DETAILS,
                context.getString(R.string.vahan_hypothecation_termination_details)
            )
            binding.vahanTerminationBankName.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TERMINATION_BANK_NAME,
                context.getString(R.string.vahan_termination_bank_name)
            )
            binding.vahanTermBranchName.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TERM_BRANCH_NAME,
                context.getString(R.string.vahan_term_branch_name)
            )
            binding.vahanTermNocDate.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_TERM_NOC_DATE,
                context.getString(R.string.vahan_term_noc_date)
            )
            binding.btnSubmit.text = langSession.getPrefsData(
                LanguageConstants.SUBMIT_REQUEST,
                context.getString(R.string.submit_request)
            )


            binding.rcInd.vehicledetails.text =
                langSession.getPrefsData(LanguageConstants.VAHAN_DETAILS, "Vehicle Details")
            binding.rcInd.feeDetails.text =
                langSession.getPrefsData(LanguageConstants.FEE_DETAILS, "Fee Details")
            binding.rcInd.dms.text =
                langSession.getPrefsData(LanguageConstants.DMS_UPLOAD, "DMS (Upload Docs)")

            binding.rcInd.slotbooking.text =
                langSession.getPrefsData(LanguageConstants.APPOINMENT, "Appointment Booking")


        }
//--

        fun vahan_duplicate_rc_activityTo(
            context: Context,
            binding: IssueofduplicateRcMultiBinding
        ) {
            var langSession = LanguageKeySession(context)

            binding.vehicleNumberTv.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_NO_DLYYXX0000,
                context.getString(R.string.vehicle_no_dlyyxx0000)
            )
            binding.vehicleView.text = langSession.getPrefsData(
                LanguageConstants.VIEW_VEHICLE_DETAILS,
                context.getString(R.string.view_vehicle_details)
            )
            binding.vahanDuplicateRc.text = langSession.getPrefsData(
                LanguageConstants.ISSUE_OF_DUPLICATE_RC,
                context.getString(R.string.vahan_duplicate_rc)
            )
            binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                LanguageConstants.ISSUE_OF_DUPLICATE_RC,
                context.getString(R.string.vahan_duplicate_rc)
            )
            binding.vahanDetailsDuplicateRc.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_DETAILS_DUPLICATE_RC,
                context.getString(R.string.vahan_details_duplicate_rc)
            )
            binding.vahanReason.text =
                langSession.getPrefsData(LanguageConstants.LABEL_DL_SERV_REASON, "")
            binding.vahanRemark.text = langSession.getPrefsData(
                LanguageConstants.lbl_Remarks,
                context.getString(R.string.vahan_remark)
            )
            binding.remarkTv.hint = langSession.getPrefsData(
                LanguageConstants.lbl_Remarks,
                context.getString(R.string.vahan_remark)
            )
            binding.vahanReportNo.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_REPORT_NO,
                context.getString(R.string.vahan_report_no)
            )
            binding.firNoTv.hint = langSession.getPrefsData(
                LanguageConstants.VAHAN_REPORT_NO,
                context.getString(R.string.vahan_report_no)
            )
            binding.vahanFirDate.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_FIR_DATE,
                context.getString(R.string.vahan_fir_date)
            )
            binding.firDateTv.hint = langSession.getPrefsData(
                LanguageConstants.VAHAN_FIR_DATE,
                context.getString(R.string.vahan_fir_date)
            )
            binding.vahanPoliceStation.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_POLICE_STATION,
                context.getString(R.string.vahan_police_station)
            )
            binding.policeStationTv.hint = langSession.getPrefsData(
                LanguageConstants.VAHAN_POLICE_STATION,
                context.getString(R.string.vahan_police_station)
            )
            binding.btnSubmit.text = langSession.getPrefsData(
                LanguageConstants.SUBMIT_REQUEST,
                context.getString(R.string.submit_request)
            )

            binding.rcInd.vehicledetails.text =
                langSession.getPrefsData(LanguageConstants.VAHAN_DETAILS, "Vehicle Details")
            binding.rcInd.feeDetails.text =
                langSession.getPrefsData(LanguageConstants.FEE_DETAILS, "Fee Details")
            binding.rcInd.dms.text =
                langSession.getPrefsData(LanguageConstants.DMS_UPLOAD, "DMS (Upload Docs)")

            binding.rcInd.slotbooking.text =
                langSession.getPrefsData(LanguageConstants.APPOINMENT, "Appointment Booking")

        }

//==

        fun vahanTransferofOwnerShipTo(
            context: Context,
            binding: TransferOfOwnershipSellerBinding
        ) {

            var langSession = LanguageKeySession(context)

            binding.vehicleNumberTv.text = langSession.getPrefsData(
                LanguageConstants.VEHICLE_NO,
                context.getString(R.string.vehicle_no)
            )
            binding.enterNewOwnerTxt.text = langSession.getPrefsData(
                LanguageConstants.to_newOwner_srNo,
                "New Owner Serial No."
            )
            binding.enterNewOwner.hint = langSession.getPrefsData(
                LanguageConstants.to_newOwner_srNo,
                "New Owner Serial No."
            )

            binding.purposeTxt.text = langSession.getPrefsData(
                LanguageConstants.to_purpose,
                "Purpose"
            )

            binding.ownershipTypeTxt.text = langSession.getPrefsData(
                LanguageConstants.to_ownership_type,
                "Ownership Type"
            )

            binding.newOwnerCategoryTxt.text = langSession.getPrefsData(
                LanguageConstants.to_owner_category,
                "New Owner Category"
            )

            binding.newOwnerNameTxt.text = langSession.getPrefsData(
                LanguageConstants.to_newOwner_name_buyer,
                "New Owner Name(Buyer)"
            )

            binding.newOwnerName.hint = langSession.getPrefsData(
                LanguageConstants.to_newOwner_name_buyer,
                "Enter new Owner Name(Buyer)"
            )

            binding.fatherHusbandNameTxt.text = langSession.getPrefsData(
                LanguageConstants.to_father_name,
                "Father/Husband Name"
            )

            binding.fatherHusbandName.hint = langSession.getPrefsData(
                LanguageConstants.to_father_name,
                "Father/Husband Name"
            )


            binding.saleAmountTxt.text = langSession.getPrefsData(
                LanguageConstants.to_sale_amount,
                "Sale Amount"
            )

            binding.saleAmount.hint = langSession.getPrefsData(
                LanguageConstants.to_sale_amount,
                "Sale Amount"
            )

            binding.saleDateTxt.text = langSession.getPrefsData(
                LanguageConstants.to_sale_date,
                "Sale Date"
            )
            binding.saleDate.hint = langSession.getPrefsData(
                LanguageConstants.to_sale_date,
                "Sale Date"
            )


            binding.mobileNumberTxt.text = langSession.getPrefsData(
                LanguageConstants.to_mobile_buyer,
                "Mobile No. (Buyer)"
            )

            binding.mobileNumber.hint = langSession.getPrefsData(
                LanguageConstants.to_mobile_buyer,
                "Mobile No. (Buyer)"
            )
            binding.panNumberTxt.text = langSession.getPrefsData(
                LanguageConstants.to_pan_number,
                "PAN Number"
            )

            binding.panNumber.hint = langSession.getPrefsData(
                LanguageConstants.to_pan_number,
                "PAN Number"
            )

            binding.emailIdTxt.text = langSession.getPrefsData(
                LanguageConstants.Email_id,
                "Email ID"
            )

            binding.emailId.hint = langSession.getPrefsData(
                LanguageConstants.Email_id,
                "Email ID"
            )

            binding.nextPage.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_NEXT,
                "Next"
            )

            binding.resetPage.text = langSession.getPrefsData(
                LanguageConstants.BTN_RESET,
                "Reset"
            )
        }

        // --
        fun vahan_common_confirmation_screenTo(
            context: Context,
            binding: TranferOfOwnerShipConfirmationSellerBinding
        ) {
            var langSession = LanguageKeySession(context)
            binding.confirmTxt.text = langSession.getPrefsData(
                LanguageConstants.CHANGE_OF_ADDRESS_IN_RC,
                context.getString(R.string.change_of_address_in_rc)
            )
            binding.okButton.text = langSession.getPrefsData(
                LanguageConstants.BTN_OK,
                context.getString(R.string.text_ok)
            )
        }

        fun vahan_common_confirmation_screen_multiTO(
            context: Context,
            binding: TranferOfOwnerShipConfirmationSellerBinding
        ) {
            var langSession = LanguageKeySession(context)
            binding.confirmTxt.text = langSession.getPrefsData(
                LanguageConstants.CHANGE_OF_ADDRESS_IN_RC,
                context.getString(R.string.change_of_address_in_rc)
            )
            binding.okButton.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_SAVE_IMAGE,
                context.getString(R.string.save_as_image)
            )
        }


        fun mobUpdateAdharScreen(context: Context, binding: ActivityMobUpdateAdharBinding) {
            var langSession = LanguageKeySession(context)

            binding.txtDlNum.text = langSession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_NO,
                context.getString(R.string.driving_license_no)
            )

            binding.adhrVidTxt.text = langSession.getPrefsData(
                LanguageConstants.enter_adhar_vid,
                context.getString(R.string.enter_adhar_vid)
            )

            binding.adharRadio.text = langSession.getPrefsData(
                LanguageConstants.AADHAR_NO,
                context.getString(R.string.aadhar_no)
            )
            binding.vidRadio.text = langSession.getPrefsData(
                LanguageConstants.VID,
                context.getString(R.string.vid)
            )

            binding.etOtp.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_AADHAAR_NUMBER,
                context.getString(R.string.enter_aadhaar_number)
            )

            var strUnderLine = SpannableString(
                langSession.getPrefsData(
                    LanguageConstants.AGREE_WITH_AADHAR_TERMS,
                    context.getString(R.string.agree_with_aadhar_terms)
                )
            )
            strUnderLine.setSpan(UnderlineSpan(), 0, strUnderLine.length, 0)
            binding.adharTerm.text = strUnderLine

            binding.txtReset.text = langSession.getPrefsData(
                LanguageConstants.BTN_RESET,
                context.getString(R.string.reset)
            )

            binding.txtServiceSubmit.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_GEN_OTP,
                context.getString(R.string.generate_otp)
            )


        }


        fun mobUpdateAdharConfirmScreen(context: Context, binding: ActivityConfirmMobNoBinding) {
            var langSession = LanguageKeySession(context)

            binding.txtNewMobile.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_NEW_MOB_NO,
                context.getString(R.string.new_mobile)
            )

            binding.editNewMobile.hint = langSession.getPrefsData(
                LanguageConstants.ENTER_NEW_MOBILE_NO,
                context.getString(R.string.enter_new_mobile_no)
            )

            binding.confirmMobText.text = langSession.getPrefsData(
                LanguageConstants.confirm_new_mob,
                context.getString(R.string.confirm_new_mob)
            )

            binding.confirmMob.hint = langSession.getPrefsData(
                LanguageConstants.enter_confirm_new_mob,
                context.getString(R.string.enter_confirm_new_mob)
            )

            binding.mobReason.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_REASON,
                context.getString(R.string.vahan_reason)
            )

            binding.mobReasonEdit.hint = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_REASON,
                context.getString(R.string.enter_reason_to_duplicate_cl)
            )

            binding.closeRequest.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_CANCEL,
                context.getString(R.string.cancel)
            )

            binding.nextRequest.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )
        }


        //delet the account info -->
        fun deletAccountInfo(context: Context, binding: ActivityDeleteAccountBinding) {
            var langSession = LanguageKeySession(context)
            binding.stateTv.text = langSession.getPrefsData(
                LanguageConstants.ACCOUNT_WILL,
                context.getString(R.string.deleting_account)
            )

            binding.deleteAcctInfoTv.text = langSession.getPrefsData(
                LanguageConstants.deleteAcctInfoTv,
                context.getString(R.string.delete_account_info)
            )
            binding.deleteVirtualRcDlTv.text = langSession.getPrefsData(
                LanguageConstants.deleteVirtualRcDlTv,
                context.getString(R.string.delete_virtual_rc_dl)
            )

            binding.deleteAccountButton.text = langSession.getPrefsData(
                LanguageConstants.deleteAccountButton,
                context.getString(R.string.delete_account)
            )
        }

        fun ReportedHistoryClass(context: Context, binding: ActivityReportedHistoryBinding) {

            var languageSession = LanguageKeySession(context)

            binding.tvAccRepoHist.text = languageSession.getPrefsData(
                LanguageConstants.cs_repAccdnt_History,
                "Accident Report History"
            )
            binding.evStartDate.hint = languageSession.getPrefsData(
                LanguageConstants.cs_repAccdnt_His_StartDate,
                "Start Date"
            )

            binding.evEndDate.hint = languageSession.getPrefsData(
                LanguageConstants.cs_repAccdnt_His_EndDate,
                "End Date"
            )

            binding.txtViewDetails.hint = languageSession.getPrefsData(
                LanguageConstants.cs_show,
                "Show"
            )
        }


        fun groDetails(context: Context, binding: ActivityGroDetailsBinding) {

            var languageSession = LanguageKeySession(context)

            binding.txtState.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_STATE,
                context.getString(R.string.state)
            )

            binding.txtDistrict.text = languageSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_DISTRICT,
                context.getString(R.string.district)
            )

            binding.idSubmit.text = languageSession.getPrefsData(
                LanguageConstants.SHOW_DETAILS,
                context.getString(R.string.show_details)
            )
        }

        fun tmsStatus(context: Context, binding: ActivityTmsStatusBinding) {

            var languageSession = LanguageKeySession(context)

            binding.evTmsId.hint = languageSession.getPrefsData(
                LanguageConstants.enter_tms_id,
                context.getString(R.string.enter_tms_id)
            )
            binding.ivSearch.text = languageSession.getPrefsData(
                LanguageConstants.LABEL_SEARCH,
                context.getString(R.string.search)
            )

            binding.hospName.text = languageSession.getPrefsData(
                LanguageConstants.hospital_name,
                context.getString(R.string.hosp_name)
            )

            binding.patientDetails.text = languageSession.getPrefsData(
                LanguageConstants.patient_details,
                context.getString(R.string.pat_details)
            )

            binding.txtCase.text = languageSession.getPrefsData(
                LanguageConstants.case_severity,
                context.getString(R.string.case_Sev)
            )

            binding.accidentLocation.text = languageSession.getPrefsData(
                LanguageConstants.accident_location,
                context.getString(R.string.accident_location)
            )

            binding.accidentDate.text = languageSession.getPrefsData(
                LanguageConstants.accident_date,
                context.getString(R.string.acc_date)
            )

            binding.district.text = languageSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_DISTRICT,
                context.getString(R.string.district)
            )

            binding.state.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_STATE,
                context.getString(R.string.state_new)
            )

            binding.txtGenOn.text = languageSession.getPrefsData(
                LanguageConstants.tms_request_generate_time,
                context.getString(R.string.generated_on)
            )

            binding.txtPendingTime.text = languageSession.getPrefsData(
                LanguageConstants.pending_time_police_approval,
                context.getString(R.string.pending_time)
            )
            binding.policeContact.text = languageSession.getPrefsData(
                LanguageConstants.police_contacts,
                context.getString(R.string.pol_contact)
            )

            binding.status.text = languageSession.getPrefsData(
                LanguageConstants.BTN_CHALLAN_STATUS,
                context.getString(R.string.status)
            )
        }

        fun mobSearch(context: Context, binding: ActivityMobSearchBinding) {

            var languageSession = LanguageKeySession(context)

            binding.evTmsId.hint = languageSession.getPrefsData(
                LanguageConstants.enter_tms_id,
                context.getString(R.string.enter_tms_id)
            )
            binding.ivSearch.text = languageSession.getPrefsData(
                LanguageConstants.LABEL_SEARCH,
                context.getString(R.string.search)
            )
        }

        fun searchNoScreen(context: Context, binding: ActivitySearchNumberBinding) {

            var languageSession = LanguageKeySession(context)

            binding.evTmsId.hint = languageSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_MOB_NO,
                context.getString(R.string.enter_mobile_number)
            )
            binding.ivSearch.text = languageSession.getPrefsData(
                LanguageConstants.LABEL_SEARCH,
                context.getString(R.string.search)
            )
            binding.bottomButton.text = languageSession.getPrefsData(
                LanguageConstants.btn_pay_now ,
                "Pay"
            )
        }

        fun afterPayment(context: Context, mBnding: ActivityFeetAfterPaymentBinding) {

            var languageSession = LanguageKeySession(context)

            mBnding.transactionId.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_TRANSACTION_ID,
                "Transaction ID"
            )

            mBnding.amountTv.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_AMOUNT,
                "Amount"
            )

            mBnding.paymentIdTv.text = languageSession.getPrefsData(
                LanguageConstants.Payment_ID,
                "Payment ID"
            )

            mBnding.paymentDateTv.text = languageSession.getPrefsData(
                LanguageConstants.paymentDate,
                "Payment Date"
            )

            mBnding.statusTv.text = languageSession.getPrefsData(
                LanguageConstants.LABEL_APPLICATION_STATUS,
                "Status"
            )

            mBnding.reasonTv.text = languageSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_REASON,
                "Reason"
            )

            mBnding.transactionStatusTv.text = languageSession.getPrefsData(
                LanguageConstants.VAHAN_TRANSACTION_STATUS,
                "Transaction Status"
            )


        }
    }
}

