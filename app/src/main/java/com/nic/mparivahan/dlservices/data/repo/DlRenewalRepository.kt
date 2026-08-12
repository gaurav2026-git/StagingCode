/*
package com.nic.mparivahan.dlservices.data.repo

import android.app.Application
import android.util.Log
import androidx.annotation.WorkerThread
import androidx.lifecycle.MutableLiveData
import com.nic.mparivahan.dlservices.data.model.*
import com.nic.mparivahan.dlservices.data.network.ApiInstance
import com.nic.mparivahan.dlservices.data.network.NetworkStatus.Companion.networkAvailable
import com.nic.mparivahan.dlservices.data.network.DlRenewalServices
import com.nic.mparivahan.dlservices.utilities.LOG_TAG
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch


class DlRenewalRepository(val app: Application, var enDocNum: String, var enDOB: String) {

    lateinit var enDocType: String
    lateinit var enD_IMEI: String
    lateinit var enD_TOKEN: String
    lateinit var enD_OS: String
    lateinit var enD_OS_TYPE: String
    lateinit var enD_MODEL: String
    lateinit var enD_ID: String
    lateinit var enVirtual_Type: String
    lateinit var enMob: String

    val dlResponseData = MutableLiveData<DlRenewalResponse>()

    init {
         CoroutineScope(Dispatchers.IO).launch {
             callWebService()
         }
    }

    @WorkerThread
    suspend fun callWebService() {
        if (networkAvailable(app)) {
            val service = ApiInstance.getApiSarathiInstance().create(DlRenewalServices::class.java)
            try {
                val serviceData = service.getDl(getParam(enDocNum, enDOB))
                Log.e(LOG_TAG + "a", serviceData.toString())
                dlResponseData.postValue(serviceData)
            } catch (e: Exception) {
                val response = DlRenewalResponse("Please try again later.", "500", null)
                dlResponseData.postValue(response)
                e.message?.let { Log.e(LOG_TAG + "a", it) }
            }
        }
    }

    fun getParam(docNum: String, docDob: String): DlDetails {
        val request = DlDetails(DlRequest(docNum, docDob))
        return request
    }


*******************************NOT IN USE**************************************************************************************

    fun apiCall() {
        val apiService: DlRenewalServices =
            ApiInstance.getApiInstance2().create(DlRenewalServices::class.java)
        val call: Call<String> = apiService.getDl(getParam2())
        call.enqueue(object : Callback<String?> {
            override fun onResponse(call: Call<String?>, response: Response<String?>) {
                if (response.isSuccessful()) {
                    if (response.body() != null) {
                        Log.e("_a3", response.body().toString())
                        var d: String = AES.decrypt(response.body().toString(), mKey2)
                        Log.e("_a3", d)
                    } else {
                        Log.e("onEmptyResponse", "Returned empty response")
                    }
                }
            }
            override fun onFailure(call: Call<String?>, t: Throwable) {
                Log.e("_a3", call.toString())
            }
        })
    }

    fun getParam2(): HashMap<String, String> {
        var params : HashMap<String, String> = HashMap()

        params.put("doc_number","iBB5rszMyFlxTRMIBH4etw==")//DL0219900010752
        params.put("doc_type","1IOhukM1w3MPH05Z2cRzjQ==")//2

        params.put("d_imei_number","")//AES.encrypt("", mKey2)

        // FIXME: 21-10-2021 need to update firebase token
        //enD_TOKEN = AES.encrypt("need to update, when Aman added with firebase", mKey2)
        params.put("d_token","kw/We2tLlmsZU6FiT9S+TzFZ5xmfsumMJrydrQmTIIsuK7e5GpT18SmrS6u6dlaWwGsR3EgnGIUTrMHDlfx8Rofkr+ZJOTBSHxJUuadFbesul2Q2KkpFBOg4gf770a/H6CsPsLjiCQ2ESSO+IrDkYNh+r66f9V4szxIRe4R3NVT/AL4OUP6XqiSFh5TTn6uikJlvcR8GK6JXnL1+ly3lrw==")
        //cXy3byVaUAg:APA91bF6BmUp4hnJqrkx2XOGzB4hUJBkYR66lLT0M0YGJl1AH19ENSKt3NmRMwI5MIpEbw8EpiwmzQf2lW7e7wvFpblqhKDKYIec1jPjvp9Ao55Ots86xDuaqxKrX04ztDFU3_4wBM1o

        params.put("d_os_version","WcGYICcyqdgt+eF9DMubEA==")//30
        params.put("d_os_type","AVTAJi6ySMuSEsBYgE+TKQ==")//ANDROID
        params.put("d_model","BEpsfbaXJum3GIjQ+9hFFQ==")//OnePlus
        params.put("device_id","dZd6A9thKH0KCzqJu6n1PA==")//HD1901

        params.put("virtual_type","uF9AcMPX1w8ZLftbKbq1cw==")//1

        params.put("dob","8juU6o5vnrrTz4RWDGz0Tg==") //26-09-1971
        params.put("mobile_number","1I/3lZCJ22rQV1yu23ut7Q==")//8077936885

        return params
    }



  fun getParam(docNum: String, docDob: String) {

        enDocNum = AES.decrypt("iBB5rszMyFlxTRMIBH4etw==", mKey2)//DL0219900010752
        enDocType = AES.decrypt("1IOhukM1w3MPH05Z2cRzjQ==", mKey2)//2

        enD_IMEI = ""//AES.encrypt("", mKey2)

        // FIXME: 21-10-2021 need to update firebase token
        //enD_TOKEN = AES.encrypt("need to update, when Aman added with firebase", mKey2)
        enD_TOKEN = AES.decrypt("kw/We2tLlmsZU6FiT9S+TzFZ5xmfsumMJrydrQmTIIsuK7e5GpT18SmrS6u6dlaWwGsR3EgnGIUTrMHDlfx8Rofkr+ZJOTBSHxJUuadFbesul2Q2KkpFBOg4gf770a/H6CsPsLjiCQ2ESSO+IrDkYNh+r66f9V4szxIRe4R3NVT/AL4OUP6XqiSFh5TTn6uikJlvcR8GK6JXnL1+ly3lrw==", mKey2)
        //cXy3byVaUAg:APA91bF6BmUp4hnJqrkx2XOGzB4hUJBkYR66lLT0M0YGJl1AH19ENSKt3NmRMwI5MIpEbw8EpiwmzQf2lW7e7wvFpblqhKDKYIec1jPjvp9Ao55Ots86xDuaqxKrX04ztDFU3_4wBM1o

        enD_OS = AES.decrypt("WcGYICcyqdgt+eF9DMubEA==", mKey2)//30
        enD_OS_TYPE = AES.decrypt("AVTAJi6ySMuSEsBYgE+TKQ==", mKey2)//ANDROID
        enD_MODEL = AES.decrypt("BEpsfbaXJum3GIjQ+9hFFQ==", mKey2)//OnePlus
        enD_ID = AES.decrypt("dZd6A9thKH0KCzqJu6n1PA==", mKey2)//HD1901

        enVirtual_Type = AES.decrypt("uF9AcMPX1w8ZLftbKbq1cw==", mKey2)//1

        enDOB = AES.decrypt("8juU6o5vnrrTz4RWDGz0Tg==", mKey2) //26-09-1971
        enMob = AES.decrypt("1I/3lZCJ22rQV1yu23ut7Q==", mKey2)//8077936885


        Log.e("_sing",enDocNum+" "+ enDocType+" "+ enD_IMEI+" "+ enD_TOKEN+" "+ enD_OS+" "+ enD_OS_TYPE+" "+ enD_MODEL+" "+ enD_ID+" "+ enVirtual_Type+" "+ enDOB+" "+ enMob+" ")
    }
    // FIXME: 21-10-2021 need to update mobile num
    fun getParam(docNum: String, docDob: String) {

        enDocNum = AES.encrypt(docNum, mKey2)
        enDocType = AES.encrypt(DOC_TYPE_DL, mKey2)

        enD_IMEI = ""//AES.encrypt("", mKey2)

        // FIXME: 21-10-2021 need to update firebase token
        //enD_TOKEN = AES.encrypt("need to update, when Aman added with firebase", mKey2)
        enD_TOKEN =
            "jG3kfa5YsTP1N+9/E2Q4xaZ7x4iSpWbIW+O23YRPJBV1ivX2uJ9sAVB7uIoV00oCX448l9B1TfzrhujDH66OAYYyQT9On7QxAGX0nEjtgtMffQutI9vGZcR+0lyE7Yjqzw9PY0/D4Cv5SiYRJ8P+yfEhvv8qScuZVJtAZ6AmXe3AQ6EIlFEsXXrO44c8A8dIFXPW24zNN6kRS3xrL+Z4Qg=="

        enD_OS = AES.encrypt(BaseActivity.deviceVersion.toString(), mKey2)
        enD_OS_TYPE = AES.encrypt(PHONE_TYPE, mKey2)
        enD_MODEL = AES.encrypt(BaseActivity.deviceName, mKey2)
        enD_ID = AES.encrypt(BaseActivity.getUniqueId(app), mKey2)

        enVirtual_Type = AES.encrypt(DOC_TYPE_VIRTUAL_DL, mKey2)

        enDOB = AES.encrypt(docDob, mKey2)
        enMob = AES.encrypt("8077936885", mKey2)
    }


}
*/
