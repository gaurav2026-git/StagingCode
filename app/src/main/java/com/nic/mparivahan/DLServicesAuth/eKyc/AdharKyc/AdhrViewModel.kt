package com.nic.mparivahan.DLServicesAuth.eKyc.AdharKyc


import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.ClServices.Utils.ServiceUtils
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.DLServicesAuth.eKyc.NewAdharApi.OtpAdharRes
import com.nic.mparivahan.DLServicesAuth.eKyc.NewAdharApi.TokenGeneration
import com.nic.mparivahan.DLServicesAuth.eKyc.NewAdharApi.UserFullDetails
import com.nic.mparivahan.DLServicesAuth.eKyc.Pojo.CheckByState
import com.nic.mparivahan.DLServicesAuth.eKyc.Pojo.SubmitAdharApi
import com.nic.mparivahan.VahanEkyc.Aadarkyc
import com.nic.mparivahan.VahanEkyc.AadarkycVerify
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

class AdhrViewModel(private val repository: AdrRepo) : ViewModel() {

    private lateinit var responseApiDetails: Call<UserFullDetails>
    private lateinit var responseApi: Call<OtpAdharRes>
    var mCheckByState = MutableLiveData<CheckByState>()
    var mSubmitAdharApi = MutableLiveData<SubmitAdharApi>()
    var errorAdharApi = MutableLiveData<String>()
    val errorM = MutableLiveData<String>()

    val kyc = MutableLiveData<AadarkycVerify.Response>()
    val kyc_Error = MutableLiveData<String>()
    val kyc_request = MutableLiveData<Aadarkyc.Response>()

    // new API changes
    var token = MutableLiveData<TokenGeneration>()
    var getOtp = MutableLiveData<OtpAdharRes>()
    var getOtpError = MutableLiveData<String>()
    var userDetails = MutableLiveData<UserFullDetails>()
    var mUserDetails = MutableLiveData<String>()

    // new API changes
    fun newRepo(
        aadhaarNo: String,
        serviceId: String,
        nk: String,
        randomNumber: String,
        stateCode: String,
        serviceCode: String
    ) {

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            ServiceUtils.newAadharRequest(
                aadhaarNo, randomNumber, stateCode, serviceCode
            ).toString()
        )
        val headers = HashMap<String, String>()
        headers["Service-Id"] = serviceId
        headers["nk"] = nk
        headers["TRACEID"] = "EA-2de7-e7b1"


        responseApi = if (Contstant.Nexgendebug) {
            repository.newRepoStaging(headers, requestBody)
        } else {
            repository.newRepo(headers, requestBody)
        }


        responseApi.enqueue(object : Callback<OtpAdharRes> {
            override fun onResponse(
                call: Call<OtpAdharRes>?,
                response: Response<OtpAdharRes>?
            ) {
                try {
                    Log.v("otp_response", response?.body().toString())
                    getOtp.postValue(response?.body())
                } catch (error: Exception) {
                    getOtpError.postValue("error")
                }
            }

            override fun onFailure(call: Call<OtpAdharRes>?, t: Throwable?) {
                getOtpError.postValue("error")
            }
        })
    }

    fun userDetails(
        aadhaarNo: String,
        serviceId: String,
        otpNo: String,
        txNo: String,
        nk: String,
        stateCode: String,
        serviceCode: String,
        ekycId: String
    ) {

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            ServiceUtils.newAadharResponse(
                aadhaarNo, otpNo, txNo, stateCode, serviceCode, ekycId
            ).toString()
        )
        val headers = HashMap<String, String>()
        headers["nk"] = nk
        headers["Service-Id"] = serviceId
        headers["TRACEID"] = "EA-2de7-e7b1"

        responseApiDetails = if (Contstant.Nexgendebug) {
            repository.aadhaarResponseStaging(headers, requestBody)
        } else {
            repository.aadhaarResponseRepo(headers, requestBody)
        }

        responseApiDetails.enqueue(object : Callback<UserFullDetails> {
            override fun onResponse(
                call: Call<UserFullDetails>?,
                response: Response<UserFullDetails>?
            ) {
                try {
                    Log.v("otp_response", response?.body().toString())
                    userDetails.postValue(response?.body())
                } catch (error: Exception) {
                    getOtpError.postValue("error")
                }
            }

            override fun onFailure(call: Call<UserFullDetails>?, t: Throwable?) {
                mUserDetails.postValue("error")
            }
        })
    }

    /*
    fun doAadhaarRequest(
        aadhaar_no: String,
        isAuth: Boolean,
        isDemo: Boolean,
        isEkyc: Boolean,
        isOTP: Boolean,
        random_number: String,
        trans_no: String,
        otp: String,
        is_verify: Boolean
    ) {

        val xml: String

        if (is_verify) {

            xml =
                "<doAadhaarRequest>\n" + "    <aadhaar_no>" + aadhaar_no.trim() + "</aadhaar_no>\n" + "    <isAuth>" + isAuth + "</isAuth>\n" + "    <isDemo>" + isDemo + "</isDemo>\n" + "    <isEkyc>" + isEkyc + "</isEkyc>\n" + "    <isOTP>" + isOTP + "</isOTP>\n" + "    <otp>" + otp + "</otp>\n" + "    <txNo>" + trans_no + "</txNo>\n" + "</doAadhaarRequest>"
        } else {

            xml =
                "<doAadhaarRequest>\n" + "    <aadhaar_no>" + aadhaar_no.trim() + "</aadhaar_no>\n" + "    <isAuth>" + isAuth + "</isAuth>\n" + "    <isDemo>" + isDemo + "</isDemo>\n" + "    <isEkyc>" + isEkyc + "</isEkyc>\n" + "    <isOTP>" + isOTP + "</isOTP>\n" + "    <randomnumber>" + random_number + "</randomnumber>\n" + "</doAadhaarRequest>"

        }

        Log.e("request_value", xml.toString())

        val requestBody: RequestBody =
            RequestBody.create("application/xml".toMediaTypeOrNull(), xml)
        val res = repository.doAdhrRepo(requestBody)
        res.enqueue(object : Callback<ResponseBody> {

            override fun onResponse(
                call: Call<ResponseBody>?, response: Response<ResponseBody>?
            ) {

                try {

                    if (response != null) {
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

                        Log.e("result", result)

                        var jsonObj: JSONObject? = null
                        try {
                            jsonObj = XML.toJSONObject(result)
                        } catch (e: JSONException) {
                            Log.e("JSON exception", e.message.toString())
                            e.printStackTrace()
                        }

                        val gson = Gson()

                        if (!is_verify) {
                            Log.d("calling-12-", "1")

                            val aadhaarResponse: AadarkycVerify.Response = gson.fromJson(
                                jsonObj.toString(), AadarkycVerify.Response::class.java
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
*/

}