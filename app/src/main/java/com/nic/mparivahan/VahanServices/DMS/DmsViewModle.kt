package com.nic.mparivahan.VahanServices.DMS

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.VahanServices.DMS.DmsModle.DmsUpdateRequest
import com.nic.mparivahan.VahanServices.DMS.DmsModle.DmsUploadReq
import com.nic.mparivahan.VahanServices.DMS.DmsModle.DmsUploadRes
import com.nic.mparivahan.VahanServices.DMS.DmsModle.UpdateDocResponse
import com.nic.mparivahan.VahanServices.DMS.DmsModle.VahanDmsModleResponse
import com.nic.mparivahan.VahanServices.DRcModle.DMSViewDocModle
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.Base64

class DmsViewModle constructor(private val repository: DMSRepository) : ViewModel() {

    val dmsConfigLiveData = MutableLiveData<VahanDmsModleResponse>()
    val dmsConfigLiveDataError = MutableLiveData<String>()

    val dmsUploadLiveData = MutableLiveData<DmsUploadRes>()
    val dmsUploadLiveDataError = MutableLiveData<String>()

    val dmsUploadedLiveData = MutableLiveData<VahanDmsModleResponse>()
    val dmsUploadedLiveDataError = MutableLiveData<String>()

    val viewUplDocLiveData = MutableLiveData<DMSViewDocModle>()
    val viewUplDocLiveDataError = MutableLiveData<String>()

    val UpdateDocLiveData = MutableLiveData<UpdateDocResponse>()
    val UpdateDocLiveDataError = MutableLiveData<String>()


    //dms config-->
    fun dmsConfig(
        appNo: String,
        purposeCode: String,
        state: String,
        vhClassType: Int,
        regn: Int,
        rcdetails: NrvDetails
    ) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.getdmsrequest(appNo, purposeCode, state, vhClassType, regn, rcdetails)
                .toString()
        )
        val res = repository.dmsConfig(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    val res = response?.body()
                    if (res != null) {
                        try {
                            var decryptedString: String =
                                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                                    SecurityNexGen.decryptWithAES(
                                        currentTime,
                                        String(Base64.getDecoder().decode(res.data))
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

                            Log.d("DMS RESPONSE", decryptedString)
                            val gson = Gson()
                            val dmsConfig: VahanDmsModleResponse = gson.fromJson(
                                decryptedString.toString(),
                                VahanDmsModleResponse::class.java
                            )

                            dmsConfigLiveData.postValue(dmsConfig)
                        } catch (ERROR: Exception) {
                            dmsConfigLiveDataError.postValue("error")

                        }

                    }
                } catch (e: Exception) {
                    dmsConfigLiveDataError.postValue("error")
                }
            }


            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                dmsConfigLiveDataError.postValue(t?.toString())
            }
        })
    }


    //UPLOAD DMS -->
    fun uploadDMSdoc(upload_req: DmsUploadReq) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), VUtility.dmsUploadRequest(upload_req).toString()
        )
        val res = repository.uploadDMS(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {

                    val res = response?.body()
                    if (res != null) {
                        try {
                            var decryptedString: String =
                                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                                    SecurityNexGen.decryptWithAES(
                                        currentTime,
                                        String(Base64.getDecoder().decode(res.data))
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

                            val gson = Gson()
                            val dmsUpload: DmsUploadRes = gson.fromJson(
                                decryptedString.toString(),
                                DmsUploadRes::class.java
                            )

                            dmsUploadLiveData.postValue(dmsUpload)
                        } catch (ERROR: Exception) {
                            dmsUploadLiveDataError.postValue("error")

                        }
                    }
                } catch (e: Exception) {

                    dmsUploadLiveDataError.postValue("error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                dmsUploadLiveDataError.postValue(t?.toString())
            }
        })
    }

    //update the uploaded doc list
    fun getUploadedList(
        appNo: String,
        purposeCode: String,
        state: String,
        vhClassType: Int,
        reg: Int,
        rcdetails: NrvDetails
    ) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.getdmsrequest(appNo, purposeCode, state, vhClassType, reg, rcdetails)
                .toString()
        )
        val res = repository.dmsConfig(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {

                    val res = response?.body()
                    if (res != null) {
                        try {
                            var decryptedString: String =
                                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                                    SecurityNexGen.decryptWithAES(
                                        currentTime,
                                        String(Base64.getDecoder().decode(res.data))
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

                            val gson = Gson()
                            val dmsResponse: VahanDmsModleResponse = gson.fromJson(
                                decryptedString.toString(),
                                VahanDmsModleResponse::class.java
                            )
                            dmsUploadedLiveData.postValue(dmsResponse)
                        } catch (ERROR: Exception) {
                            dmsUploadedLiveDataError.postValue("error")

                        }
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                dmsUploadedLiveDataError.postValue(t?.toString())
            }
        })
    }

    //View the upated doc-->
    fun viewUplDoc(bucketName: String, fileName: String, appNo: String) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.viewUplDocReq(bucketName, fileName, appNo).toString()
        )
        val res = repository.viewUplDoc(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    val res = response?.body()
                    if (res != null) {
                        try {
                            var decryptedString: String =
                                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                                    SecurityNexGen.decryptWithAES(
                                        currentTime,
                                        String(Base64.getDecoder().decode(res.data))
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

                            val gson = Gson()
                            val dmsResponse: DMSViewDocModle = gson.fromJson(
                                decryptedString.toString(),
                                DMSViewDocModle::class.java
                            )

                            viewUplDocLiveData.postValue(dmsResponse)
                        } catch (ERROR: Exception) {
                            viewUplDocLiveDataError.postValue("error")

                        }
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                viewUplDocLiveDataError.postValue(t?.toString())
            }
        })
    }


//update the doc

    fun updatedoc(dmsupdate: DmsUpdateRequest) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.dmsUpdateDocRequest(dmsupdate).toString()
        )
        val res = repository.UpdateDoc(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    val res = response?.body()
                    if (res != null) {
                        try {
                            var decryptedString: String =
                                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                                    SecurityNexGen.decryptWithAES(
                                        currentTime,
                                        String(Base64.getDecoder().decode(res.data))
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

                            val gson = Gson()
                            val dmsResponse: UpdateDocResponse = gson.fromJson(
                                decryptedString.toString(),
                                UpdateDocResponse::class.java
                            )

                            UpdateDocLiveData.postValue(dmsResponse)
                        } catch (ERROR: Exception) {
                            UpdateDocLiveDataError.postValue("error")

                        }
                    }
                } catch (e: Exception) {

                    UpdateDocLiveDataError.postValue("error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                UpdateDocLiveDataError.postValue(t?.toString())
            }
        })
    }


}
