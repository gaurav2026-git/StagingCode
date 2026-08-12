package com.nic.mparivahan.Echallan.EchallanNew.ChallanLanguage

import android.content.Context
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.databinding.*

class EchallanLanguageChange {

    companion object {
        /*
            For SearchChallanOnlineActivity
         */
        fun searchChallanOnlineActivity(
            context: Context,
            binding: ActivitySearchChallanOnlineBinding
        ) {
            try {
                val langSession = LanguageKeySession(context)
                binding.topheader.vahanServiceLable.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_ECHALLAN_STATUS_TITLE, context.getString(
                        R.string.challan_notice_status
                    )
                )
                binding.challanNoRb.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_NUMBER,
                    context.getString(R.string.echallan_challan_number)
                )
                binding.vehicleNoRb.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_VEHICLE_NUMBER,
                    context.getString(R.string.echallan_vehicle_number)
                )
                binding.dLNoRb.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_DL_NUMBER,
                    context.getString(R.string.echallan_driving_licence_number)
                )
                binding.tvMyVehicleList.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_MY_VEHICLE_NO,
                    "My Vehicle(s)"
                )
                binding.myDlLicence.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_MY_DL_NUMBER,
                    context.getString(R.string.my_driving_license)
                )
                binding.viewdetails.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_VIEW_CHALLAN,
                    context.getString(R.string.show_recent_challan)
                )
                binding.inputEt.hint = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_ENTER_VEHICLE_NO,
                    context.getString(R.string.enter_vehicle_number)
                )
                binding.tvChassiNo.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_CHASSIS_NO,
                    "Chassis No. (Enter last five digits)"
                )
                binding.chasisEt.hint = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_ENTER_CHASSIS_NO,
                    context.getString(R.string.echallan_enter_chassis_number)
                )
                binding.tvEngineNo.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_ENGINE_NO,
                    "Engine No. (Enter last five digits)"
                )
                binding.engineEt.hint = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_ENTER_ENGINE_NO,
                    context.getString(R.string.echallan_enter_engine_number)
                )
                binding.getDetailsTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_GET_DETAILS,
                    context.getString(R.string.get_details)
                )
                binding.tvVehicleNo.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_DL_NO,
                    "Driving Licence No"
                )
            } catch (err: Exception) {
                err.printStackTrace()
            }
        }

        //For SearchPrintReceiptActivity && SearchPrintChallanActivity
        fun searchPrintReceipt(context: Context, binding: ActivitySearchPrintChallanBinding) {
            try {
                val langSession = LanguageKeySession(context)
                binding.header.vahanServiceLable.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_PRINT_RECEIPT, context.getString(
                        R.string.print_receipt
                    )
                )
                binding.challanNoRb.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_NUMBER,
                    context.getString(R.string.echallan_challan_number)
                )
                binding.vehicleNoRb.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_VEHICLE_NUMBER,
                    context.getString(R.string.echallan_vehicle_number)
                )
                binding.dLNoRb.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_DL_NUMBER,
                    context.getString(R.string.echallan_driving_licence_number)
                )
                binding.tvMyVehicleList.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_MY_VEHICLE_NO,
                    "My Vehicle(s)"
                )
                binding.myDlLicence.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_MY_DL_NUMBER,
                    context.getString(R.string.my_driving_license)
                )
                binding.viewdetails.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_VIEW_CHALLAN,
                    context.getString(R.string.show_recent_challan)
                )
                binding.inputEt.hint = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_ENTER_VEHICLE_NO,
                    context.getString(R.string.enter_vehicle_number)
                )
                binding.tvChassiNo.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_CHASSIS_NO,
                    "Chassis No. (Enter last five digits)"
                )
                binding.chasisEt.hint = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_ENTER_CHASSIS_NO,
                    context.getString(R.string.echallan_enter_chassis_number)
                )
                binding.tvEngineNo.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_ENGINE_NO,
                    "Engine No. (Enter last five digits)"
                )
                binding.engineEt.hint = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_ENTER_ENGINE_NO,
                    context.getString(R.string.echallan_enter_engine_number)
                )
                binding.getDetailsTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_GET_DETAILS,
                    context.getString(R.string.get_details)
                )
            } catch (err: Exception) {
                err.printStackTrace()
            }
        }

        //For SearchPrintReceiptListActivity && SearchPrintChallanListActivity
        fun searchPrintList(context: Context, binding: ActivitySearchPrintChallanListBinding) {
            try {
                val langSession = LanguageKeySession(context)
                binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                    LanguageConstants.View_Payment_Receipt, context.getString(
                        R.string.view_payment_receipt
                    )
                )
                binding.numberEt.hint = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_ENTER_DL_GET_DETAILS, context.getString(
                        R.string.enter_any_dl_no
                    )
                )
                binding.searchTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_SEARCH, context.getString(
                        R.string.search
                    )
                )
                binding.totalChallanCountTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_TOTAL, context.getString(
                        R.string.total_challan
                    )
                )
                binding.noChallanFoundTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_NOT_FOUND, context.getString(
                        R.string.no_challan_found
                    )
                )
            } catch (err: Exception) {
                err.printStackTrace()
            }
        }

        //For SearchChallanListActivity
        fun searchChallanStatusList(context: Context, binding: SearchChallanStatusLayoutBinding) {
            try {
                val langSession = LanguageKeySession(context)
                binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_ECHALLAN_STATUS_TITLE,
                    context.getString(R.string.challan_notice_status)
                )
                binding.numberEt.hint = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_ENTER_DL_GET_DETAILS,
                    context.getString(R.string.enter_any_dl_no)
                )
                binding.searchTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_SEARCH,
                    context.getString(R.string.search)
                )
                binding.allTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_ALL,
                    context.getString(R.string.all)
                )
                binding.pendingTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_PENDING,
                    context.getString(R.string.pending_1)
                )
                binding.disposeTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_DISPOSED,
                    context.getString(R.string.dispose)
                )
                binding.totalChallanCountTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_TOTAL,
                    context.getString(R.string.total_challan)
                )
                binding.noChallanFoundTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_NOT_FOUND,
                    context.getString(R.string.no_challan_found)
                )
            } catch (err: Exception) {
                err.printStackTrace()
            }
        }

        //For SearchChallanDetails
        fun searchChallanDetails(context: Context, binding: SearchChallanDetailsNewBinding) {
            try {
                val langSession = LanguageKeySession(context)
                binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_STATUS,
                    context.getString(R.string.challan1)
                )
                binding.paymentCb.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_PAYMENT,
                    context.getString(R.string.payment)
                )
                binding.challanDetailsCb.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_DETAILS,
                    context.getString(R.string.challan_details)
                )
                binding.receiptCb.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_RECEIPT,
                    context.getString(R.string.receipt)
                )
                binding.challanDetailTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_DETAIL,
                    context.getString(R.string.challan_details_)
                )
                binding.ownerNameTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_ACCUSED_NAME,
                    context.getString(R.string.accused_name)
                )
                binding.dlRcNoTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_RC_NO,
                    context.getString(R.string.rc_no)
                )
                binding.dlNoTv.text = langSession.getPrefsData(
                    LanguageConstants.DL_NO,
                    context.getString(R.string.dl_no)
                )
                binding.challanPlaceTv.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_LOCATION,
                    context.getString(R.string.location_txt)
                )
                /*binding.offenceTv.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_LOCATION,
                    context.getString(R.string.location_txt)
                )*/
                binding.stateTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_STATE,
                    context.getString(R.string.state_new)
                )
                binding.challanTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_NO,
                    context.getString(R.string.challan_no)
                )
                binding.challanDateTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_DATE,
                    context.getString(R.string.challan_date)
                )
                binding.amountTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_AMOUNT,
                    context.getString(R.string.amount)
                )
                binding.paymentStatusTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_STATUS,
                    context.getString(R.string.status)
                )
                binding.challanPrint1Tv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_DOWNLOAD,
                    context.getString(R.string.challan_print)
                )
                binding.paymentReceiptTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_DOWNLOAD_RECEIPT,
                    "Download Payment Receipt"
                )
            } catch (err: Exception) {
                err.printStackTrace()
            }
        }

        //For PaymentSearchChallan & VerifyPaymentChallan
        fun paymentSearchDetails(context: Context, binding: ActivitySearchChallanNewBinding) {
            try {
                val langSession = LanguageKeySession(context)
                binding.topheader.vahanServiceLable.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_ECHALLAN_PAYMENT_TITLE,
                    context.getString(R.string.challan_notice_payment_title)
                )
                binding.payChallanTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_PAY_YOUR_CHALLAN,
                    context.getString(R.string.pay_your_challan)
                )
                binding.myDlLicence.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_MY_DL_NUMBER,
                    context.getString(R.string.my_driving_license)
                )
                binding.tvVehicleNo.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_DL_NO,
                    "Driving Licence No"
                )
                binding.transactionTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_TRANSACTION_STATUS,
                    context.getString(R.string.transaction_status)
                )
                binding.reprintReceiptTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_REPRINT_RECEIPT,
                    context.getString(R.string.reprint_receipt)
                )
                binding.paymentCb.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_PAYMENT,
                    context.getString(R.string.payment)
                )
                binding.challanDetailsCb.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_DETAILS,
                    context.getString(R.string.challan_details)
                )
                binding.receiptCb.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_RECEIPT,
                    context.getString(R.string.receipt)
                )
                binding.challanDetailTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_DETAIL,
                    context.getString(R.string.challan_details_)
                )
                binding.challanNoRb.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_NUMBER,
                    context.getString(R.string.echallan_challan_number)
                )
                binding.vehicleNoRb.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_VEHICLE_NUMBER,
                    context.getString(R.string.echallan_vehicle_number)
                )
                binding.dLNoRb.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_DL_NUMBER,
                    context.getString(R.string.echallan_driving_licence_number)
                )
                binding.tvMyVehicleList.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_MY_VEHICLE_NO,
                    "My Vehicle(s)"
                )
                binding.myDlLicence.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_MY_DL_NUMBER,
                    context.getString(R.string.my_driving_license)
                )
                binding.viewdetails.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_VIEW_CHALLAN,
                    context.getString(R.string.show_recent_challan)
                )
                binding.inputEt.hint = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_ENTER_VEHICLE_NO,
                    context.getString(R.string.enter_vehicle_number)
                )
                binding.tvChassiNo.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_CHASSIS_NO,
                    "Chassis No. (Enter last five digits)"
                )
                binding.chasisEt.hint = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_ENTER_CHASSIS_NO,
                    context.getString(R.string.echallan_enter_chassis_number)
                )
                binding.tvEngineNo.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_ENGINE_NO,
                    "Engine No. (Enter last five digits)"
                )
                binding.engineEt.hint = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_ENTER_ENGINE_NO,
                    context.getString(R.string.echallan_enter_engine_number)
                )
                binding.getDetailsTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_GET_DETAILS,
                    context.getString(R.string.get_details)
                )
            } catch (err: Exception) {
                err.printStackTrace()
            }
        }

        //For PaymentSearchChallanDetails
        fun paymentSearchChallan(context: Context, binding: ActivityPaymentChallanBinding) {
            try {
                val langSession = LanguageKeySession(context)
                binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_PAYMENT_SEARCH,
                    context.getString(R.string.online_challan_payment)
                )
                binding.paymentCb.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_PAYMENT,
                    context.getString(R.string.payment)
                )
                binding.challanDetailsCb.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_DETAILS,
                    context.getString(R.string.challan_details)
                )
                binding.receiptCb.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_RECEIPT,
                    context.getString(R.string.receipt)
                )
                binding.challanDetailTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_DETAIL,
                    context.getString(R.string.challan_details_)
                )
                binding.ownerNameTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_ACCUSED_NAME,
                    context.getString(R.string.accused_name)
                )
                binding.dlRcNoTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_RC_NO,
                    context.getString(R.string.rc_no)
                )
                binding.dlNoTv.text = langSession.getPrefsData(
                    LanguageConstants.DL_NO,
                    context.getString(R.string.dl_no)
                )
                binding.challanPlaceTv.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_LOCATION,
                    context.getString(R.string.location_txt)
                )
                binding.stateTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_STATE,
                    context.getString(R.string.state_new)
                )
                binding.challanTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_NO,
                    context.getString(R.string.challan_no)
                )
                binding.challanDateTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_DATE,
                    context.getString(R.string.challan_date)
                )
                binding.amountTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_AMOUNT,
                    context.getString(R.string.amount)
                )
                binding.paymentStatusTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_STATUS,
                    context.getString(R.string.status)
                )
                binding.payNowTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_PAY_NOW,
                    context.getString(R.string.pay_now)
                )
                binding.challanPrintTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_DOWNLOAD,
                    context.getString(R.string.challan_print)
                )
                binding.receiptTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_DOWNLOAD_RECEIPT,
                    "Download Payment Receipt"
                )
                binding.challanPrint1Tv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_DOWNLOAD,
                    context.getString(R.string.challan_print)
                )

                binding.paymentDateTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.paymentDate,
                    context.getString(R.string.payment_date)
                )


            } catch (err: Exception) {
                err.printStackTrace()
            }
        }

        //For VerifyPaymentChallanDetails
        fun verifyPaymentChallan(context: Context, binding: ActivityPaymentChallanBinding) {
            try {
                val langSession = LanguageKeySession(context)
                binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_VERIFY_PAYMENT_STATUS,
                    context.getString(R.string.verify_challan_payment)
                )
                binding.paymentCb.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_PAYMENT,
                    context.getString(R.string.payment)
                )
                binding.challanDetailsCb.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_DETAILS,
                    context.getString(R.string.challan_details)
                )
                binding.receiptCb.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_RECEIPT,
                    context.getString(R.string.receipt)
                )
                binding.challanDetailTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_DETAIL,
                    context.getString(R.string.challan_details_)
                )
                binding.ownerNameTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_ACCUSED_NAME,
                    context.getString(R.string.accused_name)
                )
                binding.dlRcNoTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_RC_NO,
                    context.getString(R.string.rc_no)
                )
                binding.dlNoTv.text = langSession.getPrefsData(
                    LanguageConstants.DL_NO,
                    context.getString(R.string.dl_no)
                )
                binding.challanPlaceTv.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_LOCATION,
                    context.getString(R.string.location_txt)
                )
                binding.stateTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_STATE,
                    context.getString(R.string.state_new)
                )
                binding.challanTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_NO,
                    context.getString(R.string.challan_no)
                )
                binding.challanDateTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_DATE,
                    context.getString(R.string.challan_date)
                )
                binding.amountTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_AMOUNT,
                    context.getString(R.string.amount)
                )
                binding.paymentStatusTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_STATUS,
                    context.getString(R.string.status)
                )
                binding.payNowTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_PAY_NOW,
                    context.getString(R.string.pay_now)
                )
                binding.challanPrintTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_DOWNLOAD,
                    context.getString(R.string.challan_print)
                )
                binding.receiptTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_DOWNLOAD_RECEIPT,
                    "Download Payment Receipt"
                )
                binding.challanPrint1Tv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_DOWNLOAD,
                    context.getString(R.string.challan_print)
                )

                binding.paymentDateTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.paymentDate,
                    context.getString(R.string.payment_date)
                )


            } catch (err: Exception) {
                err.printStackTrace()
            }
        }

        //For EchallanVirtualCourtActivity
        fun virtualCourtActivity(context: Context, binding: ActivityEchallanVirtualCourtBinding) {
            try {
                val langSession = LanguageKeySession(context)
                binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_SEND_TO_COURT,
                    "Send To Court Data"
                )
                binding.titleTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_SEND_TO_COURT,
                    "Send To Court Data"
                )
                binding.tvChallanNo.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_NO,
                    context.getString(R.string.challan_no)
                )
                binding.tvAmount.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_AMOUNT,
                    context.getString(R.string.amount)
                )
                binding.tvCourtName.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_COURT_NAME,
                    "Court Name"
                )
                binding.tvCourtAddr.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_COURT_ADD,
                    "Court Address"
                )
                binding.tvSendCourtOn.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_SEND_TO_COURT_ON,
                    "Send To Court On"
                )
                binding.virtualCourtPayment.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_VIRTUAL_COURT_LINK,
                    context.getString(R.string.virtual_court_link)
                )
                binding.tvStatusVirtCourt.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_STATUS_FROM_COURT,
                    "Status from virtual court"
                )
                binding.tvProcessData.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_PROCEEDING_DATA,
                    "Proceeding Data"
                )
                binding.tvDateProceeding.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_PROCEEDING_DATE,
                    "Date of Proceeding"
                )
                binding.tvFineImposed.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_FINE_IMPOSED,
                    "Fine Imposed"
                )
                binding.tvPartyName.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_PARTY_NAME,
                    "Party Name"
                )
                binding.tvConstData.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_CONTESTED_DATA,
                    "Contested Data"
                )
                binding.tvCaseNo.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_CASE_NO,
                    "Case No"
                )
                binding.tvCourName.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_COURT_NAME,
                    "Court Name"
                )
                binding.tvFinImpo.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_FINE_IMPOSED,
                    "Fine Imposed"
                )
                binding.tvTransRegulCourt.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_TRANSFER_TO_REGULAR_COURT,
                    "Transferred to Regular Court Data"
                )
                binding.tvCrtName.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_COURT_NAME,
                    "Court Name"
                )
                binding.tvCiNo.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_CI_NO,
                    "CI Number"
                )
                binding.tvTranfRegulCort.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_TRANSFER_TO_REGULAR_COURT,
                    "Transferred to Regular Court Data"
                )
                binding.tvCrtNo.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_COURT_NUMBER,
                    "Court Number"
                )
            } catch (err: Exception) {
                err.printStackTrace()
            }
        }

        //For VerifyPaymentChallanList
        fun verifyPaymentChallanList(
            context: Context,
            binding: ActivityVerifyPaymentChallanListBinding
        ) {
            try {
                val langSession = LanguageKeySession(context)
                binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_VERIFY_PAYMENT_STATUS,
                    context.getString(R.string.verify_challan_payment)
                )
                binding.numberEt.hint = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_ENTER_DL_GET_DETAILS,
                    context.getString(R.string.enter_any_dl_no)
                )
                binding.searchTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_SEARCH,
                    context.getString(R.string.search)
                )
                binding.totalChallanCountTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_TOTAL,
                    context.getString(R.string.total_challan)
                )
                binding.noChallanFoundTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_NO_PAYMENT_TRANS_PENDING,
                    context.getString(R.string.no_transcation_found)
                )
            } catch (err: Exception) {
                err.printStackTrace()
            }
        }

        //For TranscationStatusActivity
        fun transactionStatus(
            context: Context,
            binding: EchallanPaymentTranscationActivityBinding
        ) {
            try {
                val langSession = LanguageKeySession(context)
                binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_TRANSACTION_STATUS,
                    context.getString(R.string.transaction_status)
                )
                /*binding.titleTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_TRANSACTION_STATUS,
                    context.getString(R.string.transaction_status)
                )*/
                binding.numberEt.hint = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_ENTER_DL_GET_DETAILS,
                    context.getString(R.string.enter_any_dl_no)
                )
                binding.searchTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_SEARCH,
                    context.getString(R.string.search)
                )
                binding.totalChallanCountTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_TOTAL,
                    context.getString(R.string.total_challan)
                )
                binding.noChallanFoundTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_NOT_FOUND,
                    context.getString(R.string.no_challan_found)
                )
            } catch (err: Exception) {
                err.printStackTrace()
            }
        }

        //For ReprintReceiptActivity
        fun reprintReceipt(
            context: Context,
            binding: EchallanPaymentReprintReceiptActivityBinding
        ) {
            try {
                val langSession = LanguageKeySession(context)
                binding.titleTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_REPRINT_RECEIPT,
                    context.getString(R.string.reprint_receipt)
                )
                binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_REPRINT_RECEIPT,
                    context.getString(R.string.reprint_receipt)
                )
                binding.numberEt.hint = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_ENTER_DL_GET_DETAILS,
                    context.getString(R.string.enter_any_dl_no)
                )
                binding.searchTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_SEARCH,
                    context.getString(R.string.search)
                )
                binding.totalChallanCountTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_TOTAL,
                    context.getString(R.string.total_challan)
                )
                binding.noChallanFoundTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_NOT_FOUND,
                    context.getString(R.string.no_challan_found)
                )
            } catch (err: Exception) {
                err.printStackTrace()
            }
        }

        //PaymentSearchChallanList Activity
        fun paymentSearchChallan(context: Context, binding: ActivitySearchChallanListBinding) {
            try {
                val langSession = LanguageKeySession(context)
                binding.titleTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_ECHALLAN_PAYMENT_TITLE,
                    context.getString(R.string.challan_notice_payment_title)
                )
                binding.numberEt.hint = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_ENTER_DL_GET_DETAILS,
                    context.getString(R.string.enter_any_dl_no)
                )
                binding.searchTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_SEARCH,
                    context.getString(R.string.search)
                )
                binding.allTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_ALL,
                    context.getString(R.string.all)
                )
                binding.pendingTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_PENDING,
                    context.getString(R.string.pending_1)
                )
                binding.disposeTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_DISPOSED,
                    context.getString(R.string.dispose)
                )
                binding.totalChallanCountTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_TOTAL,
                    context.getString(R.string.total_challan)
                )
                binding.noChallanFoundTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_NOT_FOUND,
                    context.getString(R.string.no_challan_found)
                )
            }catch (err: Exception){
                err.printStackTrace()
            }
        }

        //For ResponsePaymentActivity
        fun responsePayment(context: Context, binding: ChallanDemoResponsePaymentNewBinding) {
            try {
                val langSession = LanguageKeySession(context)
                binding.transactionStatusTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_TRANSACTION_STATUS,
                    context.getString(R.string.transaction_status)
                )
                binding.challanNoTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_NO,
                    context.getString(R.string.challan_num)
                )
                binding.amountTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_AMOUNT,
                    context.getString(R.string.amount)
                )
                binding.vehicleNoTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_VEHICLE_NO,
                    context.getString(R.string.vehicle_number)
                )
                binding.buttonTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_REPRINT_RECEIPT,
                    context.getString(R.string.reprint_receipt)
                )
            }catch (err: Exception) {
                err.printStackTrace()
            }
        }

    }

}

