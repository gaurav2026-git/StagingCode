package com.nic.mparivahan.VahanServices.HPA

import android.app.Dialog
import android.content.Context
import android.view.Window
import android.widget.TextView
import com.google.gson.Gson
import com.nic.mparivahan.R
import com.nic.mparivahan.VahanServices.VahanPaymentModel.PaymentRequestModle
import org.json.JSONObject
import java.util.regex.Pattern

class HpaUtils
{
    companion object
    {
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


        fun getRequestParamSendOtp(mobile_number: String): JSONObject
        {
            val json = JSONObject()
           // json.put("smsCtzId", "1")
            json.put("smsEvent", "CTZ_REG")
            json.put("smsMobile", mobile_number)

            val versionObj = JSONObject()
            versionObj.put("smsAlert", json)
            return  versionObj;
        }

        //for otp verfy request -->
        fun otpVerifyRequest(otp: String,otpid:String): JSONObject
        {
            val json = JSONObject()
            json.put("otpSmsId", otpid.toInt())
            json.put("otpVal", otp)

            val versionObj = JSONObject()
            versionObj.put("smsOtp", json)
            return  versionObj;
        }

        fun getCitizenDetailsRequestParam(mobile_no:String): JSONObject
        {
            val json = JSONObject()
            json.put("ctzRecordId", "")
            json.put("ctzMobile", mobile_no)

            val versionObj = JSONObject()
            versionObj.put("mparCitizenUser", json)
            return  versionObj;
        }

        fun getRequestForGetState(): JSONObject
        {
            val json = JSONObject()

            return  json;
        }


        fun jsonRequestForBeforPayment(param: PaymentRequestModle): String
        {
            val gson = Gson()
            val requestParam: String = gson.toJson(param)
            return  requestParam
        }




        // Request for Register User  -->
        fun RequestForRegisterUser(mobile_number: String,ctzDispName:String,ctzEmail:String,mpin:String,state:String): JSONObject
        {
            val json = JSONObject()
            json.put("ctzMobile", mobile_number)
            json.put("ctzDispName", ctzDispName)
            json.put("ctzEmail", ctzEmail)

            if(mpin.isNullOrEmpty() ||mpin.length<6)
            {
                json.put("mPinStatus", false)

            }
            else
            {
                json.put("mPinStatus", true)
            }
            json.put("ctz_image", "")
            json.put("ctzStatus", 1)
            json.put("ctzStateCd", state)
            val versionObj = JSONObject()
            versionObj.put("mparCitizenUser", json)
            return  versionObj;
        }


        fun isMobileValid(mobile_number : String):Boolean
        {
            var PATTERN: Pattern = Pattern.compile(REG)
            var isPhoneNumber : Boolean = PATTERN.matcher(mobile_number).find()
            return isPhoneNumber
        }



        fun getRequestParamSendOtpforotpVerification(mobile_number: String,citizen_id:String): JSONObject
        {
            val json = JSONObject()
            json.put("smsCtzId", citizen_id.toLong())
            json.put("smsEvent", "VHC_VRF")
            json.put("smsMobile", mobile_number)

            val versionObj = JSONObject()
            versionObj.put("smsAlert", json)
            return  versionObj;
        }



        fun isValidString(str: String): Boolean{
            return EMAIL_ADDRESS_PATTERN.matcher(str).matches()
        }


        public fun ValidationDiloge(context:Context, title: String)
        {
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



        fun getResendOtpRequest(smsId:String): JSONObject
        {
            val json = JSONObject()
            json.put("smsId", smsId)

            val versionObj = JSONObject()
            versionObj.put("smsAlert", json)
            return  versionObj;
        }


        fun getCitizenId(ctzId:String): JSONObject
        {
            val json = JSONObject()
            json.put("ctzId", ctzId)

            return  json;
        }

        fun getRequestParamForRc(mString: String): JSONObject {
            val json = JSONObject()
//            json.put("rcNumber", "PB11BY0935")
            json.put("rcNumber", mString)
            val rcObj = JSONObject()
            rcObj.put("request", json)
            return rcObj
        }



        fun requestParamForHPA( fncr_add1:String,fncr_add2:String,fncr_add3:String,dis_code:String,fncr_name:String,fncr_pincode:String,fncr_state:String,from_dt:String,op_dt:String,state_cd:String,regn_no:String,off_code:String,hptcode:String): JSONObject
        {
            val json = JSONObject()
            json.put("appl_no", " ")
            json.put("fncr_add1", fncr_add1)
            json.put("fncr_add2", fncr_add2)
            json.put("fncr_add3", fncr_add3)
            json.put("fncr_district", dis_code)
            json.put("fncr_name", fncr_name)
            json.put("fncr_pincode", fncr_pincode)
            json.put("fncr_state", fncr_state)
            json.put("from_dt", from_dt)
            json.put("hp_type", hptcode)
            json.put("off_cd", off_code)
            json.put("op_dt", op_dt)
            json.put("regn_no", regn_no)
            json.put("sr_no", "1")
            json.put("pur_cd", "6")
            json.put("state_cd", state_cd)

            return json
        }





    }





}