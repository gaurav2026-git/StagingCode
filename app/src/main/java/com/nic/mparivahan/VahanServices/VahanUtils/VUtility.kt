package com.nic.mparivahan.VahanServices.VahanUtils

import android.app.Activity
import android.app.Dialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.util.Log
import android.view.Window
import android.widget.TextView
import androidx.annotation.Keep
import com.google.gson.Gson
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVSaveToDraftModel.AOVSaveToDraftRequest
import com.nic.mparivahan.VahanServices.DMS.DmsModle.DmsUpdateRequest
import com.nic.mparivahan.VahanServices.DMS.DmsModle.DmsUploadReq
import com.nic.mparivahan.VahanServices.DRcModle.duprcDtoRequestModle
import com.nic.mparivahan.VahanServices.DuplicateFitness.DupFitnessModle.DuplicateFitessDraft
import com.nic.mparivahan.VahanServices.DuplicateFitness.DuplicatePermitModel.DuplicatePermitRe
import com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.FeeModle
import com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.PurCdsForFee
import com.nic.mparivahan.VahanServices.HPTModel.HTPModel.HPTRequestParamModle
import com.nic.mparivahan.VahanServices.MiscellaneousFeePayment.MFPModel.MFPRequestModel
import com.nic.mparivahan.VahanServices.RenewalOfNpAuthorizationPermit.RenewalOfPermitSaveToDraftModel.RenewalOfPermitSavetoDraftRequest
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.NocDraftRequestParam
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanMultiService.Model.MultiSelectRequest
import com.nic.mparivahan.VahanServices.VahanPaymentModel.BeforePaymentRequest
import com.nic.mparivahan.VahanServices.VahanPaymentModel.BeforePaymentRequestfinal
import org.json.JSONObject
import java.util.regex.Pattern


@Keep
class VUtility {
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

        //for otp verfy request -->
        fun otpVerifyRequest(otp: String, otpid: String): JSONObject {
            val json = JSONObject()
            json.put("otpSmsId", otpid.toInt())
            json.put("otpVal", otp)

            val versionObj = JSONObject()
            versionObj.put("smsOtp", json)
            return versionObj
        }


        fun jsonRequestForBeforPayment(param: BeforePaymentRequest): String {
            val gson = Gson()
            val requestParam: String = gson.toJson(param)
            Log.d("Before Payment Req", requestParam)
            return requestParam
        }


        fun isMobileValid(mobile_number: String): Boolean {
            val PATTERN: Pattern = Pattern.compile(REG)
            val isPhoneNumber: Boolean = PATTERN.matcher(mobile_number).find()
            return isPhoneNumber
        }


        fun getRequestParamSendOtpforotpVerification(
            mobile_number: String,
            citizen_id: String
        ): JSONObject {
            val json = JSONObject()
            json.put("smsCtzId", citizen_id.toLong())
            json.put("smsEvent", "VHC_VRF")
            json.put("smsMobile", mobile_number)

            val versionObj = JSONObject()
            versionObj.put("smsAlert", json)
            return versionObj
        }


        fun isValidString(str: String): Boolean {
            return EMAIL_ADDRESS_PATTERN.matcher(str).matches()
        }

        fun convertToJson(param: MultiSelectRequest): String {
            val gson = Gson()
            val requestParam: String = gson.toJson(param)
            return requestParam
        }


        fun ValidationDiloge(context: Context, title: String) {
            val dialog = Dialog(context)
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
            dialog.setCancelable(false)
            dialog.setContentView(R.layout.mvvm_number_dialog)
            val body: TextView = dialog.findViewById(R.id.txt_dialog)
            body.text = title
            val yesBtn: TextView = dialog.findViewById(R.id.ok)
            yesBtn.setOnClickListener {
                dialog.dismiss()
            }
            dialog.show()

        }

        fun getdmsrequest(
            appNo: String,
            purposeCode: String,
            state: String,
            vhClassType: Int,
            regn: Int,
            rcdetails: NrvDetails
        ): JSONObject {
            val json = JSONObject()
            json.put("appNo", appNo)
            json.put("purposeCode", purposeCode)
            json.put("state", state)
            json.put("vhClassType", vhClassType)

            if (purposeCode.equals(VContant.DUPLICATE_RC_PURPOSE_CODE, true)) {
                if (regn > 0) {
                    json.put("serviceRgn", regn)
                }
            }
            if (VContant.checkPermit(purposeCode)) {
                json.put("permit", rcdetails.pmt_type_code.toString())
                if (vhClassType == 1) {
                    json.put("transType", "P")
                } else {
                    json.put("transType", "G")
                }
                if (state == "DL") {
                    json.put("permitCat", rcdetails.pmt_catg_code.toString())

                }
            }
            Log.d("DMS Req", json.toString())
            return json
        }


        fun getResendOtpRequest(smsId: String): JSONObject {
            val json = JSONObject()
            json.put("smsId", smsId)

            val versionObj = JSONObject()
            versionObj.put("smsAlert", json)
            return versionObj
        }


        fun requestParamForHPT(hpt_request: HPTRequestParamModle): String {

            val gson = Gson()
            val requestParam = gson.toJson(hpt_request)
            Log.d("HPT DRAFT", requestParam)
            return requestParam
        }


        fun requestParamforDulicateRc(hpt_request: duprcDtoRequestModle): String {
            val gson = Gson()
            val requestParam = gson.toJson(hpt_request)
            Log.d("Duplicate Rc Req", requestParam)
            return requestParam
        }


        fun exitAppPopUp(context: Context, message: String?) {
            val d = Dialog(context)
            d.setContentView(R.layout.exit_app_diloge)
            d.setCanceledOnTouchOutside(false)
            d.setCancelable(false)
            d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

            val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
            val ok_button: TextView = d.findViewById(R.id.pop_up_close)
            val cancle: TextView = d.findViewById(R.id.cancle)
            val tv_title: TextView = d.findViewById(R.id.tv_title)

            val langSession = LanguageKeySession(context)
            tv_title.text =
                langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
            ok_button.text = langSession.getPrefsData(
                LanguageConstants.BTN_OK,
                context.getString(R.string.ok_txt)
            )
            cancle.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_CANCEL,
                context.getString(R.string.cancel)
            )
            txt_dialog.text = message

            ok_button.setOnClickListener {
                d.dismiss()
                (context as Activity).finish()
            }

            cancle.setOnClickListener {
                d.dismiss()
            }
            d.show()
        }


        fun exitAppPopUpForPayment(context: Context, message: String?) {
            val d = Dialog(context)
            d.setContentView(R.layout.exit_app_diloge)
            d.setCanceledOnTouchOutside(false)
            d.setCancelable(false)
            d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

            val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
            val ok_button: TextView = d.findViewById(R.id.pop_up_close)
            val cancle: TextView = d.findViewById(R.id.cancle)
            val tv_title: TextView = d.findViewById(R.id.tv_title)

            val langSession = LanguageKeySession(context)
            tv_title.text =
                langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
            ok_button.text = langSession.getPrefsData(
                LanguageConstants.BTN_OK,
                context.getString(R.string.ok_txt)
            )
            cancle.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_CANCEL,
                context.getString(R.string.cancel)
            )
            txt_dialog.text = message

            ok_button.setOnClickListener {
                d.dismiss()
                (context as Activity).finish()

            }

            cancle.setOnClickListener {
                d.dismiss()
            }
            d.show()
        }


        fun requestParamForNocDraft(noc_draft: NocDraftRequestParam): String {
            val gson = Gson()
            val requestParam = gson.toJson(noc_draft)
            return requestParam
        }

        fun requestParamForfinalSubmit(final_request: BeforePaymentRequestfinal): String {
            val gson = Gson()
            val requestParam = gson.toJson(final_request)
            Log.d("Final Submit", requestParam.toString())
            return requestParam
        }

        fun dmsUploadRequest(upload_req: DmsUploadReq): String {
            val gson = Gson()
            val requestParam = gson.toJson(upload_req)
            Log.d("Upload DMs", requestParam.toString())
            return requestParam
        }

        fun dmsUpdateDocRequest(dmsupdate: DmsUpdateRequest): String {
            val gson = Gson()
            val requestParam = gson.toJson(dmsupdate)
            Log.d("Update DMs", requestParam.toString())
            return requestParam
        }


        fun viewUplDocReq(bucketName: String, fileName: String, appNo: String): JSONObject {
            val json = JSONObject()
            json.put("bucketName", bucketName)
            json.put("fileName", fileName)
            json.put("appNo", appNo)
            return json
        }


        fun getdistrictlistbyStateCode(stateCode: String): JSONObject {
            val json = JSONObject()
            json.put("stateCode", stateCode)
            return json
        }

        fun ownerInfo(
            regn_no: String,
            state_cd: String,
            chassi_no: String,
            officecode: String,
            purCd: String
        ): JSONObject {
            val json = JSONObject()
            json.put("regnNo", regn_no)
            json.put("stateCode", state_cd)
            json.put("chassisNo", chassi_no)
            json.put("officeCode", officecode)
            json.put("purCd", purCd)
            Log.d("Mobile No Req", json.toString())
            return json
        }


        fun allowedServices(regNo: String): JSONObject {
            val json = JSONObject()
            json.put("regNo", regNo)
            return json
        }

        fun getdupreason(param: String): JSONObject {
            val json = JSONObject()
            json.put("param", param)
            return json
        }

        fun checkSlot(applNo: String): JSONObject {
            val json = JSONObject()
            json.put("applNo", applNo)
            return json
        }

        fun stReq(statecode: String): JSONObject {
            val json = JSONObject()
            json.put("stateCode", statecode)
            return json
        }

        fun checkSucessfulPayment(applNo: String, purCd: String): JSONObject {
            val json = JSONObject()
            json.put("applNo", applNo)
            json.put("purCd", purCd)
            return json
        }

        fun counterbyservices(stateCode: String, offCd: String, purCd: String): JSONObject {
            val json = JSONObject()

            json.put("stateCode", stateCode)
            json.put("offCd", offCd)
            json.put("purCd", purCd)
            return json
        }

        fun getStates(): JSONObject {
            val json = JSONObject()
            return json
        }

        fun getParamDFC(dfc: DuplicateFitessDraft): String {

            val gson = Gson()
            return gson.toJson(dfc)
        }


        fun gethtptype(): JSONObject {
            val json = JSONObject()
            return json
        }


        fun getNoc(): JSONObject {
            val json = JSONObject()
            return json
        }

        fun validateRcNumberChassi(
            regn_no: String,
            chasi_no: String,
            state_cd: String,
            pur_cd: String, offCd: String
        ): JSONObject {
            val json = JSONObject()
            json.put("chasiNo", chasi_no)
            json.put("purCd", pur_cd.toInt())
            json.put("regnNo", regn_no)
            json.put("stateCd", state_cd)
            json.put("userId", "NGMP")
            json.put("offCd", offCd)
            Log.d("RTO Check Req", json.toString())
            return json
        }

        fun getAfterPayment(
            encstring: String
        ): JSONObject {
            val json = JSONObject()
            json.put("encstring", encstring)
            Log.d("After Payment Req", json.toString())
            return json
        }

        fun fillvmauthent(
            stateCode: String
        ): JSONObject {
            val json = JSONObject()
            json.put("stateCode", stateCode)
            return json
        }

        fun gethptdet(
            regnNo: String
        ): JSONObject {
            val json = JSONObject()
            json.put("regNo", regnNo)
            return json
        }

        fun getNewHptdet(
            regnNo: String
        ): JSONObject {
            val json = JSONObject()
            json.put("regnNo", regnNo)
            return json
        }

        fun getdet(
            regNo: String,
            chasiNo: String,
            engineNo: String,
            regnDate: String,
            regnUpto: String

        ): JSONObject {
            val json = JSONObject()

            json.put("regnNo", regNo)
            json.put("engineNo", engineNo)
            json.put("fitnessValidUpToDate", regnUpto)
            json.put("registrationDate", regnDate)
            json.put("chassisNo", chasiNo)
            Log.d("Update Mobile No", json.toString())
            return json
        }

        fun feeParam(
            regn_no: String,
            state_cd: String,
            pur_cd: String
        ): JSONObject {

            val json = JSONObject()
            json.put("regNo", regn_no)
            json.put("stateCode", state_cd)
            json.put("purCd", pur_cd)
            Log.d("Fee Details Req", json.toString())
            return json
        }

        fun detaildisposeapp(
            regNo: String,
            applNo: String,
            chasiNo: String
        ): JSONObject {
            val json = JSONObject()
            json.put("regNo", regNo)
            json.put("applNo", applNo)
            json.put("chasiNo", chasiNo)
            Log.d("Dispose", json.toString())
            return json
        }

        fun disposeApplication(
            regNo: String,
            applNo: String,
            otp: String
        ): JSONObject {
            val json = JSONObject()
            json.put("regNo", regNo)
            json.put("applNo", applNo)
            json.put("otp", otp)
            Log.d("Dispose App Req", json.toString())
            return json
        }

        fun getPendingDetailsTransNo(
            transaction_no: String
        ): JSONObject {
            val json = JSONObject()
            json.put("transactionNo", transaction_no)
            return json
        }

        fun getPendingDetailsRegNo(
            regNo: String,
            chasiNo: String
        ): JSONObject {
            val json = JSONObject()
            json.put("regNo", regNo)
            json.put("chasiNo", chasiNo)
            return json
        }


        fun getStateCode(
            regnNo: String
        ): JSONObject {
            val json = JSONObject()
            json.put("regNo", regnNo)
            Log.d("State Cd", json.toString())
            return json
        }


        fun getRcRes(
            regnNo: String,
            state_code: String,
            user_id: String,
            device_id: String,
            mobile_no: String,
            tid: String,
            chasisNo: String,
            pcode: String
        ): JSONObject {
            val json = JSONObject()
            json.put("regn_no", regnNo)
            json.put("state_cd", state_code)
            json.put("did", device_id)
            json.put("mid", mobile_no)
            json.put("tid", tid)
            json.put("recordId", user_id.toLong())
            json.put("chassisNo", chasisNo)
            json.put("pur_cd", pcode)
            Log.d("Application Status Rc", json.toString())
            return json
        }


        fun getRcResNew(
            regnNo: String,
            state_code: String,
            user_id: String,
            device_id: String,
            mobile_no: String,
            tid: String,
            chasisNo: String,
            pcode: String
        ): JSONObject {
            val json = JSONObject()
            json.put("regn_no", regnNo)
            json.put("state_cd", state_code)
            json.put("did", device_id)
            json.put("mid", mobile_no)
            json.put("tid", tid)
            json.put("recordId", user_id.toLong())
            json.put("chassisNo", chasisNo)
            json.put("pur_cd", pcode)
            Log.d("V1Owner", json.toString())
            return json
        }


        fun getAppliResp(
            regnNo: String
        ): JSONObject {
            val json = JSONObject()
            json.put("applNo", regnNo)
            return json
        }

        fun requestPreFillForms(
            regNo: String,
            stateCd: String,
            offCd: String,
            transNo: String
        ): JSONObject {
            val json = JSONObject()

            json.put("regNo", regNo)
            json.put("stateCode", stateCd)
            json.put("offCd", offCd)
            json.put("transNo", transNo)
            return json
        }


        fun taxBreakUpReq(
            purCd: String,
            transactionId: String,
            offCd: String,
            stateCd: String,
            regNo: String
        ): JSONObject {
            val json = JSONObject()
            json.put("regNo", regNo)
            json.put("transId", transactionId)
            json.put("stateCode", stateCd)
            json.put("offCd", offCd)
            json.put("purCd", purCd)

            Log.d("Tax BreakUp", json.toString())
            return json
        }


        fun getCheckPost(
            applNo: String, stateCode: String
        ): JSONObject {
            val json = JSONObject()
            json.put("applNo", applNo)
            json.put("stateCode", stateCode)

            return json
        }

        fun getdupListReq(
            regn: String, stateCode: String
        ): JSONObject {
            val json = JSONObject()
            json.put("regNo", regn)
            json.put("stateCode", stateCode)
            return json
        }

        fun getGoodsType(
            natuteofGoods: String, stateCode: String
        ): JSONObject {
            val json = JSONObject()
            json.put("natuteofGoods", natuteofGoods)
            json.put("stateCode", stateCode)
            return json
        }


        fun getTemReq(
            regn: String, stateCode: String, offCd: String
        ): JSONObject {
            val json = JSONObject()
            json.put("regNo", regn)
            json.put("stateCode", stateCode)
            json.put("offCd", offCd)
            return json
        }


        fun getCallValidity(
            stateCode: String, validFrom: String, periodMode: String, period: String
        ): JSONObject {
            val json = JSONObject()
            json.put("stateCode", stateCode)
            json.put("validFrom", validFrom)
            json.put("periodMode", periodMode)
            json.put("period", period)
            return json
        }


        fun getParamDP(dp: DuplicatePermitRe): String {

            val gson = Gson()
            return gson.toJson(dp)
        }

        fun chekPostStat(rcptno: String): JSONObject {
            val json = JSONObject()
            json.put("rcptNo", rcptno)

            return json
        }

        fun chekPostStatVehicle(stateCd: String, regnNo: String): JSONObject {
            val json = JSONObject()
            json.put("stateCd", stateCd)
            json.put("regnNo", regnNo)

            return json

        }

        fun FancyFeesRec(recptNumber: String, stateCode: String): JSONObject {
            val json = JSONObject()
            json.put("recptNumber", recptNumber)
            json.put("stateCode", stateCode)
            return json
        }

        fun getPermitRenewal(dfc: RenewalOfPermitSavetoDraftRequest): String {

            val gson = Gson()
            return gson.toJson(dfc)
        }

        fun getFeesPermitJson(
            applNo: String,
            chasiNo: String,
            regnNo: String,
            purCdsForFee: ArrayList<PurCdsForFee>
        ): String {

            val gson = Gson()

            val request = FeeModle(
                applNo,
                chasiNo,
                regnNo,
                purCdsForFee
            )

            Log.e("Permit Fee Req", gson.toJson(request))

            return gson.toJson(request)
        }

        fun puccCertficate(regNo: String, chasisNo: String): JSONObject {
            val json = JSONObject()
            json.put("regNo", regNo)
            json.put("chasisNo", chasisNo)
            return json
        }

        fun validRcDetails(list: ArrayList<String>, value: String): Boolean {
            return list.contains(value)
        }

        fun getMFPJson(dfc: MFPRequestModel): String {

            val gson = Gson()
            return gson.toJson(dfc)
        }

        fun getAOVJson(dfc: AOVSaveToDraftRequest): String {

            val gson = Gson()
            return gson.toJson(dfc)
        }

        fun getNpPermitViewModle(regNo: String, stateCode: String, offCd: String): String {
            val json = JSONObject()
            json.put("regNo", regNo)
            json.put("stateCode", stateCode)
            json.put("offCd", offCd)
            Log.e("Home Permit Req", json.toString())
            return json.toString()
        }

        fun getRpRequest(regNo: String, stateCode: String, offCd: String): String {
            val json = JSONObject()
            json.put("regNo", regNo)
            json.put("stateCode", stateCode)
            json.put("offCd", offCd)

            return json.toString()
        }

        fun getTaxModeParam(
            stateCode: String,
            regNo: String,
            taxMode: String,
            purCd: String,
            noofperm: String
        ): String {
            val json = JSONObject()
            json.put("stateCode", stateCode)
            json.put("regNo", regNo)
            json.put("taxMode", taxMode)
            json.put("purCd", purCd)
            json.put("noofperm", noofperm)
            Log.d("Tax Mode Req", json.toString())
            return json.toString()
        }

        fun ReqtaxPurCdDesc(stateCode: String, regNo: String, chasiNo: String): String {
            val json = JSONObject()
            json.put("stateCode", stateCode)
            json.put("regNo", regNo)
            json.put("chasiNo", chasiNo)
            return json.toString()
        }

        fun getTaxPrintRequest(
            stateCode: String,
            offCd: String,
            transNo: String,
            regNo: String,
            purCd: String
        ): String {
            val json = JSONObject()
            json.put("stateCode", stateCode)
            json.put("offCd", offCd)
            json.put("transNo", transNo)
            json.put("regNo", regNo)
            json.put("purCd", purCd)
            return json.toString()
        }


        fun getESignParam(
            stateCode: String,
            purDesc: String,
            permitType: String,
            transType: String,
            permitCat: String,
            regNo: String,
            offCd: String,
            purposeReasonCode: String,
            applNo: String,
            purpose: String

        ): JSONObject {
            val json = JSONObject()
            json.put("stateCode", stateCode)
            json.put("purDesc", purDesc)
            json.put("permitType", permitType)
            json.put("transType", transType)
            json.put("permitCat", permitCat)
            json.put("signType", "NA")
            json.put("regNo", regNo)
            json.put("offCd", offCd)
            json.put("purposeReasonCode", purposeReasonCode)
            json.put("applNo", applNo)
            json.put("purpose", purpose)
            Log.d("E Sign Req", json.toString())
            return json
        }


        fun getTranCode(vhClassType: Int): String {
            if (vhClassType == 1) {
                return "P"
            } else {
                return "G"
            }
        }


        fun checkPermitCode(pmt_catg_code: String): String {
            if (DashUtils.is_Null(pmt_catg_code)) {
                return "0"
            } else {
                return pmt_catg_code
            }
        }

        fun checkPermitTypeCode(pmt_type_code: String): String {
            if (DashUtils.is_Null(pmt_type_code)) {
                return "0"
            } else {
                return pmt_type_code
            }
        }

        fun getRcDetailsForAlter(
            regNo: String,
            offCd: String,
            purCd: String,
            stateCd: String
        ): String {
            val json = JSONObject()
            json.put("regNo", regNo)
            json.put("offCd", offCd)
            json.put("purCd", purCd)
            json.put("stateCode", stateCd)
            Log.v("Alter Rc Req", json.toString())
            return json.toString()
        }

        fun dfcCertificateDownload(appNo: String): JSONObject {
            val json = JSONObject()
            json.put("appNo", appNo)
            return json
        }

        // Request for Aadhaar/Mobil validate
        fun aadhaarReq(statecode: String, purposeCode: String, offCd: String): JSONObject {
            val json = JSONObject()
            json.put("OffCode", offCd.toInt())
            json.put("purCode", purposeCode.toInt())
            json.put("stateCd", statecode)
            Log.d("Auth Mode Req", json.toString())
            return json
        }

        //Request for Permit coustmization Param-->
        fun stReqPermitCoust(statecode: String, regno: String, purCd: String): JSONObject {
            val json = JSONObject()
            json.put("purcd", purCd)
            json.put("regno", regno)
            json.put("stateCd", statecode)
            return json
        }

        //Request for taluka
        fun reqForTaluka(purCd: String, regno: String, statecode: String): JSONObject {
            val json = JSONObject()
            json.put("purCd", purCd)
            json.put("regNo", regno)
            json.put("stateCd", statecode)
            Log.d("Taluka", json.toString())
            return json
        }


    }
}