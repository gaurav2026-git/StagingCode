package com.nic.mparivahan.Dl.ViewModel

import android.content.Context
import android.provider.Settings
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Dl.DLServiceWithoutDobModel.DLWithoutdobModel
import com.nic.mparivahan.Dl.DlUtils.DlUtilFields
import com.nic.mparivahan.Dl.Model.DLServiceResponseModleV1
import com.nic.mparivahan.Dl.Model.DlDetailsResp
import com.nic.mparivahan.Dl.Model.UpdateDocSuccessResponse
import com.nic.mparivahan.Dl.Repository.DlRepository
import com.nic.mparivahan.RC.Model.CreateVirtualDocModle
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.Session.UserSessionManager
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*

class DlViewModel constructor(private val repository: DlRepository) : ViewModel() {

    var dllist = MutableLiveData<DlDetailsResp>()
    val errorMessage = MutableLiveData<String>()

    var getCreatVirtualsDLReponse = MutableLiveData<CreateVirtualDocModle>()
    var virtualDLError = MutableLiveData<String>()

    val dlService_Livedata = MutableLiveData<DLServiceResponseModleV1>()
    val dlService_LivedataError = MutableLiveData<String>()

    val dlServiceMYDL_Livedata = MutableLiveData<DLServiceResponseModleV1>()
    val dlServiceMYDL_LivedataError = MutableLiveData<String>()

    val dlServiceMYDL12_Livedata = MutableLiveData<DLServiceResponseModleV1>()
    val dlServiceMYDL12_LivedataError = MutableLiveData<String>()



    val dlServiceMYDL5_Livedata = MutableLiveData<DLServiceResponseModleV1>()
    val dlServiceMYDL5_LivedataError = MutableLiveData<String>()


    val dlServiceMYDL3_Livedata = MutableLiveData<DLServiceResponseModleV1>()
    val dlServiceMYDL3_LivedataError = MutableLiveData<String>()

    val dl_withoutDOBLiveData = MutableLiveData<DLWithoutdobModel>()
    val dl_withoutDOBLiveDataError = MutableLiveData<String>()


    val dlService_LiveV4data = MutableLiveData<DLServiceResponseModleV1>()
    val dlService_LiveV4dataError = MutableLiveData<String>()

    val dlVirtualDocUpdateSuccess = MutableLiveData<UpdateDocSuccessResponse>()
    val dlVirtualDocUpdateError = MutableLiveData<String>()


    fun getDlDetailsServiceV1(dl: String, dob: String,context: Context)
    {
        val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
        var UserSessionManager = UserSessionManager(context)
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            DlUtilFields.getRequestParamV1(dl, dob,context,mId,UserSessionManager.getMobileNo()).toString()
        )
        val response = repository.getDlDetails_new(requestBody,currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    val res = response?.body()
                    var decryptedString: String =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(Base64.getDecoder().decode(res?.data))
                            ).toString()
                        } else {
                            SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
                        }
                  //  Log.d("DlDetails", decryptedString)
                    val gson = Gson()
                    val mDLServiceResponseModleV1: DLServiceResponseModleV1 =
                        gson.fromJson(decryptedString.toString(), DLServiceResponseModleV1::class.java)

                    dlService_Livedata.postValue(mDLServiceResponseModleV1)
                } catch (erro: Exception) {
                    Log.d("DlDetails", erro.localizedMessage)
                    dlService_LivedataError.postValue("Error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                dlService_LivedataError.postValue(t?.message)
            }
        })
    }


    fun getDlDetailsServiceV2(dl: String, dob: String,context: Context)
    {
        val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
        var UserSessionManager = UserSessionManager(context)
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            DlUtilFields.getRequestParamV1(dl, dob,context,mId,UserSessionManager.getMobileNo()).toString()
        )
       // Log.e("request dl230 -", requestBody.toString())
        val response = repository.getDlDetails_new(requestBody, currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    val res = response?.body()
                    var decryptedString: String =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(Base64.getDecoder().decode(res?.data))
                            ).toString()
                        } else {
                            SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
                        }
                  //  Log.d("DlDetails", decryptedString)
                    val gson = Gson()
                    val mDLServiceResponseModleV1: DLServiceResponseModleV1 = gson.fromJson(decryptedString.toString(), DLServiceResponseModleV1::class.java)

                    dlServiceMYDL_Livedata.postValue(mDLServiceResponseModleV1)
                } catch (erro: Exception)
                {
                    Log.d("DlDetails", erro.localizedMessage)
                    dlServiceMYDL_LivedataError.postValue("Error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?)
            {
                dlServiceMYDL_LivedataError.postValue(t?.message)
            }
        })
    }

    fun getDlDetailsServiceV3(dl: String, dob: String,context: Context) {
        val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
        var UserSessionManager = UserSessionManager(context)
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            DlUtilFields.getRequestParamV1(dl, dob,context,mId,UserSessionManager.getMobileNo()).toString()
        )
        val response = repository.getDlDetails_new(requestBody, currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    val res = response?.body()
                    var decryptedString: String =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(Base64.getDecoder().decode(res?.data))
                            ).toString()
                        } else {
                            SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
                        }
                  //  Log.d("DlDetails", decryptedString)
                    val gson = Gson()
                    val mDLServiceResponseModleV1: DLServiceResponseModleV1 =
                        gson.fromJson(decryptedString.toString(), DLServiceResponseModleV1::class.java)
                    dlServiceMYDL3_Livedata.postValue(mDLServiceResponseModleV1)
                } catch (erro: Exception) {
                    Log.d("DlDetails", erro.localizedMessage)
                    dlServiceMYDL3_LivedataError.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
          //      Log.e("dl_response", "111111116")
                dlServiceMYDL3_LivedataError.postValue(t?.message)
            }
        })
    }


//    fun getDlDetails(dl:String,dob:String)
//    {
//        val requestBody: RequestBody = RequestBody.create(
//            MediaType.parse("application/json"),
//            DlUtilFields.getRequestParam(dl,dob).toString()
//        )
//        val response = repository.getDlDetails(requestBody)
//
//        response.enqueue(object : Callback<DlDetailsResp>{
//            override fun onResponse(call: Call<DlDetailsResp>?, response: Response<DlDetailsResp>?) {
//
//                try {
//                    Log.d("dl_response",response?.body().toString())
//                    dllist.postValue(response?.body()!!)
//
//
//                }
//                catch (erro:Exception)
//                {
//                    errorMessage.postValue("Error")
//
//                }
//                          }
//            override fun onFailure(call: Call<DlDetailsResp>?, t: Throwable?) {
//                errorMessage.postValue(t?.message)
//            }
//        })
//    }


//    fun CreateVirtualDL(id: String, docnumber: String, dob: String,context: Context) {
//        val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
//        var UserSessionManager = UserSessionManager(context)
//        var currentTime: String = System.currentTimeMillis().toString()
//        val requestBody: RequestBody = RequestBody.create(
//            MediaType.parse("application/json"),
//            DlUtilFields.getRequestCreateVirtualDoc(id, docnumber, dob,mId,UserSessionManager.getMobileNo(),UserSessionManager.getCitizenToken()).toString()
//        )
//        val response = repository.createVirtualDoc(requestBody, currentTime)
//
//        response.enqueue(object : Callback<SecurityModle> {
//            override fun onResponse(
//                call: Call<SecurityModle>?,
//                response: Response<SecurityModle>?
//            ) {
//                try {
//                    val res = response?.body()
//                    var decryptedString: String =
//                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
//                            SecurityNexGen.decryptWithAES(
//                                currentTime,
//                                String(Base64.getDecoder().decode(res?.data))
//                            ).toString()
//                        } else {
//                            SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
//                        }
//                  //  Log.d("CreateVirtualDL", decryptedString)
//                    val gson = Gson()
//                    val mCreateVirtualDocModle: CreateVirtualDocModle =
//                        gson.fromJson(decryptedString.toString(), CreateVirtualDocModle::class.java)
//
//                    getCreatVirtualsDLReponse.postValue(mCreateVirtualDocModle)
//
//                } catch (e: Exception) {
//                    e.printStackTrace()
//                    Log.d("CreateVirtualDL-", e.localizedMessage)
//                    virtualDLError.postValue("Error")
//
//                }
//
//            }
//
//            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
//                virtualDLError.postValue(t?.message)
//            }
//        })
//    }


    //dl without dob search --->
    fun getWithoutDOBSearch(dl: String, dob: String?,context: Context) {
        val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
        var UserSessionManager = UserSessionManager(context)
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            DlUtilFields.getRequestParamV1(dl, null,context,mId,UserSessionManager.getMobileNo()).toString()
        )
        val response = repository.dldetailWithOutDob(requestBody, currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    val res = response?.body()
                    var decryptedString: String =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(Base64.getDecoder().decode(res?.data))
                            ).toString()
                        } else {
                            SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
                        }
                  //  Log.d("DOBSearch", decryptedString)
                    val gson = Gson()
                    val mDLWithoutdobModle: DLWithoutdobModel =
                        gson.fromJson(decryptedString.toString(), DLWithoutdobModel::class.java)

                    dl_withoutDOBLiveData.postValue(mDLWithoutdobModle)

                } catch (erro: Exception) {
                    dl_withoutDOBLiveDataError.postValue("Error")
                 //   Log.d("DOBSearch-", erro.toString())

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
           //     Log.e("dl_response", "withOutDobeERROR")

                dl_withoutDOBLiveDataError.postValue(t?.message)
            }
        })
    }


    // dl service with dob -- >
    fun getDlDetailsServiceV4(dl: String, dob: String,context: Context) {
        val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
        var UserSessionManager = UserSessionManager(context)
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            DlUtilFields.getRequestParamV1(dl, dob,context,mId,UserSessionManager.getMobileNo()).toString()
        )
     //   Log.e("Request -> ", DlUtilFields.getRequestParamV1(dl, dob).toString())
        val response = repository.getDlDetails_new(requestBody, currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    val res = response?.body()
                    var decryptedString: String =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(Base64.getDecoder().decode(res?.data))
                            ).toString()
                        } else {
                            SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
                        }
                  //  Log.d("DOBSearch", decryptedString)
                    val gson = Gson()
                    val mDLServiceResponseModleV1: DLServiceResponseModleV1 =
                        gson.fromJson(decryptedString.toString(), DLServiceResponseModleV1::class.java)
                    dlService_LiveV4data.postValue(mDLServiceResponseModleV1)

                } catch (e: Exception) {
                    e.printStackTrace()
                    dlService_LiveV4dataError.postValue("Error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                dlService_LiveV4dataError.postValue(t?.message)
            }
        })
    }


    fun updateDlDoc(docId: String, docType: String, docDob: String,context: Context) {
        val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
        var UserSessionManager = UserSessionManager(context)
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            DlUtilFields.getDlUpdateRequest(docId, docType, docDob,mId,UserSessionManager.getMobileNo(),UserSessionManager.getCitizenToken()).toString()
        )
        val request = repository.updateVirtualDoc(requestBody, currentTime)
        request.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                try {
                    val res = response?.body()
                    var decryptedString: String =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(Base64.getDecoder().decode(res?.data))
                            ).toString()
                        } else {
                            SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
                        }
                  //  Log.d("CreateVirtualDL", decryptedString)
                    val gson = Gson()
                    val mUpdateDocSuccessResponse: UpdateDocSuccessResponse =
                        gson.fromJson(decryptedString.toString(), UpdateDocSuccessResponse::class.java)

                    dlVirtualDocUpdateSuccess.postValue(mUpdateDocSuccessResponse)
                } catch (e: Exception) {
                    dlVirtualDocUpdateError.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                dlVirtualDocUpdateError.postValue("error")
            }

        })

    }




    fun getDlDetailsServiceV12(dl: String, dob: String,context: Context)
    {

        val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
        var UserSessionManager = UserSessionManager(context)
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
                DlUtilFields.getRequestParamV1(dl, dob,context,mId,UserSessionManager.getMobileNo()).toString()
        )
        val response = repository.getDlDetails_new(requestBody, currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                    call: Call<SecurityModle>?,
                    response: Response<SecurityModle>?
            ) {
                try {
                    val res = response?.body()
                    var decryptedString: String =
                            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                                SecurityNexGen.decryptWithAES(
                                        currentTime,
                                        String(Base64.getDecoder().decode(res?.data))
                                ).toString()
                            } else {
                                SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
                            }
                    val gson = Gson()
                    val mDLServiceResponseModleV1: DLServiceResponseModleV1 = gson.fromJson(decryptedString.toString(), DLServiceResponseModleV1::class.java)
                    dlServiceMYDL12_Livedata.postValue(mDLServiceResponseModleV1)
                }
                catch (erro: Exception)
                {
                    Log.d("DlDetails", erro.localizedMessage)
                    dlServiceMYDL12_LivedataError.postValue("Error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?)
            {
                dlServiceMYDL12_LivedataError.postValue(t?.message)
            }
        })
    }




}