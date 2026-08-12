package com.nic.mparivahan.DPTNotice.Repository

import android.annotation.SuppressLint
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.DPTNotice.DataClass.DTPVerifyPaymentModal
import com.nic.mparivahan.DPTNotice.DataClass.NoticeListModel
import com.nic.mparivahan.DPTNotice.DataClass.NoticeVirtualCourtModel
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import okhttp3.MediaType
import okhttp3.RequestBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*
import okhttp3.MediaType.Companion.toMediaTypeOrNull


class DTPNoticeViewModel constructor(private val repository: DPTNoticeRepository) : ViewModel() {

    val dptNoticeListModel = MutableLiveData<NoticeListModel>()
    val dptNoticeListErrorModel = MutableLiveData<String>()
    val dptNoticeVirtualCourtModel = MutableLiveData<NoticeVirtualCourtModel>()
    val dptNoticeVerifyPaymentModal = MutableLiveData<DTPVerifyPaymentModal>()
    /*
       Get All Challan Data Using Notice No
    */

    fun getNoticeUsingNoticeNo(inputType: String, inputValue: String) {
        try {
            val jsonObject = JSONObject()
            jsonObject.put("entity_type", inputType)
            jsonObject.put("entity_value", inputValue)
            val currentTime: String = System.currentTimeMillis().toString()
            val requestBody: RequestBody =
                RequestBody.create(
            "application/json".toMediaTypeOrNull(), jsonObject.toString())

            val request = repository.searchNoticeUsingNoticeNo(requestBody, currentTime)
            request.enqueue(object : Callback<SecurityModle> {
                @SuppressLint("ObsoleteSdkInt")
                override fun onResponse(
                    call: Call<SecurityModle>,
                    response: Response<SecurityModle>
                ) {
                    try {

                        val res = response.body()
                        val decryptedString: String =
                            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                                SecurityNexGen.decryptWithAES(
                                    currentTime,
                                    String(Base64.getDecoder().decode(res?.data))
                                ).toString()
                            } else {
                                SecurityNexGen.decryptWithAES(
                                    currentTime,
                                    String(
                                        android.util.Base64.decode(
                                            res?.data,
                                            android.util.Base64.DEFAULT
                                        )
                                    )
                                ).toString()
                            }
                        Log.d("Notice Res", decryptedString)
                        val gson = Gson()
                        val noticeModel: NoticeListModel =
                            gson.fromJson(
                                decryptedString.toString(),
                                NoticeListModel::class.java
                            )

                        dptNoticeListModel.postValue(noticeModel)
                    } catch (e: Exception) {
                        e.printStackTrace()
                        dptNoticeListErrorModel.postValue("error")
                    }
                }

                override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                    dptNoticeListErrorModel.postValue("error")
                }

            })
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    /*
        Get All Notice Challan Using Rc No
     */
    fun getNoticeUsingRcNo(inputType: String, inputValue: String) {
        try {
            val jsonObject = JSONObject()
            jsonObject.put("entity_type", inputType)
            jsonObject.put("entity_value", inputValue)
            val currentTime: String = System.currentTimeMillis().toString()
            val requestBody: RequestBody =
                RequestBody.create(
            "application/json".toMediaTypeOrNull(), jsonObject.toString())

            val request = repository.searchNoticeUsingVehicleNo(requestBody, currentTime)
            request.enqueue(object : Callback<SecurityModle> {
                @SuppressLint("ObsoleteSdkInt")
                override fun onResponse(
                    call: Call<SecurityModle>,
                    response: Response<SecurityModle>
                ) {
                    try {

                        val res = response.body()
                        val decryptedString: String =
                            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                                SecurityNexGen.decryptWithAES(
                                    currentTime,
                                    String(Base64.getDecoder().decode(res?.data))
                                ).toString()
                            } else {
                                SecurityNexGen.decryptWithAES(
                                    currentTime,
                                    String(
                                        android.util.Base64.decode(
                                            res?.data,
                                            android.util.Base64.DEFAULT
                                        )
                                    )
                                ).toString()
                            }
                        Log.d("Notice Res", decryptedString)
                        val gson = Gson()
                        val noticeModel: NoticeListModel =
                            gson.fromJson(
                                decryptedString.toString(),
                                NoticeListModel::class.java
                            )

                        dptNoticeListModel.postValue(noticeModel)
                    } catch (e: Exception) {
                        e.printStackTrace()
                        dptNoticeListErrorModel.postValue("error")
                    }
                }

                override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                    dptNoticeListErrorModel.postValue("error")
                }

            })
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    /*
        Get Virtual Court Data
     */
    fun getVirtualCourtData(challanNo: String) {
        try {
            val jsonObject = JSONObject()
            jsonObject.put("challan_no", challanNo)
            val currentTime: String = System.currentTimeMillis().toString()
            val requestBody: RequestBody =
                RequestBody.create(
            "application/json".toMediaTypeOrNull(), jsonObject.toString())

            val request = repository.getVirtualCourtDetails(requestBody, currentTime)
            request.enqueue(object : Callback<SecurityModle> {
                @SuppressLint("ObsoleteSdkInt")
                override fun onResponse(
                    call: Call<SecurityModle>,
                    response: Response<SecurityModle>
                ) {
                    try {

                        val res = response.body()
                        val decryptedString: String =
                            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                                SecurityNexGen.decryptWithAES(
                                    currentTime,
                                    String(Base64.getDecoder().decode(res?.data))
                                ).toString()
                            } else {
                                SecurityNexGen.decryptWithAES(
                                    currentTime,
                                    String(
                                        android.util.Base64.decode(
                                            res?.data,
                                            android.util.Base64.DEFAULT
                                        )
                                    )
                                ).toString()
                            }
                        //   Log.d("app", decryptedString)
                        val gson = Gson()
                        val noticeVirtualCourt: NoticeVirtualCourtModel =
                            gson.fromJson(
                                decryptedString.toString(),
                                NoticeVirtualCourtModel::class.java
                            )

                        dptNoticeVirtualCourtModel.postValue(noticeVirtualCourt)
                    } catch (e: Exception) {
                        e.printStackTrace()
                        dptNoticeListErrorModel.postValue("error")
                    }
                }

                override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                    dptNoticeListErrorModel.postValue("error")
                }

            })
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    /*
       Get Verify Payment Status
    */
    fun getVerifyPaymentStatus(challanNo: String) {
        try {
            val jsonObject = JSONObject()
            jsonObject.put("notice_no", challanNo)
            val currentTime: String = System.currentTimeMillis().toString()
            val requestBody: RequestBody =
                RequestBody.create(
            "application/json".toMediaTypeOrNull(), jsonObject.toString())

            val request = repository.getVerifyPayment(requestBody, currentTime)
            request.enqueue(object : Callback<SecurityModle> {
                @SuppressLint("ObsoleteSdkInt")
                override fun onResponse(
                    call: Call<SecurityModle>,
                    response: Response<SecurityModle>
                ) {
                    try {

                        val res = response.body()
                        val decryptedString: String =
                            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                                SecurityNexGen.decryptWithAES(
                                    currentTime,
                                    String(Base64.getDecoder().decode(res?.data))
                                ).toString()
                            } else {
                                SecurityNexGen.decryptWithAES(
                                    currentTime,
                                    String(
                                        android.util.Base64.decode(
                                            res?.data,
                                            android.util.Base64.DEFAULT
                                        )
                                    )
                                ).toString()
                            }
                        //   Log.d("app", decryptedString)
                        val gson = Gson()
                        val noticeVirtualCourt: DTPVerifyPaymentModal =
                            gson.fromJson(
                                decryptedString.toString(),
                                DTPVerifyPaymentModal::class.java
                            )

                        dptNoticeVerifyPaymentModal.postValue(noticeVirtualCourt)
                    } catch (e: Exception) {
                        e.printStackTrace()
                        dptNoticeListErrorModel.postValue("error")
                    }
                }

                override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                    dptNoticeListErrorModel.postValue("error")
                }

            })
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

}