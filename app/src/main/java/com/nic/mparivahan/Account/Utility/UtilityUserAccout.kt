package com.nic.mparivahan.Account.Utility

import android.app.Dialog
import android.content.Context
import android.os.Build
import android.util.Log
import android.view.Window
import android.widget.TextView
import com.google.gson.Gson
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.Contstant.Companion.CTZ_SIG
import com.nic.mparivahan.Conts.Contstant.Companion.changeTimeStampToDate
import com.nic.mparivahan.Conts.Contstant.Companion.getCurrenTime
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.sutils
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.FcmTokenSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.Tax.Model.Afterpayment
import com.nic.mparivahan.VahanEkyc.Wrapper.EkycModel.eKycRequest
import com.nic.mparivahan.VahanServices.VahanLog.DocUpdateLogs
import com.nic.mparivahan.VahanServices.VahanModel.AfterPaymentResponse
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import org.json.JSONObject
import java.time.format.DateTimeFormatter
import java.util.regex.Pattern

class UtilityUserAccout {


    companion object {
        const val REG = "^(\\+91[\\-\\s]?)?[0]?(91)?[6789]\\d{9}\$"

        val EMAIL_ADDRESS_PATTERN = Pattern.compile(
            "[a-zA-Z0-9\\+\\.\\_\\%\\-\\+]{1,256}" +
                    "\\@" +
                    "[a-zA-Z0-9][a-zA-Z0-9\\-]{0,64}" +
                    "(" +
                    "\\." +
                    "[a-zA-Z0-9][a-zA-Z0-9\\-]{0,25}" +
                    ")+"
        )

        val USERNAME_PATTERN = Pattern.compile(
            "/^[A-Za-z][A-Za-z\\-]" + "([A-Za-z][A-Za-z\\-]+)*/"

        )

        fun getRequestParamSendOtp(mobile_number: String, id: Int): JSONObject {
            val json = JSONObject()
            //  json.put("smsCtzId", id)
            json.put("smsEvent", "CTZ_REG")
            json.put("smsMobile", mobile_number)

            val versionObj = JSONObject()
            versionObj.put("smsAlert", json)

            //Protect AI change
            versionObj.put("tid", Contstant.hashKey)
            Log.d("pro_getRequestParamSendOtp", versionObj.toString())
            return versionObj;
        }

        //for otp verfy request -->
        fun otpVerifyRequest(otp: String, otpid: String): JSONObject {
            val json = JSONObject()
            json.put("otpSmsId", otpid.toLong())
            json.put("otpVal", otp)

            val versionObj = JSONObject()
            versionObj.put("smsOtp", json)
            return versionObj;
        }
        //eKycRequest

        fun eKycRequest(ekyc: eKycRequest): String {
            var gson = Gson()
            var req: String = gson.toJson(ekyc)
            return req.toString();
        }


        fun otpVerifyRequestForDoc(
            otp: String,
            otpid: String,
            device_id: String,
            mobile_no: String,
            tid: String,
            docnumber: String,
            citizenId: String,
            docType: String,
            dob: String
        ): JSONObject {

            val docReq = JSONObject()
            docReq.put("docCtzId", citizenId.toLong())
            docReq.put("docNumber", docnumber.trim())
            docReq.put("docType", docType)
            if (docType.equals("DL")) {
                docReq.put("docDob", sutils.changedateformat1(dob!!.trim()))
            }
            val json = JSONObject()
            json.put("otpSmsId", otpid.toLong())
            json.put("otpVal", otp)

            val versionObj = JSONObject()
            versionObj.put("smsOtp", json)
            versionObj.put("mparCitizenDoc", docReq)
            versionObj.put("did", device_id)
            versionObj.put("mid", mobile_no)
            versionObj.put("tid", tid)


            return versionObj;
        }


        //new otp request -
        fun newotpVerifyRequest(
            otp: String,
            otpid: String,
            number: String,
            fcm_token: String,
            device_id: String,
            mpin: String
        ): JSONObject {
            val json2 = JSONObject()
            json2.put("deviceModel", Build.MODEL)
            json2.put("deviceOsType", "Android")
            json2.put("deviceOsVersion", Build.DEVICE)
            json2.put("deviceFcmToken", fcm_token)
            json2.put("deviceId", device_id)

            val json = JSONObject()
            json.put("otpSmsId", otpid.toLong())
            json.put("otpVal", otp)
            val json1 = JSONObject()
            json1.put("ctzMobile", number)
            json1.put("ctzMpin", mpin)
            val versionObj = JSONObject()
            versionObj.put("did", Build.MODEL)
            versionObj.put("mid", number)
            versionObj.put("smsOtp", json)
            versionObj.put("mparCitizenUser", json1)
            versionObj.put("mparCitizenDevice", json2)

            return versionObj;
        }

        fun mPinUpdateReq(otp: String, otpid: String): JSONObject {

            val json = JSONObject()
            json.put("otpSmsId", otpid.toLong())
            json.put("otpVal", otp)
            val versionObj = JSONObject()
            versionObj.put("smsOtp", json)

            return versionObj;
        }


        //deletaccount --

        fun detotpVerifyReq(
            otp: String,
            otpid: String,
            number: String,
            fcm_token: String,
            device_id: String,
            context: Context
        ): JSONObject {
            val json2 = JSONObject()
            var userSessionManager = UserSessionManager(context)
            json2.put("mid", number)
            json2.put("tid", userSessionManager.getCitizenToken())
            json2.put("did", device_id)

            val json = JSONObject()
            json.put("otpSmsId", otpid.toLong())
            json.put("otpVal", otp)
            val json1 = JSONObject()
            json1.put("ctzMobile", number)
            json1.put("ctzStatus", 2)
            json1.put("ctzRecordId", userSessionManager.getID())

            val versionObj = JSONObject()
            versionObj.put("smsOtp", json)
            versionObj.put("mparCitizenUser", json1)
            versionObj.put("mparCitizenDevice", json2)

            return versionObj;
        }

        fun otpVerifyRequestReg(
            otp: String, otpid: String, mobile_number: String,
            ctzDispName: String,
            ctzEmail: String,
            mpin: String,
            state: String, device_id: String, fcm_token: String
        ): JSONObject {

            val json1 = JSONObject()
            json1.put("deviceModel", Build.MODEL)
            json1.put("deviceOsType", "Android")
            json1.put("deviceOsVersion", Build.DEVICE)
            json1.put("deviceFcmToken", fcm_token)
            json1.put("deviceId", device_id)

            val json = JSONObject()
            json.put("otpSmsId", otpid.toLong())
            json.put("otpVal", otp)

            val versionObj = JSONObject()
            versionObj.put("mparCitizenDevice", json1)
            versionObj.put("smsOtp", json)
            versionObj.put(
                "mparCitizenUser",
                RequestForRegisterUser(mobile_number, ctzDispName, ctzEmail, mpin, state)
            )
            return versionObj;
        }

        fun getCitizenDetailsRequestParam(mobile_no: String, did: String): JSONObject {
            val json = JSONObject()
            json.put("ctzMobile", mobile_no)
            json.put("ctzMpinStatus", false)
            val versionObj = JSONObject()
            versionObj.put("mid", mobile_no)
            versionObj.put("did", did)
            versionObj.put("mparCitizenUser", json)

            Log.d("validateCtzUser", versionObj.toString())
            return versionObj;
        }

        fun getCitzDetailsForgot(mobile_no: String, id: String): JSONObject {
            val json = JSONObject()
            //  json.put("smsCtzId", id)
            json.put("smsEvent", CTZ_SIG)
            json.put("smsMobile", mobile_no)
            val versionObj = JSONObject()
            versionObj.put("smsAlert", json)
            return versionObj;
        }

        fun getCitzDetailsForgotN(mobile_no: String, event: String): JSONObject {
            val json = JSONObject()
            //   json.put("smsCtzId", id)
            json.put("smsEvent", event)
            json.put("smsMobile", mobile_no)
            val versionObj = JSONObject()
            versionObj.put("smsAlert", json)

            //Protect AI change
            versionObj.put("tid", Contstant.hashKey)
            Log.d("pro_getCitzDetailsForgotN", versionObj.toString())
            return versionObj;
        }

        //detils with user id --
        fun getCitizenDetailsReqId(id: String, did: String, mdid: String, tid: String): JSONObject {
            val json = JSONObject()
            json.put("ctzRecordId", id.toLong())
            val versionObj = JSONObject()
            versionObj.put("mparCitizenUser", json)
            versionObj.put("did", did)
            versionObj.put("mid", mdid)
            versionObj.put("tid", tid)

            return versionObj;
        }

        fun getRequestForGetState(): JSONObject {
            val json = JSONObject()
            json.put("status", "1")
            return json;
        }

        fun getReqForSignUp(): JSONObject {
            val json = JSONObject()
            //json.put("status","1")
            return json;
        }


        // Request for Register User  -->
        fun RequestForRegisterUser(
            mobile_number: String,
            ctzDispName: String,
            ctzEmail: String,
            mpin: String,
            state: String
        ): JSONObject {
            val json = JSONObject()
            json.put("ctzMobile", mobile_number)
            json.put("ctzDispName", ctzDispName)
            json.put("ctzEmail", ctzEmail)
            json.put("ctzMpin", mpin)
            if (DashUtils.is_Null(mpin) || mpin.length < 6) {
                json.put("ctzMpinStatus", false)
            } else {
                json.put("ctzMpinStatus", true)
            }
            json.put("ctzStateCd", state)
            return json;
        }


        fun isMobileValid(mobile_number: String): Boolean {
            var PATTERN: Pattern = Pattern.compile(REG)
            var isPhoneNumber: Boolean = PATTERN.matcher(mobile_number).find()
            return isPhoneNumber
        }


        fun getRequestParamSendOtpforLogin(mobile_number: String): JSONObject {
            val json = JSONObject()
            // json.put("smsCtzId", citizen_id)
            json.put("smsEvent", "CTZ_SIG")
            json.put("smsMobile", mobile_number)
            val versionObj = JSONObject()
            versionObj.put("smsAlert", json)
            return versionObj;
        }


        fun getAdReq(mobile_number: String, id: String): JSONObject {
            val json = JSONObject()
            json.put("smsCtzId", id)
            json.put("smsEvent", "CTZ_DEL")
            json.put("smsMobile", mobile_number)
            val versionObj = JSONObject()
            versionObj.put("smsAlert", json)
            return versionObj;
        }


        fun getReqChangeMpin(mobile_number: String, citizen_id: String): JSONObject {
            val json = JSONObject()
            json.put("smsCtzId", citizen_id)
            json.put("smsEvent", "CTZ_UDT")
            json.put("smsMobile", mobile_number)
            val versionObj = JSONObject()
            versionObj.put("smsAlert", json)
            return versionObj;
        }


        fun reqParamForValidRC(mobile_number: String, citizen_id: String): JSONObject {
            val json = JSONObject()
            json.put("smsCtzId", citizen_id)
            json.put("smsEvent", "CTZ_DOC")
            json.put("smsMobile", mobile_number)
            val versionObj = JSONObject()
            versionObj.put("smsAlert", json)
            return versionObj;
        }


        fun isValidString(str: String): Boolean {
            return EMAIL_ADDRESS_PATTERN.matcher(str).matches()
        }

        fun isValidName(str: String): Boolean {
            return USERNAME_PATTERN.matcher(str).matches()
        }


        public fun ValidationDiloge(context: Context, title: String) {
            val dialog = Dialog(context)
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
            dialog.setCancelable(false)
            dialog.setContentView(R.layout.mvvm_number_dialog)
            val body = dialog.findViewById(R.id.txt_dialog) as TextView
            body.text = title
            val yesBtn = dialog.findViewById(R.id.ok) as TextView
            yesBtn.setOnClickListener {
                dialog.dismiss()
            }
            dialog.show()

        }


        fun getResendOtpRequest(smsId: String): JSONObject {
            val json = JSONObject()
            json.put("smsId", smsId)

            val versionObj = JSONObject()
            versionObj.put("smsAlert", json)
            return versionObj;
        }


        fun getCitizenId(ctzId: String, did: String, mid: String, tid: String): JSONObject {
            val json = JSONObject()
            json.put("ctzId", ctzId.toLong())
            json.put("did", did)
            json.put("mid", mid)
            json.put("tid", tid)

            //Protect AI change
            json.put("cgid", Contstant.keySet)
            json.put("ctzNonce", Contstant.keyAfterLogin)
            Log.d("pro_getCitizenId", json.toString())
            return json;
        }

        fun getDeviceModle(
            ctzId: String,
            fcm_token: String,
            device_id: String,
            device_Modle: String,
            deviceOsType: String,
            deviceOsVersion: String, mobile_number: String
        ): JSONObject {
            val json1 = JSONObject()
            json1.put("deviceCtzId", ctzId.toLong())
            json1.put("deviceFcmToken", fcm_token)
            json1.put("deviceId", device_id)
            json1.put("deviceModel", device_Modle)
            json1.put("deviceOsType", "Android")
            json1.put("deviceOsVersion", deviceOsVersion)

            val json = JSONObject()
            json.put("mparCitizenDevice", json1)
            json.put("mid", mobile_number)


            //   Log.e("Request", json.toString())
            return json;
        }


        //Protect AI change
        fun userLogin(
            ctzRecordId: String,
            ctzMobileNo: String,
            ctzDeviceId: String,
            mpin: String,
            context: Context
        ): JSONObject {
            val json = JSONObject()
            try {
                var fcmSession: FcmTokenSession = FcmTokenSession(context)

                val mpinobj = JSONObject()
                mpinobj.put("ctzMpin", mpin)
                val obj = JSONObject()
                obj.put("ctzRecordId", ctzRecordId.toLong())
                obj.put("ctzMobile", ctzMobileNo)
                obj.put("ctzDeviceId", ctzDeviceId)
                obj.put("deviceModel", Build.MODEL)
                val objFcm = JSONObject()
                objFcm.put("deviceFcmToken", fcmSession.getDeviceToken())
                json.put("mparCitizenDevice", objFcm)
                json.put("citizenLogin", obj)
                json.put("mparCitizenUser", mpinobj)

                //Protect AI change
                json.put("sid", Contstant.hashKey)

                Log.d("pro_userlogin", json.toString())

                return json
            } catch (e: Exception) {
                return json
                e.printStackTrace()
            }

        }

        //Protect AI change
        fun userLoginToken(
            ctzRecordId: String,
            ctzMobileNo: String,
            ctzDeviceId: String,
            mpin: String,
            context: Context
        ): JSONObject {
            val json = JSONObject()
            try {
                var fcmSession: FcmTokenSession = FcmTokenSession(context)

                val mpinobj = JSONObject()
                mpinobj.put("ctzMpin", mpin)
                val obj = JSONObject()
                obj.put("ctzRecordId", ctzRecordId.toLong())
                obj.put("ctzMobile", ctzMobileNo)
                obj.put("ctzDeviceId", ctzDeviceId)
                obj.put("deviceModel", Build.MODEL)
                val objFcm = JSONObject()
                objFcm.put("deviceFcmToken", fcmSession.getDeviceToken())
                json.put("mparCitizenDevice", objFcm)
                json.put("citizenLogin", obj)
                json.put("mparCitizenUser", mpinobj)
                return json
            } catch (e: Exception) {
                return json
                e.printStackTrace()
            }

        }

        fun saveSarathiRec(
            sarlogAadhar4: String,
            sarlogApplCat: String,
            sarlogApplDate: String,
            sarlogApplNo: Long,
            sarlogCtzId: Int,
            sarlogDlDob: String,
            sarlogDlNumber: String,
            sarlog_eKYC: String,
            sarlog_eSign: String,
            sarlogGender: String,
            sarlogMobileNo: String,
            sarlogOrgDonor: Boolean,
            sarlogPurCd: String,
            sarlogRtoCd: String,
            sarlogStateCd: String

        ): JSONObject {
            val json = JSONObject()
            try {
                val current = sarlogDlDob
                val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
                val dob_formatted: String = current.format(formatter)

                val obj = JSONObject()

                obj.put("sarlogAadhar4", sarlogAadhar4)
                obj.put("sarlogApplCat", sarlogApplCat)
                obj.put("sarlogApplDate", getCurrenTime())
                obj.put("sarlogApplNo", sarlogApplNo)
                obj.put("sarlogCtzId", sarlogCtzId.toLong())
                obj.put("sarlogDlDob", dob_formatted)
                obj.put("sarlogDlNumber", sarlogDlNumber)
                obj.put("sarlog_eKYC", sarlog_eKYC)
                obj.put("sarlog_eSign", sarlog_eSign)
                obj.put("sarlogGender", "M")
                obj.put("sarlogMobileNo", sarlogMobileNo)
                obj.put("sarlogOrgDonor", sarlogOrgDonor)
                obj.put("sarlogPurCd", sarlogPurCd)
                obj.put("sarlogRtoCd", sarlogRtoCd)
                obj.put("sarlogStateCd", sarlogStateCd)
                obj.put("sarlogStatus", true)

                val sarathiLog = JSONObject()
                sarathiLog.put("sarathiLog", obj)
                return sarathiLog
            } catch (e: Exception) {
                return json
                Log.d("DlSaveLogError", e.localizedMessage)
            }
        }

        fun updateSarathiLog(
            sarlogApplDate: String,
            sarlogApplNo: Long,
            sarlogCtzId: Int,
            sarlogDlDob: String,
            sarlogDlNumber: String,
//                sarlogFeeDate: String,
            sarlogRtoCd: String,

            ): JSONObject {
            val json = JSONObject()
            try {

                val current = sarlogDlDob
                val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
                val dob_formatted: String = current.format(formatter)

                val obj = JSONObject()

                obj.put("sarlogApplDate", getCurrenTime())
                obj.put("sarlogApplNo", sarlogApplNo)
                obj.put("sarlogCtzId", sarlogCtzId.toLong())
                obj.put("sarlogDlDob", dob_formatted)
                obj.put("sarlogDlNumber", sarlogDlNumber)
//                obj.put("sarlogFeeDate", sarlogFeeDate)
                obj.put("sarlogRtoCd", sarlogRtoCd)

                val sarathiLog = JSONObject()
                sarathiLog.put("sarathiLog", obj)
                //  Log.d("DlUpdateReq", sarathiLog.toString())
                return sarathiLog

            } catch (e: Exception) {
                return json
                e.printStackTrace()
            }
        }

        fun updateSarathiFeeLog(
            sarlogApplDate: String,
            sarlogApplNo: Long,
            sarlogCtzId: Int,
            sarlogDlDob: String,
            sarlogDlNumber: String,
            sarlogFeeDate: String,
            sarlogRtoCd: String,

            ): JSONObject {
            val json = JSONObject()
            try {

                val current = sarlogDlDob
                val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
                val dob_formatted: String = current.format(formatter)

                val obj = JSONObject()

                obj.put("sarlogApplDate", getCurrenTime())
                obj.put("sarlogApplNo", sarlogApplNo)
                obj.put("sarlogCtzId", sarlogCtzId.toLong())
                obj.put("sarlogDlDob", dob_formatted)
                obj.put("sarlogDlNumber", sarlogDlNumber)
                obj.put("sarlogFeeDate", getCurrenTime())
                obj.put("sarlogRtoCd", sarlogRtoCd)

                val sarathiLog = JSONObject()
                sarathiLog.put("sarathiLog", obj)

                return sarathiLog

            } catch (e: Exception) {
                return json
                e.printStackTrace()
            }
        }

        fun vLogsRequestParam(afterpayment: AfterPaymentResponse, update: Int): JSONObject {
            val json = JSONObject()
            try {
                val obj = JSONObject()
                if (update == 2) {
                    obj.put("vahlogApplNo", afterpayment.appl_no)
                    obj.put("vahlogRcNumber", afterpayment.regn_no)
                    obj.put("setVahlogPhotoUplDate", afterpayment.rcpt_dt)
                    obj.put("setVahlogDocUplDate", afterpayment.rcpt_dt)

                } else {

                    /*obj.put("vahlogApplNo", afterpayment.appl_no)
                    obj.put("vahlogFeeDate", afterpayment.rcpt_dt)
                    obj.put("vahlogRcNumber", afterpayment.regn_no)
                    obj.put("vahlogReptDate", afterpayment.rcpt_dt)
                    obj.put("vahlogFeeAmt", 300.1)
                    obj.put("vahlogReptNo", afterpayment.rcpt_NO)
                    obj.put("vahlogRtoCd", afterpayment.regn_no?.substring(0,4))
                    obj.put("VahlogPhotoUplDate", afterpayment.rcpt_dt)
                    obj.put("VahlogDocUplDate", afterpayment.rcpt_dt)*/

                    obj.put("vahlogApplNo", afterpayment.appl_no)
                    obj.put("vahlogFeeDate", changeTimeStampToDate(afterpayment.rcpt_dt!!))
                    obj.put("vahlogRcNumber", afterpayment.regn_no)
                    obj.put("vahlogReptDate", changeTimeStampToDate(afterpayment.rcpt_dt))
                    obj.put("vahlogFeeAmt", afterpayment.rcpt_amt)
                    obj.put("vahlogReptNo", afterpayment.rcpt_NO)
                    obj.put("vahlogRtoCd", afterpayment.regn_no?.substring(0, 4))
                    // obj.put("VahlogPhotoUplDate", getCurrenTime())
                    // obj.put("VahlogDocUplDate", getCurrenTime())

                }
                json.put("vahanLog", obj)
                return json

            } catch (e: Exception) {
                return json
                e.printStackTrace()
            }

        }


        fun vLogsTaxRequestParam(afterpayment: Afterpayment, update: Int): JSONObject {
            val json = JSONObject()
            try {
                val obj = JSONObject()
                if (update == 2) {
                    obj.put("vahlogApplNo", afterpayment.trans_NO)
                    obj.put("vahlogRcNumber", afterpayment.regn_NO)
                    obj.put("setVahlogPhotoUplDate", afterpayment.rcpt_DT)
                    obj.put("setVahlogDocUplDate", afterpayment.rcpt_DT)

                } else {


                    obj.put("vahlogApplNo", afterpayment.trans_NO)
                    obj.put("vahlogFeeDate", changeTimeStampToDate(afterpayment.rcpt_DT!!))
                    obj.put("vahlogRcNumber", afterpayment.regn_NO)
                    obj.put("vahlogReptDate", changeTimeStampToDate(afterpayment.rcpt_DT))
                    obj.put("vahlogFeeAmt", afterpayment.rcpt_amt)
                    obj.put("vahlogReptNo", afterpayment.rcpt_NO)
                    obj.put("vahlogRtoCd", afterpayment.regn_NO?.substring(0, 4))
                    // obj.put("VahlogPhotoUplDate", getCurrenTime())
                    // obj.put("VahlogDocUplDate", getCurrenTime())

                }
                json.put("vahanLog", obj)
                return json

            } catch (e: Exception) {
                return json
                e.printStackTrace()
            }
        }


        fun vLogsRequestParamDocRequest(afterpayment: DocUpdateLogs): JSONObject {
            val json = JSONObject()
            try {
                val obj = JSONObject()
                obj.put("vahlogFeeDate", changeTimeStampToDate(afterpayment.vahlogReptDate))
                obj.put("vahlogReptDate", changeTimeStampToDate(afterpayment.vahlogReptDate))
                obj.put("vahlogFeeAmt", afterpayment.vahlogFeeAmt.toDouble())
                obj.put("vahlogReptNo", afterpayment.vahlogReptNo)
                obj.put("vahlogRtoCd", afterpayment.vahlogRcNumber?.substring(0, 4))
                obj.put("vahlogApplNo", afterpayment.vahlogApplNo)
                obj.put("vahlogRcNumber", afterpayment.vahlogRcNumber)
                obj.put("VahlogPhotoUplDate", afterpayment.setVahlogPhotoUplDate)
                obj.put("VahlogDocUplDate", afterpayment.setVahlogDocUplDate)

                json.put("vahanLog", obj)
                return json

            } catch (e: Exception) {
                return json
                e.printStackTrace()
            }

        }


        fun save_LogsRequestParam(
            ctzRecordId: String,
            ctzMobileNo: String,
            rc_details: NrvDetails,
            isEKYC: String,
            appl_no: String,
            purCode: String,
            rtocode: String
        ): JSONObject {
            val json = JSONObject()
            try {
                val obj = JSONObject()
                if (isEKYC.equals("Y", true)) {
                    obj.put("vahlogAadhar4", "")
                } else {
                    obj.put("vahlogAadhar4", "0000")
                }
                obj.put("vahlogApplDate", getCurrenTime())
                obj.put("vahlogApplNo", appl_no)
                obj.put(
                    "vahlogChassis5",
                    rc_details.rc_chasi_no?.substring(rc_details.rc_chasi_no?.length!!.minus(5))
                )
                obj.put("vahlogCtzId", ctzRecordId.toLong())
                obj.put("vahlog_eKYC", isEKYC)
                obj.put(
                    "vahlogEngine5",
                    rc_details.rc_eng_no?.substring(rc_details.rc_eng_no?.length!!.minus(5))
                )
                obj.put("vahlog_eSign", "N")
                obj.put("vahlogMobileNo", ctzMobileNo)
                obj.put("vahlogPurCd", purCode)
                obj.put("vahlogRcNumber", rc_details.rc_regn_no)
                obj.put("vahlogReptNo", "NA")
                obj.put("vahlogRtoCd", rtocode)
                obj.put("vahlogStateCd", rc_details.state_cd)
                obj.put("vahlogVhClass", rc_details.rc_vh_class_desc)
                obj.put("vahlogStatus", true)
                json.put("vahanLog", obj)

                return json

            } catch (e: Exception) {
                return json
                e.printStackTrace()
            }

        }

        fun monotringRequest(
            apiProvider: String,
            apiName: String,
            apiStatusCode: String,
            apiReason: String,
            osType: String
        ): JSONObject {
            val json = JSONObject()
            try {
                val obj = JSONObject()
                obj.put("servapilogApiProvider", apiProvider)
                obj.put("servapilogApiName", apiName)
                obj.put("servapilogCode", apiStatusCode)

                //    obj.put("servapilogCode", "404")

                obj.put("servapilogReason", apiReason)
                obj.put("servapilogDeviceOsType", osType)
                json.put("serviceLog", obj)
                return json
            } catch (e: Exception) {
                return json
                e.printStackTrace()
            }

        }

        fun eKycRequestSarathi(ekyc: eKycRequest): String {
            var gson = Gson()
            var req: String = gson.toJson(ekyc)
            return req
        }

        // for vahan step door-- >
        fun getStepDoor(mobileNumber: String): JSONObject {
            val json = JSONObject()
            try {
                json.put("userName", mobileNumber)
                return json
            } catch (e: Exception) {
                return json
                e.printStackTrace()
            }

        }

        fun infoRequest(isActive: Boolean): JSONObject {
            val json = JSONObject()
            json.put("isActive", isActive)

            Log.d("getPopupMessage_req", json.toString())
            return json;
        }

    }
}