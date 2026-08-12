package com.nic.mparivahan.DLServicesAuth.Wrapper

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.DLServicesAuth.Wrapper.EkycModel.eKycRequest
import com.nic.mparivahan.DLServicesAuth.Wrapper.EkycModel.eKycResponse
import com.nic.mparivahan.DLServicesAuth.Wrapper.EkycResponse.EkycVerifyResponse
import com.nic.mparivahan.JavaSecure.DecryptedUtils
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.VahanEkyc.Aadarkyc
import com.nic.mparivahan.VahanEkyc.AadarkycVerify
import com.nic.mparivahan.VahanEkyc.VahanEkycRespository
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import okhttp3.ResponseBody
import org.json.JSONException
import org.json.JSONObject
import org.json.XML
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.io.BufferedReader
import java.io.IOException
import java.io.InputStreamReader

class SarthiEkycViewModel constructor(private val repository: SarthiEkycRespository) : ViewModel() {

    val kyc_request = MutableLiveData<Aadarkyc.Response>()
    val kyc = MutableLiveData<AadarkycVerify.Response>()
    val kyc_Error = MutableLiveData<String>()

    val ekycWrapperResponseSarathi = MutableLiveData<eKycResponse>()
    val ekycWrapperResponseErrorSarathi = MutableLiveData<String>()
    val ekycVerifyResSarathi = MutableLiveData<EkycVerifyResponse>()
    val ekycVerifyResErrorSarathi = MutableLiveData<String>()


    fun doAadhaarRequest(
        aadhaar_no: String, isAuth: Boolean, isDemo: Boolean, isEkyc: Boolean, isOTP:
        Boolean, random_number: String, trans_no: String, otp: String, is_verify: Boolean
    ) {

        val xml: String
        if (is_verify) {
            xml = "<doAadhaarRequest>\n" +
                    "    <aadhaar_no>" + aadhaar_no + "</aadhaar_no>\n" +
                    "    <isEkyc>" + isEkyc + "</isEkyc>\n" +
                    "    <txNo>" + trans_no + "</txNo>\n" +
                    "    <isOTP>" + isOTP + "</isOTP>\n" +
                    "    <otp>" + otp + "</otp>\n" +
                    "</doAadhaarRequest>"


        } else {
/*
            xml = "<doAadhaarRequest>\n" +
                    "    <aadhaar_no>" + aadhaar_no + "</aadhaar_no>\n" +
                    "    <isAuth>" + isAuth + "</isAuth>\n" +
                    "    <isDemo>" + isDemo + "</isDemo>\n" +
                    "    <isEkyc>" + isEkyc + "</isEkyc>\n" +
                    "    <isOTP>" + isOTP + "</isOTP>\n" +
                    "    <randomnumber>" + random_number + "</randomnumber>\n" +
                    "</doAadhaarRequest>\n" +
                    "\n"
*/

            xml = "<doAadhaarRequest>\n" +
                    "    <aadhaar_no>" + aadhaar_no + "</aadhaar_no>\n" +
                    "    <isOTP>" + isOTP + "</isOTP>\n" +
                    "    <randomnumber>" + random_number + "</randomnumber>\n" +
                    "</doAadhaarRequest>"


        }

      //  Log.e("request_value", xml.toString())

        val requestBody: RequestBody = RequestBody.create("text/xml".toMediaTypeOrNull(), xml)
        val res = repository.doAadhaarRequest(requestBody)
        res.enqueue(object : Callback<ResponseBody> {

            override fun onResponse(
                call: Call<ResponseBody>?,
                response: Response<ResponseBody>?
            ) {

                try {

                    if (response != null) {
                        //Try to get response body
                        var reader: BufferedReader? = null
                        val sb = StringBuilder()
                        try {
                            reader =
                                BufferedReader(InputStreamReader(response.body()?.byteStream()))
                            var line: String?
                            try {
                                while (reader.readLine().also { line = it } != null) {
                                    sb.append(line)
                                }
                            } catch (e: IOException) {
                                e.printStackTrace()
                            }
                        } catch (e: Exception) {
                            kyc_Error.postValue("Error")

                        } catch (e: IOException) {
                            e.printStackTrace()
                        }

                        val result = sb.toString()

                     //   Log.e("result", result)

                        var jsonObj: JSONObject? = null
                        try {
                            jsonObj = XML.toJSONObject(result)
                        } catch (e: JSONException) {
                       //     Log.e("JSON exception", e.message.toString())
                            e.printStackTrace()
                        }

                        //      Log.d("result", result)
                        //       Log.d("json_resp--", jsonObj.toString())
                        val gson = Gson()

                        if (is_verify == false) {
                            Log.d("calling-12-", "1")

                            val aadhaarResponse: AadarkycVerify.Response = gson.fromJson(
                                jsonObj.toString(),
                                AadarkycVerify.Response::class.java
                            )
                            kyc.postValue(aadhaarResponse)

                        } else {
                            Log.d("calling-12-", "2")

                            val aadhaarResponse: Aadarkyc.Response =
                                gson.fromJson(jsonObj.toString(), Aadarkyc.Response::class.java)
                            kyc_request.postValue(aadhaarResponse)

                        }

                    }
                } catch (error: Error) {
                    kyc_Error.postValue("Error")

                }
            }

            override fun onFailure(call: Call<ResponseBody>?, t: Throwable?) {

                kyc_Error.postValue("Error")

            }
        })
    }

    fun otpGenerateRequest(
        aadhaar_no: String, rc_number:String, rcdetails: NrvDetails, type:String, purposeCode:String)
    {
/*
        var purlist = ArrayList<String>()
        purlist.add(purposeCode)

        var ekyc: eKycRequest =  if(!type.equals("A",true))
        {
            eKycRequest("",type,"","yes","","","",true,purlist,
                rc_number,rcdetails.state_cd.toString(),"","",aadhaar_no)
        }
        else
        {
            eKycRequest(aadhaar_no,type,"","yes","","","",true,purlist,
                rc_number,rcdetails.state_cd.toString(),"","","")
        }
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            MediaType.parse("application/json"),
            UtilityUserAccout.eKycRequest(ekyc)
        )
        Log.e("Request",UtilityUserAccout.eKycRequest(ekyc).toString())
        val res = repository.ekycRequest(requestBody,currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?)
            {
                try
                {
                    val res = response?.body()
                    var decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                    val gson = Gson()
                    val eKycResponse: eKycResponse = gson.fromJson(decryptedString, eKycResponse::class.java)
                    ekycWrapperResponse.postValue(eKycResponse!!)
                }
                catch (ERROR: Exception)
                {
                    ekycWrapperResponseError.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ekycWrapperResponseError.postValue(t?.message)
            }
        })
*/
    }

    //verify otp -->
    fun verifyOtpRequest(
        aadhaar_no: String, rc_number:String, rcdetails: NrvDetails, type:String, purposeCode:String, otp:String, tran_no:String)
    {
/*
        var purlist = ArrayList<String>()
        purlist.add(purposeCode)

        var ekyc =  if(!type.equals("A",true))
        {
            eKycRequest("",type,"","yes","","",otp,true,purlist,
                rc_number,rcdetails.state_cd.toString(),tran_no,"",aadhaar_no)
        }
        else
        {
            eKycRequest(aadhaar_no,type,"","yes","","",otp,true,purlist,
                rc_number,rcdetails.state_cd.toString(),tran_no,"","")
        }
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            MediaType.parse("application/json"),
            UtilityUserAccout.eKycRequest(ekyc).toString()
        )
        val res = repository.ekycVerifyOtp(requestBody,currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try
                {
                    val res = response?.body()
                    var decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                    Log.e("aadhaar details-->", decryptedString.toString())
                    val gson = Gson()
                    val eKycResponse: EkycVerifyResponse = gson.fromJson(decryptedString, EkycVerifyResponse::class.java)
                    ekycVerifyRes.postValue(eKycResponse!!)
                }
                catch (ERROR: Exception)
                {
                    ekycVerifyResError.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?)
            {
                ekycVerifyResError.postValue(t?.message)
            }
        })
*/
    }


    fun otpGenerateRequestSarathi(
        stateCode: String,
        aadhaar_no: String, dlNumber: String, type : String, purposeCode: String
    ) {
        var purlist = ArrayList<String>()
        purlist.add(purposeCode)

        var ekyc: eKycRequest = if (!type.equals("A", true)) {
            eKycRequest(
                "", type, "", "yes", "", "", "", true, purlist,
                dlNumber, stateCode, "", "", aadhaar_no
            )
        } else {
            eKycRequest(
                aadhaar_no, type, "", "yes", "", "", "", true, purlist,
                dlNumber, stateCode, "", "", ""
            )
        }

        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            eKycRequestSarathi(ekyc)
        )

        val res = repository.ekycRequest(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    val res = response?.body()
                    var decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                    val gson = Gson()
                    val eKycResponse: eKycResponse =
                        gson.fromJson(decryptedString, eKycResponse::class.java)
                    ekycWrapperResponseSarathi.postValue(eKycResponse!!)
                } catch (ERROR: Exception) {
                    ekycWrapperResponseErrorSarathi.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ekycWrapperResponseErrorSarathi.postValue(t?.message)
            }
        })
    }

/*
    fun verifyOtpRequestSarathi(
        aadhaar_no: String,
        rc_number: String,
        type: String,
        purposeCode: String,
        otp: String,
        tran_no: String,
        stateCode: String
    ) {
        var purlist = ArrayList<String>()
        purlist.add(purposeCode)

        var ekyc = if (!type.equals("A", true)) {
            eKycRequest(
                "", type, "", "yes", "", "", otp, true, purlist,
                rc_number, stateCode, tran_no, "", aadhaar_no
            )
        } else {
            eKycRequest(
                aadhaar_no, type, "", "yes", "", "", otp, true, purlist,
                rc_number, stateCode, tran_no, "", ""
            )
        }

        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            eKycRequestSarathi(ekyc).toString()
        )
        val res = repository.ekycVerifyOtp(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    val res = response?.body()
                    var decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                    Log.e("aadhaar details-->", decryptedString.toString())
                    val gson = Gson()
                    val eKycResponse: EkycVerifyResponse =
                        gson.fromJson(decryptedString, EkycVerifyResponse::class.java)
                    ekycVerifyResSarathi.postValue(eKycResponse!!)
                } catch (ERROR: Exception) {
                    ekycVerifyResErrorSarathi.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ekycVerifyResErrorSarathi.postValue(t?.message)
            }
        })
    }
*/

    fun eKycRequestSarathi(ekyc: eKycRequest): String {

        var gson = Gson()
        var req: String = gson.toJson(ekyc)

        return req.toString();
    }

}
