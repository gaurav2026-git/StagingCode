package com.nic.mparivahan.VahanServices.VahanConst

import android.annotation.SuppressLint
import android.app.Activity
import android.app.Dialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.util.Log
import android.view.View
import android.widget.TextView
import androidx.annotation.Keep
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.VahanServices.DRcModle.dulicateRcResponseModle
import com.nic.mparivahan.VahanServices.HPA.HPAResModle
import com.nic.mparivahan.VahanServices.HPTModel.HTPModel.HptTerResponse
import com.nic.mparivahan.VahanServices.VahanModel.ChaangeOfAddressStatus
import com.nic.mparivahan.VahanServices.VahanModel.NocDraftResponse
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanModel.OwnerDetailPuccPermit
import com.nic.mparivahan.VahanServices.VahanModel.RtoNameModle
import com.nic.mparivahan.VahanServices.VahanModel.RtoNameModleItem
import com.nic.mparivahan.VahanServices.VahanModel.VtInsuranceCommonDto
import com.nic.mparivahan.VahanServices.VahanPaymentModel.BeforePaymentRequest
import com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileNumber.MobileUpdateModel.OwnerDetailEntity
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

@Keep
class VContant {
    companion object {
        const val vahanLogUpdateDoc: Int = 2
        const val vahanLogUpdatePayment: Int = 1
        const val DUPLICATE_RC = "Duplicate_RC"
        const val HYPOTHICATION_TERMINATION: String = "Hypothication_Termination"
        const val PURPOSE_CODE: String = "purpose_code"
        const val APP_NO: String = "App_no"
        const val NOC = "NOC"
        const val RCPARTICULAR = "RC_Particular"
        const val HYPOTHECATION_CONTINUATION = "Hypothecation_Continuation"
        const val HYPOTHECATION_ADDITION = "Hypothecation_Addition"
        const val TRANFER_OF_OWNERSHIP = "Transfer_of_Ownership"
        const val CHANGE_OF_ADDRESS = "Change_of_Address"
        const val DUPLICATE_FITNESS: String = "Duplicate_Fitness"
        const val RC_CANCALATION: String = "RC_Cancellation"
        const val RC_SURRENDER: String = "RC_Surrender"
        const val RC_RELEASE = "RC_Release"
        const val Temp_Permit = "TempPermit"
        const val NP_Permit = "NPPermit"
        const val PERMIT_RENEWAL = "PERMIT_RENEWAL"
        const val COMPOUND_FEE = "COMPOUND_FEE"
        const val Nominee_Addition = "NOMINEE_Add"
        const val MISELL_PAYMENT = "MISELL_Payment"
        const val ALTERATION = "Alteration"
        const val UPDATE_MOBILE = "update_mobile_no"
        const val SPEICAL_PERMIT = "SpeicalPermit"

        const val MULTI_SELECT_SERVICE_ARRAY = "MULTIARRAY"
        const val MULTI_SERVICE_DRAFT_OBJ = "MULTIDRAFT"
        const val MULTI_SELECT_SERVICE = "Mult_Select"
        const val MULTI_SELECT_SERVICE_CODE = "MSS001"
        const val RETENTION_REGISTRATION = "RETENTION"

        const val DUPLICATE_PERMIT: String = "Duplicate_Permit"
        const val PAY_TAX = "Tax"
        const val PAY_TAXASS = "TaxAssesment"
        const val NEXGEN_INTENT_CODE = "001"
        const val DUPLICATE_RC_CODE = "DRC001"
        const val DUPLICATE_FITNESS_CODE = "DFC001"
        const val RC_CANCELLATION_CODE = "RCC001"
        const val DUPLICATE_PERMIT_CODE = "DP001"
        const val RC_RELEASE_CODE = "RCR001"
        const val HYPOTHICATION_TERMINATION_CODE = "HT001"
        const val NOC_CODE = "NC001"
        const val RCPARTICULAR_CODE = "RCP001"
        const val HYPOTHECATION_CONTINUATION_CODE = "HPC001"
        const val HYPOTHECATION_ADDITION_CODE = "HPA001"
        const val TRANFER_OF_OWNERSHIP_CODE = "TO001"
        const val TRANSFER_OF_OWNERSHIP_SELLER_CODE = "TO002"
        const val TRANSFER_OF_OWNERSHIP_BUYER_CODE = "TO003"
        const val CHANGE_OF_ADDRESS_CODE = "COD001"
        const val RC_SURRENDER_RC_CODE = "RCS001"
        const val PAY_TAX_CODE = "TAX001"
        const val PAY_TAX_ASS_CODE = "TAXASS001"
        const val TEMPERMIT_CODE = "TEMP001"
        const val NP_CODE = "NPP001"
        const val PERMIT_RENEWAL_CODE = "PR001"
        const val COMPOUND_FEE_CODE = "COMP001"
        const val Nominee_CODE = "NOM001"
        const val MISELL_CODE = "MIS001"
        const val ALTERATION_CODE = "ALT001"
        const val UPDATE_MOBILE_CODE = "UMN001"
        const val SPEICAL_PERMIT_CODE = "SPC001"
        const val RETENTION_REGISTRATION_NUMBER_CODE = "RRN001"
        const val SERVICE_NAME = "Service_Name"
        const val FINAL_SUBMIT = "Final_Submit"
        const val RETENTION_REGISTRATION_PURPOSE_CODE = "331"
        const val DUPLICATE_RC_PURPOSE_CODE = "3"
        const val CHANGE_OF_ADDRESS_PURPOSE_CODE = "4"
        const val HYPOTHECATION_ADDITION_PURPOSE_CODE = "6"
        const val HYPOTHICATION_TERMINATION_PURPOSE_CODE = "7"
        const val HYPOTHECATION_CONTINUATION_PURPOSE_CODE = "8"
        const val RCPARTICULAR_PURPOSE_CODE = "13"
        const val NOC_PURPOSE_CODE = "9"
        const val DUPLICATE_FITNESS_PURPOSE_CODE = "14"
        const val RC_CACELLATION_PURPOSE_CODE = "61"
        const val RC_SURRENDER_PURPOSE_CODE = "65"
        const val RC_PERMIT_RENEWAL_PURPOSE_CODE = "27"
        const val DUPLICATE_PERMIT_PURPOSE_CODE = "34"
        const val Tax_PURPOSE_CODE = "58"
        const val RC_RELEASE_PURPOSE_CODE = "66"
        const val TempPermit_PURPOSE_CODE = "35"
        const val RenewalNpAuthorization_CODE = "39"
        const val TRANFER_OF_OWNERSHIP_PURPOSE_CODE = "5"
        const val TO_BUYER_PURPOSE_CODE = "994"
        const val TO_SELLER_PURPOSE_CODE = "995"
        const val VAHAN_COMPOUNDFEE_PURPOSE_CODE = "363"
        const val VAHAN_COMPOUNDFEE_OTHER_PURPOSE_CODE = "364"
        const val NOMINEE_PURPOSE_CODE = "109"
        const val MISELL_PURPOSE_CODE = "48"
        const val ALTERATION_PURPOSE_CODE = "16"
        const val UPDATE_MOBILE_PURPOSE_CODE = "135"
        const val MULTISERVICE_PURPOSE_CODE = "950"
        const val SPEICAL_PERMIT_PURPOSE_CODE = "36"

        const val NEXGEN_isFACELESS = "Face_Less_Staus"
        const val NEXGEN_addahar_name = "aadhaarName"
        const val NEXGEN_addahar_address = "aadhaarAddress"
        const val REDIRECT = "GO001"

        const val MAINSCREEN = "1"
        const val APPLICATION_SCREEN = "2"
        const val VERIFYPAYMENT_SCREEN = "3"
        const val MOBILE_NUMBER_UPDATE = "4"

        const val MOBAUTH = "MobileAuth"
        const val AAHARAUTH = "AadhaarAuth"
        const val PAYMENT = "Payment"
        const val UPLOADDOC = "Uploaddoc"
        const val BOOKSLOT = "BookSlot"
        const val VERIFY_PAYMENT = "verifyPayment"
        const val M_VALUE = "MethordValue"
        const val AUTHMODE = "AuthMode"
        const val ACTIVITY = "Activity"
        const val ACTIVITY_TYPE = "ActivityType"
        const val RETENTION_NAME = "Retention of Registration Number"

        const val TRANSFER_OF_PERMIT = "TransferOfPermit"
        const val TRANSFER_OF_PERMIT_DEATH_CASE = "TransferOfPermitDeathCase"
        const val TRANSFER_OF_PERMIT_SURRENDER = "TransferOfPermitSurrender"
        const val TRANSFER_PERMIT_CODE = "TPC001"
        const val TRANSFER_PERMIT_SURRENDER_CODE = "TPSC001"
        const val TRANSFER_PERMIT_DEATH_CODE = "TPDC001"
        const val PERMIT_TRANSFER_PURPOSE_CODE = "28"
        const val PERMANENT_SURRENDER_PERMIT_PURPOSE_CODE = "41"
        const val PERMIT_TRANSFER_DEATH_PURPOSE_CODE = "29"
        const val PERMIT_PURPOSE_CODE = "41"
        const val VEHICLE_FITNESS_TESTING_PURPOSE_CODE = "985"
        const val PASS_TO_PUR_CODE_BUYER = "pass_to_pur_code_buyer"


        private val formats = arrayOf(
            "yyyy-MM-dd'T'HH:mm:ss'Z'", "yyyy-MM-dd'T'HH:mm:ssZ",
            "yyyy-MM-dd'T'HH:mm:ss", "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'",
            "yyyy-MM-dd'T'HH:mm:ss.SSSZ", "yyyy-MM-dd HH:mm:ss",
            "MM/dd/yyyy HH:mm:ss", "MM/dd/yyyy'T'HH:mm:ss.SSS'Z'",
            "MM/dd/yyyy'T'HH:mm:ss.SSSZ", "MM/dd/yyyy'T'HH:mm:ss.SSS",
            "MM/dd/yyyy'T'HH:mm:ssZ", "MM/dd/yyyy'T'HH:mm:ss",
            "yyyy:MM:dd HH:mm:ss", "yyyyMMdd"
        )


        fun isAvaliable(code: String): Boolean {
            var service_LIST = ArrayList<String>()
            service_LIST.add("2")
            service_LIST.add("2.0")
            service_LIST.add("3")
            service_LIST.add("4")
            service_LIST.add("6")
            service_LIST.add("7")
            service_LIST.add("8")
            service_LIST.add("9")
            service_LIST.add("13")
            service_LIST.add("3.0")
            service_LIST.add("4.0")
            service_LIST.add("6.0")
            service_LIST.add("7.0")
            service_LIST.add("8.0")
            service_LIST.add("9.0")
            service_LIST.add("13.0")
            service_LIST.add("14")
            service_LIST.add("14.0")
            service_LIST.add("34")
            service_LIST.add("34.0")
            service_LIST.add("61")
            service_LIST.add("61.0")
            service_LIST.add("65")
            service_LIST.add("65.0")
            service_LIST.add("66")
            service_LIST.add("66.0")
            service_LIST.add("5")
            service_LIST.add("5.0")
            service_LIST.add("39")
            service_LIST.add("39.0")
            service_LIST.add("58")
            service_LIST.add("58.0")
            service_LIST.add("35")
            service_LIST.add("35.0")
            service_LIST.add("5")
            service_LIST.add("5.0")
            service_LIST.add("363")
            service_LIST.add("363.0")
            service_LIST.add("364")
            service_LIST.add("364.0")
            service_LIST.add("109")
            service_LIST.add("109.0")
            service_LIST.add("48")
            service_LIST.add("48.0")
            service_LIST.add("16")
            service_LIST.add("16.0")
            service_LIST.add("27.0")
            service_LIST.add("27")
            service_LIST.add("135.0")
            service_LIST.add("135")
            service_LIST.add("28.0")
            service_LIST.add("28")
            service_LIST.add("41.0")
            service_LIST.add("41")
            service_LIST.add("29.0")
            service_LIST.add("29")
            service_LIST.add("36")
            service_LIST.add("36.0")
            return service_LIST.contains(code)
        }

        fun service_name(context: Context, code: String): String {
            Log.d("Code", code)
            if (code.equals("3", true)) {
                return LanguageChange.changeMultiLang(context, "Issue of Duplicate RC")
            }
            if (code.equals("4", true)) {
                return LanguageChange.changeMultiLang(context, "Change of Address in RC")
            }
            if (code.equals("6", true)) {
                return LanguageChange.changeMultiLang(context, "Hypothecation Addition")
            }

            if (code.equals("7", true)) {
                return LanguageChange.changeMultiLang(context, "Hypothication Termination")
            }

            if (code.equals("8", true)) {

                return LanguageChange.changeMultiLang(context, "Hypothecation Continuation")
            }

            if (code.equals("13", true)) {

                return LanguageChange.changeMultiLang(context, "RC Particular")
            }
            if (code.equals("9", true)) {
                return LanguageChange.changeMultiLang(context, "No Objection Certificate (NOC)")
            }
            if (code.equals("35", true)) {
                return LanguageChange.changeMultiLang(context, "Temporary Permit")
            }
            if (code.equals(DUPLICATE_FITNESS_PURPOSE_CODE, true)) {
                return LanguageChange.changeMultiLang(
                    context,
                    context.getString(R.string.duplicate_fitness)
                )
            }
            if (code.equals(DUPLICATE_PERMIT_PURPOSE_CODE, true)) {
                return LanguageChange.changeMultiLang(
                    context,
                    context.getString(R.string.duplicate_permit_certificate)
                )
            }
            if (code.equals(RC_SURRENDER_PURPOSE_CODE, true)) {
                return LanguageChange.changeMultiLang(
                    context,
                    context.getString(R.string.rc_surrender)
                )
            }
            if (code.equals(RC_CACELLATION_PURPOSE_CODE, true)) {
                return LanguageChange.changeMultiLang(context, "RC Cancellation")
            }
            if (code.equals(NOMINEE_PURPOSE_CODE, true)) {
                return LanguageChange.changeMultiLang(context, "Addition of Nominee")
            }

            if (code.equals(RC_RELEASE_PURPOSE_CODE, true)) {
                return LanguageChange.changeMultiLang(context, "RC Release")
            }
            if (code.equals(VAHAN_COMPOUNDFEE_PURPOSE_CODE, true)) {
                return LanguageChange.changeMultiLang(context, "Compounding Fee Payment")
            }
            if (code.equals(RC_PERMIT_RENEWAL_PURPOSE_CODE, true)) {
                return LanguageChange.changeMultiLang(context, "Permit Renewal")
            }
            if (code.equals(TRANFER_OF_OWNERSHIP_PURPOSE_CODE, true)) {
                return LanguageChange.changeMultiLang(context, "Transfer of Ownership")
            }
            if (code.equals(UPDATE_MOBILE_PURPOSE_CODE, true)) {
                return LanguageChange.changeMultiLang(context, "Update Mobile No")
            }
            if (code.equals(SPEICAL_PERMIT_PURPOSE_CODE, true)) {
                return LanguageChange.changeMultiLang(context, "Special Permit")
            }
            if (code.equals(VEHICLE_FITNESS_TESTING_PURPOSE_CODE, true)) {
                return LanguageChange.changeMultiLang(context, "Vehicle Fitness Testing")
            }

            return "Vehicle Services"
        }


        @SuppressLint("SetTextI18n")
        fun conForPurCode(serviceSelection_HashMap: HashMap<String, String>): String {
            Log.d("Service Selection", serviceSelection_HashMap.toString())
            if (serviceSelection_HashMap.containsKey(DUPLICATE_RC)) {
                return DUPLICATE_RC_PURPOSE_CODE
            }
            if (serviceSelection_HashMap.containsKey(TRANFER_OF_OWNERSHIP)) {
                return TRANFER_OF_OWNERSHIP_PURPOSE_CODE
            }
            if (serviceSelection_HashMap.containsKey(CHANGE_OF_ADDRESS)) {
                return CHANGE_OF_ADDRESS_PURPOSE_CODE
            }
            if (serviceSelection_HashMap.containsKey(HYPOTHICATION_TERMINATION)) {
                return HYPOTHICATION_TERMINATION_PURPOSE_CODE
            }
            if (serviceSelection_HashMap.containsKey(HYPOTHECATION_CONTINUATION)) {
                return HYPOTHECATION_CONTINUATION_PURPOSE_CODE
            }

            if (serviceSelection_HashMap.containsKey(HYPOTHECATION_ADDITION)) {
                return HYPOTHECATION_ADDITION_PURPOSE_CODE

            }
            if (serviceSelection_HashMap.containsKey(RCPARTICULAR)) {
                return RCPARTICULAR_PURPOSE_CODE
            }
            if (serviceSelection_HashMap.containsKey(NOC)) {
                return NOC_PURPOSE_CODE
            }
            if (serviceSelection_HashMap.containsKey(NOC)) {
                return NOC_PURPOSE_CODE
            }
            if (serviceSelection_HashMap.containsKey(DUPLICATE_FITNESS)) {
                return DUPLICATE_FITNESS_PURPOSE_CODE
            }
            if (serviceSelection_HashMap.containsKey(RC_CANCALATION)) {
                return RC_CACELLATION_PURPOSE_CODE
            }
            if (serviceSelection_HashMap.containsKey(RC_SURRENDER)) {
                return RC_SURRENDER_PURPOSE_CODE
            }
            if (serviceSelection_HashMap.containsKey(TRANFER_OF_OWNERSHIP)) {
                return TRANFER_OF_OWNERSHIP_PURPOSE_CODE
            }
            if (serviceSelection_HashMap.containsKey(PERMIT_RENEWAL)) {
                return RC_PERMIT_RENEWAL_PURPOSE_CODE
            }
            if (serviceSelection_HashMap.containsKey(ALTERATION)) {
                return ALTERATION_PURPOSE_CODE
            }
            if (serviceSelection_HashMap.containsKey(MULTI_SELECT_SERVICE)) {
                return MULTISERVICE_PURPOSE_CODE
            }
            if (serviceSelection_HashMap.containsKey(UPDATE_MOBILE)) {
                return UPDATE_MOBILE_PURPOSE_CODE
            }
            return "500"
        }


        fun setVisbility(check: Boolean, view: View) {
            if (check) {
                view.visibility = View.GONE
            }
        }


        fun displayServiceName(context: Context, session: VahanSession): String {
            try {
                if (session.getCode().equals(DUPLICATE_RC_CODE, true)) {
                    return LanguageChange.changeMultiLang(context, "Issue of Duplicate RC")
                }
                if (session.getCode().equals(HYPOTHECATION_ADDITION_CODE, true)) {
                    return LanguageChange.changeMultiLang(context, "Hypothecation Addition")
                }
                if (session.getCode().equals(HYPOTHECATION_CONTINUATION_CODE, true)) {
                    return LanguageChange.changeMultiLang(context, "Hypothecation Continuation")
                }
                if (session.getCode().equals(HYPOTHICATION_TERMINATION_CODE, true)) {
                    return LanguageChange.changeMultiLang(context, "Hypothecation Termination")

                }
                if (session.getCode().equals(CHANGE_OF_ADDRESS_CODE, true)) {
                    return LanguageChange.changeMultiLang(context, "Change of Address in RC")
                }
                if (session.getCode().equals(TRANFER_OF_OWNERSHIP_CODE, true)) {
                    return LanguageChange.changeMultiLang(context, "Transfer of Ownership")
                }

                /*if (session.getCode().equals(TRANSFER_OF_OWNERSHIP_SELLER_CODE, true)) {
                    return LanguageChange.changeMultiLang(context, "Transfer of Ownership")
                }

                if (session.getCode().equals(TRANSFER_OF_OWNERSHIP_BUYER_CODE, true)) {
                    return LanguageChange.changeMultiLang(context, "Transfer of Ownership")
                }*/

                if (session.getCode().equals(RCPARTICULAR_CODE, true)) {
                    return LanguageChange.changeMultiLang(context, "RC Particulars against Fee")
                }

                if (session.getCode().equals(NOC_CODE, true)) {
                    return LanguageChange.changeMultiLang(context, "No Objection Certificate (NOC)")
                }

                if (session.getCode().equals(DUPLICATE_FITNESS_CODE, true)) {
                    return LanguageChange.changeMultiLang(context, "Duplicate Fitness Certificate")

                }
                if (session.getCode().equals(DUPLICATE_PERMIT_CODE, true)) {
                    return LanguageChange.changeMultiLang(context, "Duplicate Permit Certificate")

                }
                if (session.getCode().equals(RC_SURRENDER_RC_CODE, true)) {
                    return LanguageChange.changeMultiLang(context, "RC Surrender")
                }

                if (session.getCode().equals(RC_CANCELLATION_CODE, true)) {
                    return LanguageChange.changeMultiLang(context, "RC Cancellation")
                }
                if (session.getCode().equals(PAY_TAX_CODE, true)) {
                    return LanguageChange.changeMultiLang(context, "Pay Tax")
                }
                if (session.getCode().equals(PAY_TAX_ASS_CODE, true)) {
                    return LanguageChange.changeMultiLang(context, "Tax Assessment")
                }
                if (session.getCode().equals(RC_RELEASE_CODE, true)) {
                    return LanguageChange.changeMultiLang(context, "RC Release")
                }
                if (session.getCode().equals(TEMPERMIT_CODE, true)) {
                    return LanguageChange.changeMultiLang(context, "Temporary Permit")
                }
                if (session.getCode().equals(NP_CODE, true)) {
                    return LanguageChange.changeMultiLang(
                        context,
                        "Renewal of NP Authorization Permit"
                    )
                }
                if (session.getCode().equals(PERMIT_RENEWAL_CODE, true)) {
                    return LanguageChange.changeMultiLang(context, "Permit Renewal")
                }
                if (session.getCode().equals(COMPOUND_FEE_CODE, true)) {
                    return LanguageChange.changeMultiLang(context, "Compounding Fee Payment")
                }
                if (session.getCode().equals(Nominee_CODE, true)) {

                    return LanguageChange.changeMultiLang(context, "Addition of Nominee")
                }
                if (session.getCode().equals(MISELL_CODE, true)) {
                    return LanguageChange.changeMultiLang(context, "Miscellaneous Fee Payment")
                }
                if (session.getCode().equals(ALTERATION_CODE, true)) {
                    return LanguageChange.changeMultiLang(context, "Alteration of Vehicle")
                }
                if (session.getCode().equals(MULTI_SELECT_SERVICE_CODE)) {
                    return LanguageChange.changeMultiLang(context, "RC Services")
                }
                if (session.getCode().equals(SPEICAL_PERMIT_CODE)) {
                    return LanguageChange.changeMultiLang(context, "Special Permit")
                }
                if (session.getCode().equals(TRANSFER_PERMIT_CODE, true)) {
                    return LanguageChange.changeMultiLang(context, "Transfer of Permit")
                }
                if (session.getCode().equals(TRANSFER_PERMIT_SURRENDER_CODE, true)) {
                    return LanguageChange.changeMultiLang(context, "Permanent Surrender of Permit")
                }
                if (session.getCode().equals(TRANSFER_PERMIT_DEATH_CODE, true)) {
                    return LanguageChange.changeMultiLang(
                        context,
                        "Transfer of Permit (Death Case)"
                    )
                }
            } catch (e: Exception) {
                e.printStackTrace()
                return "Vehicle Services"
            }
            return "Vehicle Services"
        }

        // get purpose_code -->
        fun getPurposeCode(session: VahanSession): String {
            try {
                if (session.getCode().equals(DUPLICATE_RC_CODE, true)) {
                    return DUPLICATE_RC_PURPOSE_CODE
                }
                if (session.getCode().equals(HYPOTHECATION_ADDITION_CODE, true)) {
                    return HYPOTHECATION_ADDITION_PURPOSE_CODE
                }
                if (session.getCode().equals(HYPOTHECATION_CONTINUATION_CODE, true)) {
                    return HYPOTHECATION_CONTINUATION_PURPOSE_CODE

                }
                if (session.getCode().equals(HYPOTHICATION_TERMINATION_CODE, true)) {
                    return HYPOTHICATION_TERMINATION_PURPOSE_CODE

                }
                if (session.getCode().equals(CHANGE_OF_ADDRESS_CODE, true)) {
                    return CHANGE_OF_ADDRESS_PURPOSE_CODE

                }
                if (session.getCode().equals(TRANFER_OF_OWNERSHIP_CODE, true)) {
                    return TRANFER_OF_OWNERSHIP_PURPOSE_CODE
                }

                /*if (session.getCode().equals(TRANSFER_OF_OWNERSHIP_SELLER_CODE, true)) {
                    return TO_SELLER_PURPOSE_CODE
                }

                if (session.getCode().equals(TRANSFER_OF_OWNERSHIP_BUYER_CODE, true)) {
                    return TO_BUYER_PURPOSE_CODE
                }*/

                if (session.getCode().equals(RCPARTICULAR_CODE, true)) {
                    return RCPARTICULAR_PURPOSE_CODE
                }

                if (session.getCode().equals(NOC_CODE, true)) {
                    return NOC_PURPOSE_CODE
                }
                if (session.getCode().equals(DUPLICATE_FITNESS_CODE, true)) {
                    return DUPLICATE_FITNESS_PURPOSE_CODE
                }

                if (session.getCode().equals(RC_CANCELLATION_CODE, true)) {
                    return RC_CACELLATION_PURPOSE_CODE
                }
                if (session.getCode().equals(RC_SURRENDER_RC_CODE, true)) {
                    return RC_SURRENDER_PURPOSE_CODE
                }
                if (session.getCode().equals(DUPLICATE_PERMIT_CODE, true)) {
                    return DUPLICATE_PERMIT_PURPOSE_CODE
                }
                if (session.getCode().equals(PAY_TAX_CODE, true)) {
                    return Tax_PURPOSE_CODE
                }
                if (session.getCode().equals(PAY_TAX_ASS_CODE, true)) {
                    return Tax_PURPOSE_CODE
                }
                if (session.getCode().equals(RC_RELEASE_CODE, true)) {
                    return RC_RELEASE_PURPOSE_CODE
                }
                if (session.getCode().equals(TEMPERMIT_CODE, true)) {
                    return TempPermit_PURPOSE_CODE
                }
                if (session.getCode().equals(NP_CODE, true)) {
                    return RenewalNpAuthorization_CODE
                }
                if (session.getCode().equals(PERMIT_RENEWAL_CODE, true)) {
                    return RC_PERMIT_RENEWAL_PURPOSE_CODE
                }
                if (session.getCode().equals(MISELL_CODE, true)) {
                    return MISELL_PURPOSE_CODE
                }
                if (session.getCode().equals(COMPOUND_FEE_CODE, true)) {
                    return VAHAN_COMPOUNDFEE_PURPOSE_CODE
                }
                if (session.getCode().equals(ALTERATION_CODE, true)) {
                    return ALTERATION_PURPOSE_CODE
                }
                if (session.getCode().equals(UPDATE_MOBILE_CODE, true)) {
                    return UPDATE_MOBILE_PURPOSE_CODE
                }
                if (session.getCode().equals(MULTI_SELECT_SERVICE_CODE, true)) {
                    return MULTISERVICE_PURPOSE_CODE
                }
                if (session.getCode().equals(MULTI_SELECT_SERVICE_CODE, true)) {
                    return MULTISERVICE_PURPOSE_CODE
                }
                if (session.getCode().equals(RETENTION_REGISTRATION_NUMBER_CODE, true)) {
                    return RETENTION_REGISTRATION_PURPOSE_CODE
                }
                if (session.getCode().equals(SPEICAL_PERMIT_CODE, true)) {
                    return SPEICAL_PERMIT_PURPOSE_CODE
                }
                if (session.getCode().equals(TRANSFER_PERMIT_CODE, true) || session.getCode()
                        .equals(
                            TRANSFER_PERMIT_SURRENDER_CODE, true
                        ) || session.getCode().equals(
                        TRANSFER_PERMIT_DEATH_CODE, true
                    )
                ) {
                    return PERMIT_PURPOSE_CODE
                }
            } catch (e: Exception) {
                e.printStackTrace()
                return "Vehicle Services"
            }
            return "Vehicle Services"
        }


        fun OwnerConvertRcDetails(it: OwnerDetailPuccPermit): NrvDetails {
            var nrvDetails: NrvDetails? = null
            if (it != null) {
                var perma_address = it.p_add1 + ", " + it.p_add2 + "," + it.p_add3
                var curre_add = it.c_add1 + ", " + it.c_add2 + "," + it.c_add3

                nrvDetails = NrvDetails(
                    it.fit_upto,
                    it.vTHypthEntity?.fncr_name,
                    getInsupto(it.vtInsuranceCommonDto),
                    it.vtInsuranceCommonDto?.issuerName,
                    getPolicyNo(it.vtInsuranceCommonDto),
                    it.vtpucc?.pucc_upto.toString(),
                    it.vtpucc?.pucc_no.toString(),
                    "",
                    "",
                    "",
                    it.permitDetailDto?.permitValidUpto,
                    it.permitDetailDto?.permitValidFrom,
                    it.permitDetailDto?.permitType,
                    it.permitDetailDto?.issue_dt,
                    it.permitDetailDto?.pmt_no,
                    it.latesttaxdetails?.tax_upto.toString(),
                    it.norms_descr,
                    it.fuel_descr,
                    it.regn_dt,
                    it.model_name,
                    it.maker_name,
                    it.vch_catg,
                    it.vh_class_desc,
                    it.f_name,
                    it.owner_name,
                    it.c_state,
                    it.chasi_no,
                    it.eng_no,
                    it.ownerIdentification?.mobile_no.toString(),
                    it.off_cd.toString(),
                    it.owner_name,
                    perma_address,
                    curre_add,
                    it.regn_no,
                    it.state_cd,
                    it.vch_catg,
                    it.vh_class.toString(),
                    it.vehType,
                    it.vehTypeAsInt,
                    it.seat_cap,
                    it.owner_sr,
                    it.permitDetailDto?.pmt_type_code,
                    it.permitDetailDto?.pmt_catg_code,
                    it.vtInsuranceCommonDto?.insuranceFrom,
                    it.vTHypthEntity, it.off_name
                )
                return nrvDetails
            }
            return nrvDetails!!
        }

        fun getPolicyNo(dto: VtInsuranceCommonDto?): String {
            if (dto != null) {
                if (DashUtils.is_Null(dto.policy_no)) {
                    if (DashUtils.is_Null(dto.policyNo)) {
                        return " "
                    } else {
                        return dto.policyNo.toString()
                    }
                } else {
                    return dto.policy_no.toString()
                }
            } else {
                return " "
            }
        }


        fun getInsupto(dto: VtInsuranceCommonDto?): String {
            if (dto != null) {
                if (DashUtils.is_Null(dto.insuranceUpto as String?)) {
                    if (DashUtils.is_Null(dto.ins_upto as String?)) {
                        if (DashUtils.is_Null(dto.insUpto as String?)) {
                            return " "
                        } else {
                            return dto.insUpto.toString()
                        }
                    } else {
                        return dto.ins_upto.toString()
                    }

                } else {
                    return dto.insuranceUpto.toString()
                }

            }
            return " "
        }


        // state name -- >
        fun createStateList(State_code: String): String {
            //  Log.e("StateCode",State_code)
            var stateList: HashMap<String, String> = HashMap()
            stateList["AN"] = "Andaman and Nicobar Islands"
            stateList["AP"] = "Andhra Pradesh"
            stateList["AR"] = "Arunachal Pradesh"
            stateList["AS"] = "Assam"
            stateList["BR"] = "Bihar"
            stateList["CG"] = "Chhattisgarh"
            stateList["CH"] = "Chandigarh"
            stateList["DH"] = "Dadra and Nagar Haveli"
            stateList["DD"] = "Daman and Diu"
            stateList["DL"] = "Delhi"
            stateList["GA"] = "Goa"
            stateList["GJ"] = "Gujarat"
            stateList["HR"] = "Haryana"
            stateList["HP"] = "Himachal Pradesh"
            stateList["JK"] = "Jammu and Kashmir"
            stateList["JH"] = "Jharkhand"
            stateList["KA"] = "Karnataka"
            stateList["KL"] = "Kerala"
            stateList["LD"] = "Lakshadweep"
            stateList["MP"] = "Madhya Pradesh"
            stateList["MH"] = "Maharashtra"
            stateList["MN"] = "Manipur"
            stateList["ML"] = "Meghalaya"
            stateList["MZ"] = "Mizoram"
            stateList["NL"] = "Nagaland"
            stateList["OR"] = "Odisha"
            stateList["OD"] = "Odisha"
            stateList["PY"] = "Puducherry"
            stateList["PB"] = "Punjab"
            stateList["RJ"] = "Rajasthan"
            stateList["SK"] = "Sikkim"
            stateList["TN"] = "Tamil Nadu"
            stateList["TS"] = "Telangana"
            stateList["TR"] = "Tripura"
            stateList["UK"] = "Uttarakhand"
            stateList["UP"] = "Uttar Pradesh"
            stateList["WB"] = "West Bengal"
            return stateList[State_code].toString()
        }


        fun createStateList(stateList: HashMap<String, String>): HashMap<String, String> {
            stateList.clear()
            stateList["AN"] = "Andaman and Nicobar Islands"
            stateList["AP"] = "Andhra Pradesh"
            stateList["AR"] = "Arunachal Pradesh"
            stateList["AS"] = "Assam"
            stateList["BR"] = "Bihar"
            stateList["CG"] = "Chandigarh"
            stateList["CH"] = "Chandigarh"
            stateList["DH"] = "Dadra and Nagar Haveli"
            stateList["DD"] = "Daman and Diu"
            stateList["DL"] = "Delhi"
            stateList["GA"] = "Goa"
            stateList["GJ"] = "Gujarat"
            stateList["HR"] = "Haryana"
            stateList["HP"] = "Himachal Pradesh"
            stateList["JK"] = "Jammu and Kashmir"
            stateList["JH"] = "Jharkhand"
            stateList["KA"] = "Karnataka"
            stateList["KL"] = "Kerala"
            stateList["LD"] = "Lakshadweep"
            stateList["MP"] = "Madhya Pradesh"
            stateList["MH"] = "Maharashtra"
            stateList["MN"] = "Manipur"
            stateList["ML"] = "Meghalaya"
            stateList["MZ"] = "Mizoram"
            stateList["NL"] = "Nagaland"
            stateList["OR"] = "Odisha"
            stateList["PY"] = "Puducherry"
            stateList["PB"] = "Punjab"
            stateList["RJ"] = "Rajasthan"
            stateList["SK"] = "Sikkim"
            stateList["TN"] = "Tamil Nadu"
            stateList["TS"] = "Telangana"
            stateList["TR"] = "Tripura"
            stateList["UK"] = "Uttarakhand"
            stateList["UP"] = "Uttar Pradesh"
            stateList["WB"] = "West Bengal"

            return stateList
        }


        fun convertNocAuthToModle(authorty: String): RtoNameModle {
            /* val jsonarray: JSONArray = JSONArray(authorty)
             var RtoNameModle = RtoNameModle()
             for (i in 0 until jsonarray.length())
             {
                 val jsonobject = jsonarray.getJSONObject(i)
                 val off_type_cd: String = jsonobject.getString("off_type_cd")
                 if (off_type_cd.equals("0")) {
                     val off_cd = jsonobject.getString("off_cd")
                     val off_name = jsonobject.getString("off_name")
                     val off_add1 = jsonobject.getString("off_add1")
                     val pin_cd = jsonobject.getString("pin_cd")
                     val village_cd = jsonobject.getString("village_cd")
                     val taluk_cd = jsonobject.getString("taluk_cd")
                     val dist_cd = jsonobject.getString("dist_cd")
                     val mobile_no = jsonobject.getString("mobile_no")
                     val landline = jsonobject.getString("landline")
                     val email_id = jsonobject.getString("email_id")
                     val off_under_cd = jsonobject.getString("off_under_cd")
                     val state_cd = jsonobject.getString("state_cd")

                     var rtoNameModleItem = RtoNameModleItem(dist_cd, email_id, landline, mobile_no, off_add1, off_cd, off_name, off_type_cd, off_under_cd, pin_cd, state_cd, taluk_cd, village_cd)
                     RtoNameModle.add(rtoNameModleItem)

                 }

             }
 */
            val rtoNameModel1 = RtoNameModle().apply { addAll(passForNocRTO(authorty)) }
            return rtoNameModel1
        }

        fun passForNocRTO(jsonArrayString: String): List<RtoNameModleItem> {
            val gson = Gson()
            val listType = object : TypeToken<List<RtoNameModleItem>>() {}.type
            val personList = gson.fromJson<List<RtoNameModleItem>>(jsonArrayString, listType)

            // Filter the list based on the condition
            //  return personList.filter { it.off_type_cd.toInt() >= 0 && it.off_name.contains("-") }
            return personList.filter { it.off_type_cd.equals("0", true) }
        }


        fun getFinalSubmit(
            paymentRequest: BeforePaymentRequest,
            application_no: String,
            purpose_code: String,
            receipt_date: String,
            receipt_no: String,
            receipt_amount: Double
        ): BeforePaymentRequest {
            val channgeOfAdressDto1: ChaangeOfAddressStatus? = null
            val durcdto: dulicateRcResponseModle? = null
            val hpaDto: HPAResModle? = null
            val hptDto: HptTerResponse? = null
            val nocDto: NocDraftResponse? = null

            if (purpose_code.equals(DUPLICATE_RC_PURPOSE_CODE)) {

            }

            if (purpose_code.equals(CHANGE_OF_ADDRESS_PURPOSE_CODE)) {

            }
            if (purpose_code.equals(HYPOTHECATION_ADDITION_PURPOSE_CODE)) {

            }
            if (purpose_code.equals(HYPOTHICATION_TERMINATION_PURPOSE_CODE)) {

            }

            if (purpose_code.equals(NOC_PURPOSE_CODE)) {

            }


            val final_sub: BeforePaymentRequest = BeforePaymentRequest(
                null,
                null,
                paymentRequest.aadharauth,
                application_no,
                paymentRequest.channgeOfAdressDto,
                paymentRequest.comp_cd,
                paymentRequest.durcdto,
                paymentRequest.fir_dt,
                paymentRequest.fir_no,
                paymentRequest.hpaDto,
                paymentRequest.hptDto,
                paymentRequest.idv,
                paymentRequest.ins_from,
                paymentRequest.ins_type,
                paymentRequest.ins_upto,
                paymentRequest.msg,
                paymentRequest.nocDto,
                paymentRequest.off_cd,
                paymentRequest.op_dt,
                paymentRequest.police_station,
                paymentRequest.policy_no,
                paymentRequest.pur_cd,
                receipt_date,
                receipt_no,
                receipt_amount,
                paymentRequest.reason,
                paymentRequest.regn_no,
                paymentRequest.state_cd,
                paymentRequest.state_header,
                paymentRequest.status,
                paymentRequest.tax_mode,
                paymentRequest.vh_class,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null, null
            )

            return final_sub
        }

        fun getReasonCode(reason: String): Int {

            if (reason.equals("COMMON", true)) {
                return 0
            } else if (reason.equals("LOST", true)) {
                return 1

            } else if (reason.equals("THEFT", true)) {
                return 2

            } else if (reason.equals("TORN", true)) {
                return 3

            } else if (reason.equals("OTHER", true)) {
                return 4

            } else {
                return 5

            }
        }


        fun f1(d: String): Long {
            if (d != null) {

                for (i in formats.indices) {
                    val sdf = SimpleDateFormat(formats[i])
                    try {
                        val date: Date = sdf.parse(d)
                        val millis: Long = date.time
                        return millis
                        break
                    } catch (e: Exception) {

                    }
                }
            }
            return 0

        }


        @SuppressLint("SuspiciousIndentation")
        fun TaxOwnerConvertRcDetails(it: OwnerDetailPuccPermit): NrvDetails {

            var nrvDetails: NrvDetails? = null
            if (it != null) {


                var perma_address = it.p_add1 + ", " + it.p_add2 + "," + it.p_add3
                var curre_add = it.c_add1 + ", " + it.c_add2 + "," + it.c_add3

                /*
                                nrvDetails = NrvDetails(it.fit_upto, it.vTHypthEntity?.fncr_name, it.vtInsuranceCommonDto?.insuranceUpto.toString(), it.vtInsuranceCommonDto?.issuerName, it.vtInsuranceCommonDto?.policy_no, it.vtpucc?.pucc_upto.toString(), it.vtpucc?.pucc_no.toString(), "", "",
                                    "", it.permitDetailDto?.permitValidUpto, it.permitDetailDto?.permitValidFrom, it.permitDetailDto?.permitType,
                                    it.permitDetailDto?.issue_dt.toString(), it.permitDetailDto?.pmt_no, it.latesttaxdetails?.tax_upto.toString(), it.norms_descr, it.fuel_descr,
                                    it.regn_dt, it.model_name, it.maker_name, it.vch_catg, it.vh_class_desc, it.f_name, it.owner_name, it.c_state, it.chasi_no, it.eng_no, it.ownerIdentification?.mobile_no.toString(), it.off_cd.toString(), it.owner_name, perma_address, curre_add, it.regn_no, it.state_cd, it.vch_catg, it.vh_class.toString(),it.vehType,it.vehTypeAsInt,it.seat_cap,0,it.permitDetailDto?.pmt_type_code,it.permitDetailDto?.pmt_catg_code,it.vtInsuranceCommonDto?.insuranceFrom)
                */

                nrvDetails = NrvDetails(
                    it.fit_upto,
                    it.vTHypthEntity?.fncr_name,
                    getInsupto(it.vtInsuranceCommonDto),
                    it.vtInsuranceCommonDto?.issuerName,
                    getPolicyNo(it.vtInsuranceCommonDto),
                    it.vtpucc?.pucc_upto.toString(),
                    it.vtpucc?.pucc_no.toString(),
                    "",
                    "",
                    "",
                    it.permitDetailDto?.permitValidUpto,
                    it.permitDetailDto?.permitValidFrom,
                    it.permitDetailDto?.permitType,
                    it.permitDetailDto?.issue_dt.toString(),
                    it.permitDetailDto?.pmt_no,
                    it.latesttaxdetails?.tax_upto.toString(),
                    it.norms_descr,
                    it.fuel_descr,
                    it.regn_dt,
                    it.model_name,
                    it.maker_name,
                    it.vch_catg,
                    it.vh_class_desc,
                    it.f_name,
                    it.owner_name,
                    it.c_state,
                    it.chasi_no,
                    it.eng_no,
                    it.ownerIdentification?.mobile_no.toString(),
                    it.off_cd.toString(),
                    it.owner_name,
                    perma_address,
                    curre_add,
                    it.regn_no,
                    it.state_cd,
                    it.vch_catg,
                    it.vh_class.toString(),
                    it.vehType,
                    it.vehTypeAsInt,
                    it.seat_cap,
                    it.owner_sr,
                    it.permitDetailDto?.pmt_type_code,
                    it.permitDetailDto?.pmt_catg_code,
                    it.vtInsuranceCommonDto?.insuranceFrom,
                    null, it.off_name
                )

                return nrvDetails

            }

            return nrvDetails!!

        }

        fun dateformatForRcCance(date: String): String {
            try {
                val sdf = SimpleDateFormat("dd-MM-yyyy")
                val sdf2 = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US)
                sdf2.timeZone = TimeZone.getTimeZone("UTC")

                return sdf2.format(sdf.parse(date))
            } catch (e: ParseException) {
                e.printStackTrace()
                return date
            }
        }

        fun getPeriodMode(periodMode: String): String {

            if (periodMode.equals("Days", true)) {
                return "D"
            } else if (periodMode.equals("Weeks", true)) {
                return "W"
            } else if (periodMode.equals("Months", true)) {
                return "M"
            } else if (periodMode.equals("year", true)) {
                return "M"
            } else {
                return ""
            }
        }

        fun getPeriodString(periodMode: String): String {

            if (periodMode.equals("Days") || periodMode.equals("D")) {
                return "Days"
            } else if (periodMode.equals("Weeks") || periodMode.equals("W")) {
                return "Weeks"
            } else if (periodMode.equals("Months") || periodMode.equals("M")) {
                return "Months"
            } else if (periodMode.equals("year", true) || periodMode.equals(
                    "y",
                    ignoreCase = true
                )
            ) {
                return "Year"
            } else {
                return ""
            }
        }


        fun formatdate(fdate: String?): String? {
            var datetime: String? = null
            val inputFormat: DateFormat = SimpleDateFormat("dd-MM-yyyy")
            val d = SimpleDateFormat("yyyy-MM-dd")
            try {
                val convertedDate: Date = inputFormat.parse(fdate)
                datetime = d.format(convertedDate)
            } catch (e: ParseException) {
            }
            return datetime
        }

        fun formatdate1(fdate: String?): String? {
            var datetime: String? = null
            val inputFormat: DateFormat = SimpleDateFormat("yyyy-MM-dd")
            val d = SimpleDateFormat("dd-MM-yyyy")
            try {
                val convertedDate: Date = inputFormat.parse(fdate)
                datetime = d.format(convertedDate)
            } catch (e: ParseException) {
            }
            return datetime
        }

        fun checkPermit(purpose_code: String): Boolean {

            val permitRecord = kotlin.collections.ArrayList<String>()
            permitRecord.add(RC_PERMIT_RENEWAL_PURPOSE_CODE)
            permitRecord.add(DUPLICATE_PERMIT_PURPOSE_CODE)
            permitRecord.add(TempPermit_PURPOSE_CODE)
            permitRecord.add(RenewalNpAuthorization_CODE)
            permitRecord.add(SPEICAL_PERMIT_PURPOSE_CODE)
            permitRecord.add(PERMIT_TRANSFER_PURPOSE_CODE)
            permitRecord.add(PERMANENT_SURRENDER_PERMIT_PURPOSE_CODE)
            permitRecord.add(PERMIT_TRANSFER_DEATH_PURPOSE_CODE)
            permitRecord.add(PERMIT_PURPOSE_CODE)
            permitRecord.add("46")
            return permitRecord.contains(purpose_code)
        }

        fun getdays(): kotlin.collections.ArrayList<String> {
            var days = ArrayList<String>()
            for (i in 1..120) {
                days.add(i.toString())
            }
            return days
        }

        fun getweeks(): kotlin.collections.ArrayList<String> {
            var days = ArrayList<String>()
            for (i in 1..17) {
                days.add(i.toString())
            }
            return days
        }


        fun getmonths(): kotlin.collections.ArrayList<String> {
            var days = ArrayList<String>()
            for (i in 1..4) {
                days.add(i.toString())
            }
            return days
        }


        fun validate(context: Context, message: String?) {
            val d = Dialog(context)
            d.setContentView(R.layout.msg_dialog)
            d.setCanceledOnTouchOutside(false)
            d.setCancelable(false)
            d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

            val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
            val ok_button: TextView = d.findViewById(R.id.pop_up_close)
            val tv_title: TextView = d.findViewById(R.id.tv_title)
            txt_dialog.text = message

            var langSession = LanguageKeySession(context)
            tv_title.text =
                langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
            ok_button.text = langSession.getPrefsData(
                LanguageConstants.BTN_OK,
                context.getString(R.string.ok_txt)
            )


            ok_button.setOnClickListener {
                d.dismiss()
                // finish()


            }
            d.show()
        }


        fun validate_close(context: Context, message: String?) {
            val d = Dialog(context)
            d.setContentView(R.layout.msg_dialog)
            d.setCanceledOnTouchOutside(false)
            d.setCancelable(false)
            d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

            val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
            val ok_button: TextView = d.findViewById(R.id.pop_up_close)
            val tv_title: TextView = d.findViewById(R.id.tv_title)
            txt_dialog.text = message

            var langSession = LanguageKeySession(context)
            tv_title.text =
                langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
            ok_button.text = langSession.getPrefsData(
                LanguageConstants.BTN_OK,
                context.getString(R.string.ok_txt)
            )


            ok_button.setOnClickListener {
                d.dismiss()
                (context as Activity).finish()
            }
            d.show()
        }


        fun getServiceName(context: Context, code: String): String {
            if (code.equals("3", true)) {
                return "Issue of Duplicate RC"
            }
            if (code.equals("4", true)) {
                return "Change of Address in RC"
            }
            if (code.equals("6", true)) {
                return "Hypothecation Addition"
            }

            if (code.equals("7", true)) {
                return "Hypothication Termination"
            }

            if (code.equals("8", true)) {

                return "Hypothecation Continuation"
            }

            if (code.equals("13", true)) {

                return "RC Particular"
            }
            if (code.equals("9", true)) {
                return "No Objection Certificate (NOC)"
            }
            if (code.equals("35", true)) {
                return "Temporary Permit"
            }
            if (code.equals(DUPLICATE_FITNESS_PURPOSE_CODE, true)) {
                return context.getString(R.string.duplicate_fitness)
            }
            if (code.equals(DUPLICATE_PERMIT_PURPOSE_CODE, true)) {
                return context.getString(R.string.duplicate_permit_certificate)
            }
            if (code.equals(RC_SURRENDER_PURPOSE_CODE, true)) {
                return context.getString(R.string.rc_surrender)
            }
            if (code.equals(RC_CACELLATION_PURPOSE_CODE, true)) {
                return "RC Cancellation"
            }
            if (code.equals(NOMINEE_PURPOSE_CODE, true)) {
                return "Addition of Nominee"
            }

            if (code.equals(RC_RELEASE_PURPOSE_CODE, true)) {
                return "RC Release"
            }
            if (code.equals(VAHAN_COMPOUNDFEE_PURPOSE_CODE, true)) {
                return "Compounding Fee Payment"
            }
            if (code.equals(RC_PERMIT_RENEWAL_PURPOSE_CODE, true)) {
                return "Permit Renewal"
            }
            if (code.equals(TRANFER_OF_OWNERSHIP_PURPOSE_CODE, true)) {
                return "Transfer of Ownership"
            }
            return "Vehicle Services"
        }

        /*
                fun convertFancyModel(authorty: String): RtoNameModle {
                    val jsonarray: JSONArray = JSONArray(authorty)
                    var RtoNameModle = RtoNameModle()
                    for (i in 0 until jsonarray.length()) {
                        val jsonobject = jsonarray.getJSONObject(i)
                        val off_type_cd: String = jsonobject.getString("off_type_cd")
                        val off_name:String=jsonobject.getString("off_name")
                        if (off_type_cd.toInt()>=0 && !off_name.contains("-")) {
                            val off_cd = jsonobject.getString("off_cd")
                            val off_name = jsonobject.getString("off_name")
                            val off_add1 = jsonobject.getString("off_add1")
                            val pin_cd = jsonobject.getString("pin_cd")
                            val village_cd = jsonobject.getString("village_cd")
                            val taluk_cd = jsonobject.getString("taluk_cd")
                            val dist_cd = jsonobject.getString("dist_cd")
                            val mobile_no = jsonobject.getString("mobile_no")
                            val landline = jsonobject.getString("landline")
                            val email_id = jsonobject.getString("email_id")
                            val off_under_cd = jsonobject.getString("off_under_cd")
                            val state_cd = jsonobject.getString("state_cd")

                            var rtoNameModleItem = RtoNameModleItem(dist_cd, email_id, landline, mobile_no, off_add1, off_cd, off_name, off_type_cd, off_under_cd, pin_cd, state_cd, taluk_cd, village_cd)
                            RtoNameModle.add(rtoNameModleItem)
                        }
                    }
                    return RtoNameModle

                }
        */


        fun convertFancyModel(authority: String): RtoNameModle {
            /* val jsonarray = JSONArray(authority)
             val gson = Gson()
             val rtoNameModel = RtoNameModle()

             for (i in 0 until jsonarray.length())
             {
                 val jsonobject = jsonarray.getJSONObject(i)
                 val offTypeCd: String = jsonobject.getString("off_type_cd")
                 val offName: String = jsonobject.getString("off_name")

                 if (offTypeCd.toInt() >= 0 && !offName.contains("-")) {
                     val rtoNameModelItem = gson.fromJson(jsonobject.toString(), RtoNameModleItem::class.java)
                     rtoNameModel.add(rtoNameModelItem)
                 }
             }*/


            val rtoNameModel1 =
                RtoNameModle().apply { addAll(parseJsonArrayWithCondition(authority)) }
            return rtoNameModel1
        }

        fun parseJsonArrayWithCondition(jsonArrayString: String): List<RtoNameModleItem> {
            val gson = Gson()
            val listType = object : TypeToken<List<RtoNameModleItem>>() {}.type
            val personList = gson.fromJson<List<RtoNameModleItem>>(jsonArrayString, listType)

            // Filter the list based on the condition
            //  return personList.filter { it.off_type_cd.toInt() >= 0 && it.off_name.contains("-") }
            return personList.filter { it.off_type_cd.toInt() >= 0 }
        }


        fun getClassNameByPurCode(code: String): String {
            val classNameHash: HashMap<String, String> = HashMap<String, String>()
            classNameHash.put(DUPLICATE_RC_PURPOSE_CODE, "IsueOfDuplicateMultiService")
            classNameHash.put(CHANGE_OF_ADDRESS_PURPOSE_CODE, "ChangeOfAddressMultiService")
            classNameHash.put(
                HYPOTHICATION_TERMINATION_PURPOSE_CODE,
                "HypothecationTerminationActivityMultiService"
            )
            classNameHash.put(
                HYPOTHECATION_ADDITION_PURPOSE_CODE,
                "HypothecationAdditionActivityMultiService"
            )
            classNameHash.put(
                HYPOTHECATION_CONTINUATION_PURPOSE_CODE,
                "HypothecationContinuationActivityMulti"
            )
            classNameHash.put(TRANFER_OF_OWNERSHIP_PURPOSE_CODE, "TransferOfOwnerMultiScreen")
            return classNameHash.get(code).toString()
        }

        // fOR TO
        fun getClassNameByPurCodeForTO(code: String, type: String): String {
            val classNameHash: HashMap<String, String> = HashMap<String, String>()
            classNameHash.put(
                HYPOTHICATION_TERMINATION_PURPOSE_CODE,
                "HypothecationTerminationActivityMultiServiceTO"
            )
            classNameHash.put(
                HYPOTHECATION_ADDITION_PURPOSE_CODE,
                "HypothecationAdditionActivityMultiServiceTO"
            )
            classNameHash.put(
                HYPOTHECATION_CONTINUATION_PURPOSE_CODE,
                "HypothecationContinuationActivityMultiTO"
            )

            if (type.equals("S", true)) {
                classNameHash.put(
                    TRANFER_OF_OWNERSHIP_PURPOSE_CODE,
                    "TransferOfOwnerShipActivitySeller"
                )
                classNameHash.put(DUPLICATE_RC_PURPOSE_CODE, "IsueOfDuplicateMultiServiceTO")
            } else {
                classNameHash.put(TRANFER_OF_OWNERSHIP_PURPOSE_CODE, "TOBuyerMainActivity")
                classNameHash.put(DUPLICATE_RC_PURPOSE_CODE, "IssueOfDuplicateMultiServiceToBuyer")
            }
            return classNameHash.get(code).toString()
        }


        fun convertStringListToInteger(list: ArrayList<String>?): kotlin.collections.ArrayList<Int> {
            var integerArrayList = ArrayList<Int>()
            if (list!!.size > 0) {
                for (item in list.indices) {
                    integerArrayList.add(list[item].toInt())
                }
            }
            return integerArrayList
        }

        fun convertIntListToString(list: ArrayList<Int>?): kotlin.collections.ArrayList<String> {
            var integerArrayList = ArrayList<String>()
            if (list!!.size > 0) {
                for (item in list.indices) {
                    integerArrayList.add(list[item].toString())
                }
            }
            return integerArrayList
        }


        fun getServiceNameMultiService(context: Context, code: String): String {
            if (code.equals("3", true)) {

                return service_name(context, code)
                //  return "Issue of\n Duplicate RC"
            }
            if (code.equals("4", true)) {

                return service_name(context, code)
                //  return "Change of Address\n in RC"
            }
            if (code.equals("6", true)) {

                return service_name(context, code)
                // return "Hypothecation Addition"
            }

            if (code.equals("7", true)) {

                return service_name(context, code)
                //  return "Hypothication Termination"
            }

            if (code.equals("8", true)) {

                return service_name(context, code)
                // return "Hypothecation Continuation"
            }

            if (code.equals("13", true)) {

                return service_name(context, code)
                //  return "RC Particular"
            }
            if (code.equals("9", true)) {
                return service_name(context, code)
                // return "No Objection Certificate (NOC)"
            }
            if (code.equals("35", true)) {
                return service_name(context, code)
                //  return "Temporary Permit"
            }
            if (code.equals(DUPLICATE_FITNESS_PURPOSE_CODE, true)) {
                return service_name(context, code)
                //   return context.getString(R.string.duplicate_fitness)
            }
            if (code.equals(DUPLICATE_PERMIT_PURPOSE_CODE, true)) {
                return service_name(context, code)
                // return context.getString(R.string.duplicate_permit_certificate)
            }
            if (code.equals(RC_SURRENDER_PURPOSE_CODE, true)) {
                return context.getString(R.string.rc_surrender)
            }
            if (code.equals(RC_CACELLATION_PURPOSE_CODE, true)) {
                return "RC Cancellation"
            }
            if (code.equals(NOMINEE_PURPOSE_CODE, true)) {
                return "Addition of Nominee"
            }

            if (code.equals(RC_RELEASE_PURPOSE_CODE, true)) {
                return "RC Release"
            }
            if (code.equals(VAHAN_COMPOUNDFEE_PURPOSE_CODE, true)) {
                return "Compounding Fee Payment"
            }
            if (code.equals(RC_PERMIT_RENEWAL_PURPOSE_CODE, true)) {
                return "Permit Renewal"
            }
            if (code.equals(TRANFER_OF_OWNERSHIP_PURPOSE_CODE, true)) {
                return "Transfer of \nOwnership"
            }
            return "Vehicle Services"
        }

        fun getCurrentClass(purCode: String, purSel: ArrayList<String>?): String {
            var className = "0"
            try {
                var getIndexPos: Int = purSel!!.indexOf(purCode)
                var incrementPos = getIndexPos + 1
                if (incrementPos < purSel.size) {
                    var redirectPurcode: String = purSel[incrementPos]
                    var class_name = getClassNameByPurCode(redirectPurcode)
                    return class_name
                } else {
                    return REDIRECT

                }
            } catch (e: Exception) {
                return className
                e.printStackTrace()

            }
            return className

        }

        fun getNexttoTO(purCode: String, purSel: ArrayList<String>?): Boolean {
            try {
                var getIndexPos: Int = purSel!!.indexOf(purCode)
                var incrementPos = getIndexPos + 1
                return purSel[incrementPos].equals(TRANFER_OF_OWNERSHIP_PURPOSE_CODE)

            } catch (e: Exception) {
                return false
                e.printStackTrace()

            }
            return false
        }


        //Get Current Class for TO----
        fun getCurrentClassforTO(
            purCode: String,
            purSel: ArrayList<String>?,
            type: String
        ): String {
            var className = "0"
            try {
                var getIndexPos: Int = purSel!!.indexOf(purCode)
                var incrementPos = getIndexPos + 1
                if (incrementPos < purSel.size) {
                    var redirectPurcode: String = purSel[incrementPos]
                    var class_name = getClassNameByPurCodeForTO(redirectPurcode, type)
                    return class_name
                } else {
                    return REDIRECT
                }
            } catch (e: Exception) {
                return className
                e.printStackTrace()

            }
            return className
        }


        fun redirectToHome(context: Context) {
            /* val intent = Intent(context, DashBoard::class.java)
             val session = PaggingSession(context)
             session.savePage(1)
             intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
             context.startActivity(intent)
 */            (context as Activity).finish()
        }


        /*
            Method to convert update mobile vehicle details into Nrv details
         */
        fun OwnerConvertRcDetailsForUpdateMobile(
            it: OwnerDetailEntity,
            enteredMobileNo: String
        ): NrvDetails {
            var nrvDetails: NrvDetails? = null
            if (it != null) {
                var perma_address = it.p_add1 + ", " + it.p_add2 + "," + it.p_add3
                var curre_add = it.c_add1 + ", " + it.c_add2 + "," + it.c_add3

                nrvDetails = NrvDetails(
                    it.fit_upto,
                    "",
                    "",
                    "",
                    "",
                    "",
                    "",
                    "",
                    "",
                    "",
                    "",
                    "",
                    "",
                    "",
                    "",
                    "",
                    it.norms_descr,
                    it.fuel_descr,
                    it.regn_dt,
                    it.model_name,
                    it.maker_name,
                    it.vch_catg,
                    it.vh_class_desc,
                    it.f_name,
                    it.owner_name,
                    it.c_state,
                    it.chasi_no,
                    it.eng_no,
                    enteredMobileNo.toString(),
                    it.off_cd.toString(),
                    it.owner_name,
                    perma_address,
                    curre_add,
                    it.regn_no,
                    it.state_cd,
                    it.vch_catg,
                    it.vh_class.toString(),
                    "",
                    0,
                    it.seat_cap,
                    it.owner_sr,
                    "",
                    "",
                    "",
                    null, it.off_name
                )
                return nrvDetails
            }
            return nrvDetails!!
        }


    }
}