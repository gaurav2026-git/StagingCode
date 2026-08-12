package com.nic.mparivahan.RC.ViewModel

import android.content.Context
import android.provider.Settings
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Account.Model.GetCitizenDetails
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.Dl.Model.DlDetailsResp
import com.nic.mparivahan.RC.Model.CreateVirtualDocModle
import com.nic.mparivahan.RC.Model.GetSharedRecivedDoc
import com.nic.mparivahan.RC.Model.GetVirtualDocDetails
import com.nic.mparivahan.RC.Model.MyRcDeletResponse
import com.nic.mparivahan.RC.Model.RcModelsDet
import com.nic.mparivahan.RC.Model.SharedDocModle
import com.nic.mparivahan.RC.Model.SharedRcDeletResponse
import com.nic.mparivahan.RC.Model.ValidateRcSuccess
import com.nic.mparivahan.RC.RcUtils.RcUtilFields
import com.nic.mparivahan.RC.Repository.RcRepository
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.Session.UserSessionManager
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.Base64

class RcViewModel constructor(private val repository: RcRepository) : ViewModel() {

    var rclist = MutableLiveData<RcModelsDet>()
    var errorMessage = MutableLiveData<String>()

    var validateRcSucessLiveData = MutableLiveData<ValidateRcSuccess>()
    var validateRcSucessLiveDataError = MutableLiveData<String>()

    var getCreatVirtualsRcReponse = MutableLiveData<CreateVirtualDocModle>()
    var virtualRcError = MutableLiveData<String>()


    val getCitizenDetails_livedata = MutableLiveData<GetCitizenDetails>()
    val getCitizenDetails_error = MutableLiveData<String>()


    val getSharedDocResponse = MutableLiveData<SharedDocModle>()
    val getSharedDocResponse_error = MutableLiveData<String>()


    val getShareRecivedDoc = MutableLiveData<GetSharedRecivedDoc>()
    val getShareRecivedDoc_error = MutableLiveData<String>()

    val getRecivedDoc = MutableLiveData<GetSharedRecivedDoc>()
    val getRecivedDoc_error = MutableLiveData<String>()

    val getSharedRcDeletedResponse = MutableLiveData<SharedRcDeletResponse>()
    val getSharedRcDeletedResponseError = MutableLiveData<String>()

    val getReceivedRcDeletedResponse = MutableLiveData<SharedRcDeletResponse>()
    val getReceivedRcDeletedResponseError = MutableLiveData<String>()

    val getVirtualDocResult = MutableLiveData<GetVirtualDocDetails>()
    val getVirtualDocResultError = MutableLiveData<String>()


    val getMyRcdeletResponse = MutableLiveData<MyRcDeletResponse>()
    val getMyRcdeletResponseError = MutableLiveData<String>()


    val getMyDLdeletResponse = MutableLiveData<MyRcDeletResponse>()
    val getMyDLdeletResponseError = MutableLiveData<String>()

    val updateVirtualDocSuccess = MutableLiveData<MyRcDeletResponse>()
    val updateVirtualDocError = MutableLiveData<String>()

    var dllist = MutableLiveData<DlDetailsResp>()
    val dllist_error = MutableLiveData<String>()

    var UpdateRC = MutableLiveData<RcModelsDet>()
    var UpdateRCError = MutableLiveData<String>()

    var AlertRC = MutableLiveData<RcModelsDet>()
    var AlertRCError = MutableLiveData<String>()

    val getMyDLdeletAlertResponse = MutableLiveData<MyRcDeletResponse>()
    val getMyDLdeletAlertResponseError = MutableLiveData<String>()

    fun getRcDetails(mString: String, user_id: String, con: Context) {
        val mId = Settings.Secure.getString(con.contentResolver, Settings.Secure.ANDROID_ID)
        var UserSessionManager = UserSessionManager(con)
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            RcUtilFields.getRequestParam(
                mString,
                user_id,
                mId,
                UserSessionManager.getMobileNo(),
                UserSessionManager.getCitizenToken()
            ).toString()
        )
        val response = repository.getRcValues(requestBody, currentTime)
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
                    val mRcModelsDet: RcModelsDet =
                        gson.fromJson(decryptedString.toString(), RcModelsDet::class.java)
                    rclist.postValue(mRcModelsDet)
                } catch (e: Exception) {
                    errorMessage.postValue("Error")
                }

            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorMessage.postValue(t?.message)
            }
        })
    }

    // methord for validate RC - -->
    fun doRcValidate(
        mString: String,
        user_id: String,
        chass: String,
        engin_no: String,
        con: Context,
        type: String
    ) {
        val mId = Settings.Secure.getString(con.contentResolver, Settings.Secure.ANDROID_ID)
        var UserSessionManager = UserSessionManager(con)
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            RcUtilFields.geValidateRcParam(
                mString,
                user_id,
                chass,
                engin_no,
                mId,
                UserSessionManager.getMobileNo().toString(),
                type,
                UserSessionManager.getCitizenToken()
            ).toString()
        )
        val response = repository.validateRc(requestBody, currentTime)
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
                    val mValidateRcSuccess: ValidateRcSuccess =
                        gson.fromJson(decryptedString.toString(), ValidateRcSuccess::class.java)

                    validateRcSucessLiveData.postValue(mValidateRcSuccess)
                } catch (e: Exception) {
                    validateRcSucessLiveDataError.postValue("Error")
                }

            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                validateRcSucessLiveDataError.postValue(t?.message)
            }
        })
    }

    //   UpdateVirtualRC
    /*
        fun doUpdatelRC(recordId: String, docId: String) {

            var currentTime: String = System.currentTimeMillis().toString()

            val requestBody: RequestBody = RequestBody.create(
                "application/json".toMediaTypeOrNull(),
                RcUtilFields.getReqUpdateRC(recordId, docId).toString()
            )

            val response = repository.UpdateVirtualRC(requestBody, currentTime)

            response.enqueue(object : Callback<SecurityModle> {
                override fun onResponse(call: Call<SecurityModle>?, response: Response<SecurityModle>?) {

                    try {
                        val res = response?.body()
                        var decryptedString: String =
                            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {

                                SecurityNexGen.decryptWithAES(
                                    currentTime,
                                    String(Base64.getDecoder().decode(res?.data))
                                ).toString()
                            } else {
                                TODO("VERSION.SDK_INT < O")
                            }
                        Log.d("napix-update-rc-dec", decryptedString.toString())
                        val gson = Gson()
                        val mRcModelsDet: RcModelsDet =
                            gson.fromJson(decryptedString.toString(), RcModelsDet::class.java)

                        UpdateRC.postValue(mRcModelsDet)
                    } catch (e: Exception) {
                        Log.d("napix-update-rc-",e.localizedMessage)
                        UpdateRCError.postValue("Error")
                    }

                }

                override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                    UpdateRCError.postValue(t?.message)
                }
            })
        }
    */

    fun doUpdatelRC(recordId: String, docId: String, con: Context) {
        val mId = Settings.Secure.getString(con.contentResolver, Settings.Secure.ANDROID_ID)
        var UserSessionManager = UserSessionManager(con)

        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            RcUtilFields.getReqUpdateRC(
                recordId,
                docId,
                mId,
                UserSessionManager.getMobileNo().toString(),
                UserSessionManager.getCitizenToken()
            ).toString()
        )

        val response = repository.UpdateVirtualRC(requestBody, currentTime)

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
                    //   Log.e("napix-update-rc-dec", decryptedString.toString())
                    val gson = Gson()
                    val mRcModelsDet: RcModelsDet =
                        gson.fromJson(decryptedString.toString(), RcModelsDet::class.java)

                    UpdateRC.postValue(mRcModelsDet)
                } catch (e: Exception) {
                    UpdateRCError.postValue("Error")
                }

            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                UpdateRCError.postValue(t?.message)
            }
        })
    }

    //update alert doc --
    fun doAlertRC(rc: String, con: Context) {
        val mId = Settings.Secure.getString(con.contentResolver, Settings.Secure.ANDROID_ID)
        var UserSessionManager = UserSessionManager(con)
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            RcUtilFields.getRequestParam(
                rc,
                UserSessionManager.getID(),
                mId,
                UserSessionManager.getMobileNo(),
                UserSessionManager.getCitizenToken()
            ).toString()
        )
        val response = repository.getRcValues(requestBody, currentTime)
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
                    val mRcModelsDet: RcModelsDet =
                        gson.fromJson(decryptedString.toString(), RcModelsDet::class.java)
                    AlertRC.postValue(mRcModelsDet)
                } catch (e: Exception) {
                    AlertRCError.postValue("Error")
                }

            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                AlertRCError.postValue(t?.message)
            }
        })
    }


    //methord for get the response for virtualRc -- >
//    fun CreateVirtualRc(id: String, docnumber: String, con: Context)
//    {
//        val mId = Settings.Secure.getString(con.contentResolver, Settings.Secure.ANDROID_ID)
//        var UserSessionManager = UserSessionManager(con)
//        var currentTime: String = System.currentTimeMillis().toString()
//        val requestBody: RequestBody = RequestBody.create(
//            MediaType.parse("application/json"),
//            RcUtilFields.getRequestCreateVirtualDoc(id, docnumber,mId,UserSessionManager.getMobileNo().toString(),UserSessionManager.getCitizenToken()).toString()
//        )
//        val response = repository.createVirtualDoc(requestBody, currentTime)
//
//        response.enqueue(object : Callback<SecurityModle> {
//            override fun onResponse(
//                call: Call<SecurityModle>?,
//                response: Response<SecurityModle>?
//            ) {
//
//                try {
//                    val res = response?.body()
//                    var decryptedString: String =
//                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
//
//                            SecurityNexGen.decryptWithAES(
//                                currentTime,
//                                String(Base64.getDecoder().decode(res?.data))
//                            ).toString()
//                        } else {
//                            SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
//                        }
//                  //  Log.d("CreateVirtualRc", decryptedString)
//                    val gson = Gson()
//                    val mCreateVirtualDocModle: CreateVirtualDocModle =
//                        gson.fromJson(decryptedString.toString(), CreateVirtualDocModle::class.java)
//
//                    getCreatVirtualsRcReponse.postValue(mCreateVirtualDocModle)
//
//                } catch (e: Exception) {
//                    virtualRcError.postValue("Error")
//                    Log.d("CreateVirtualRc-", e.localizedMessage)
//                }
//
//            }
//
//            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
//                virtualRcError.postValue(t?.message)
//            }
//        })
//    }


    fun getCitizendetails(mobile_no: String, context: Context) {
        val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)

        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtilityUserAccout.getCitizenDetailsRequestParam(mobile_no, mId).toString()
        )
        val res = repository.getUserDetails(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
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
                    //  Log.d("Cit_det_dec", decryptedString)
                    val gson = Gson()
                    val getCitizenDetails: GetCitizenDetails =
                        gson.fromJson(decryptedString.toString(), GetCitizenDetails::class.java)
                    getCitizenDetails_livedata.postValue(getCitizenDetails)

//                    getCitizenDetails_livedata.postValue(response?.body()!!)
                } catch (ERROR: Exception) {
                    getCitizenDetails_error.postValue("error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                getCitizenDetails_error.postValue(t?.toString())
            }
        })
    }


    fun sendRequestForSharedDoc(
        citizenId: String,
        docnumber: String,
        shared_id: String,
        shared_days: String, con: Context
    ) {
        val mId = Settings.Secure.getString(con.contentResolver, Settings.Secure.ANDROID_ID)
        var userSession = UserSessionManager(con)
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            RcUtilFields.getRequestSharedDoc(
                citizenId,
                docnumber,
                shared_id,
                shared_days,
                mId,
                userSession.getMobileNo(),
                userSession.getCitizenToken()
            )
                .toString()
        )
        val res = repository.sharedDoc(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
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
                    // Log.d("SharedDoc", decryptedString)
                    val gson = Gson()
                    val mSharedDocModle: SharedDocModle =
                        gson.fromJson(decryptedString.toString(), SharedDocModle::class.java)

                    getSharedDocResponse.postValue(mSharedDocModle)

                } catch (ERROR: Exception) {
                    Log.d("SharedDoc-", ERROR.localizedMessage)
                    getSharedDocResponse_error.postValue("error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                getSharedDocResponse_error.postValue(t?.toString())
            }
        })
    }


    //get Shared Doc -- >

    fun getSharedRecivedDocResponse(citizenId: String, con: Context) {

        val mId = Settings.Secure.getString(con.contentResolver, Settings.Secure.ANDROID_ID)
        var userSession = UserSessionManager(con)

        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            RcUtilFields.getSharedReciveRequect(
                citizenId,
                mId,
                userSession.getMobileNo(),
                userSession.getCitizenToken()
            ).toString()
        )
        val res = repository.getSharedDoc(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
//                    getShareRecivedDoc.postValue(response?.body()!!)
                    val res = response?.body()
                    var decryptedString: String =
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
                    //   Log.d("Cit_det_dec", decryptedString)
                    val gson = Gson()
                    val mGetSharedRecivedDoc: GetSharedRecivedDoc =
                        gson.fromJson(decryptedString.toString(), GetSharedRecivedDoc::class.java)
                    getShareRecivedDoc.postValue(mGetSharedRecivedDoc)
                } catch (ERROR: Exception) {
                    getShareRecivedDoc_error.postValue("error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                getShareRecivedDoc_error.postValue(t?.toString())
            }
        })
    }


    //for recived RC -->
    fun getRecivedRc(citizenId: String, con: Context) {
        val mId = Settings.Secure.getString(con.contentResolver, Settings.Secure.ANDROID_ID)
        var userSession = UserSessionManager(con)
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            RcUtilFields.getSharedReciveRequect(
                citizenId,
                mId,
                userSession.getMobileNo(),
                userSession.getCitizenToken()
            ).toString()
        )
        val res = repository.getSharedDoc(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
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
                    //   Log.d("RecivedRc", decryptedString)
                    val gson = Gson()
                    val mGetSharedRecivedDoc: GetSharedRecivedDoc =
                        gson.fromJson(decryptedString.toString(), GetSharedRecivedDoc::class.java)

                    getRecivedDoc.postValue(mGetSharedRecivedDoc)

                } catch (ERROR: Exception) {
                    Log.d("RecivedRc", ERROR.localizedMessage)
                    getRecivedDoc_error.postValue("error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                getRecivedDoc_error.postValue(t?.toString())
            }
        })
    }

    // For delet the shared Rc -- >
    fun deletSharedRc(shared_id: String, Citizen_id: String, con: Context) {
        val mId = Settings.Secure.getString(con.contentResolver, Settings.Secure.ANDROID_ID)
        var userSession = UserSessionManager(con)
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            RcUtilFields.getSharedDeletedRequest(
                shared_id,
                Citizen_id,
                mId,
                userSession.getMobileNo(),
                userSession.getCitizenToken()
            ).toString()
        )
        val res = repository.deletSharedDoc(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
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
                    //  Log.d("deletSharedRc", decryptedString)
                    val gson = Gson()
                    val mSharedRcDeletResponse: SharedRcDeletResponse =
                        gson.fromJson(decryptedString.toString(), SharedRcDeletResponse::class.java)

                    getSharedRcDeletedResponse.postValue(mSharedRcDeletResponse)

                } catch (ERROR: Exception) {
                    getSharedRcDeletedResponseError.postValue("error")
                    Log.d("deletSharedRc-", ERROR.localizedMessage)

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                getSharedRcDeletedResponseError.postValue(t?.toString())
            }
        })
    }


    //delet Received RC --

    fun deletReceivedRc(shared_id: String, Citizen_id: String, con: Context) {
        val mId = Settings.Secure.getString(con.contentResolver, Settings.Secure.ANDROID_ID)
        var userSession = UserSessionManager(con)
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            RcUtilFields.getSharedDeletedRequest(
                shared_id,
                Citizen_id,
                mId,
                userSession.getMobileNo(),
                userSession.getCitizenToken()
            ).toString()
        )
        val res = repository.deletSharedDoc(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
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
                    //  Log.d("deletSharedRc", decryptedString)
                    val gson = Gson()
                    val mSharedRcDeletResponse: SharedRcDeletResponse =
                        gson.fromJson(decryptedString.toString(), SharedRcDeletResponse::class.java)

                    getReceivedRcDeletedResponse.postValue(mSharedRcDeletResponse)

                } catch (ERROR: Exception) {
                    getReceivedRcDeletedResponseError.postValue("error")
                    Log.d("deletSharedRc-", ERROR.localizedMessage)

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                getReceivedRcDeletedResponseError.postValue(t?.toString())
            }
        })
    }


    //FOR Getting the virtual doc details-->
    fun getVirtualRcDetails(citizenId: String, con: Context) {

        val mId = Settings.Secure.getString(con.contentResolver, Settings.Secure.ANDROID_ID)
        var userSession = UserSessionManager(con)
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtilityUserAccout.getCitizenId(
                citizenId,
                mId,
                userSession.getMobileNo(),
                userSession.getCitizenToken()
            ).toString()
        )
        val res = repository.getVirtualDocDetails(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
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
                    //   Log.d("VirtualRcDetails", decryptedString)
                    val gson = Gson()
                    val mGetVirtualDocDetails: GetVirtualDocDetails =
                        gson.fromJson(decryptedString.toString(), GetVirtualDocDetails::class.java)
                    getVirtualDocResult.postValue(mGetVirtualDocDetails)

                } catch (ERROR: Exception) {
                    Log.d("VirtualRcDetails-", ERROR.localizedMessage)
                    getVirtualDocResultError.postValue("error-->")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                //  Log.e("eRRO", t?.message.toString())
                getVirtualDocResultError.postValue(t?.toString())
            }
        })
    }


    // for delet the My Virtual Rc
    fun deletMYRc(doc_id: String, con: Context) {
        val mId = Settings.Secure.getString(con.contentResolver, Settings.Secure.ANDROID_ID)
        var userSession = UserSessionManager(con)
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            RcUtilFields.getMyRcDeletRequestParam(
                doc_id,
                mId,
                userSession.getMobileNo(),
                userSession.getID(),
                "RC",
                userSession.getCitizenToken()
            ).toString()
        )
        val res = repository.deletMyDoc(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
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
                    //  Log.d("VirtualRcDetails", decryptedString)
                    val gson = Gson()
                    val mMyRcDeletResponse: MyRcDeletResponse =
                        gson.fromJson(decryptedString.toString(), MyRcDeletResponse::class.java)

                    getMyRcdeletResponse.postValue(mMyRcDeletResponse)

                } catch (ERROR: Exception) {
                    getMyRcdeletResponseError.postValue("error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                getMyRcdeletResponseError.postValue(t?.toString())
            }
        })
    }


    fun deletMYDL(doc_id: String, con: Context) {

        val mId = Settings.Secure.getString(con.contentResolver, Settings.Secure.ANDROID_ID)
        var userSession = UserSessionManager(con)
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            RcUtilFields.getMyRcDeletRequestParam(
                doc_id,
                mId,
                userSession.getMobileNo(),
                userSession.getID(),
                "DL",
                userSession.getCitizenToken()
            ).toString()
        )
        val res = repository.deletMyDoc(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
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
                    //   Log.d("RcDelete", decryptedString)
                    val gson = Gson()
                    val mMyRcDeletResponse: MyRcDeletResponse =
                        gson.fromJson(decryptedString.toString(), MyRcDeletResponse::class.java)

                    getMyDLdeletResponse.postValue(mMyRcDeletResponse)

                } catch (ERROR: Exception) {
                    getMyDLdeletResponseError.postValue("error")
                    Log.d("RcDelete-", ERROR.localizedMessage)

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                getMyDLdeletResponseError.postValue(t?.toString())
            }
        })
    }


    fun deletMYDLAlert(doc_id: String, con: Context) {

        val mId = Settings.Secure.getString(con.contentResolver, Settings.Secure.ANDROID_ID)
        var userSession = UserSessionManager(con)
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            RcUtilFields.getMyRcDeletRequestParam(
                doc_id,
                mId,
                userSession.getMobileNo(),
                userSession.getID(),
                "DL",
                userSession.getCitizenToken()
            ).toString()
        )
        val res = repository.deletMyDoc(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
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
                    //   Log.d("RcDelete", decryptedString)
                    val gson = Gson()
                    val mMyRcDeletResponse: MyRcDeletResponse =
                        gson.fromJson(decryptedString.toString(), MyRcDeletResponse::class.java)

                    getMyDLdeletAlertResponse.postValue(mMyRcDeletResponse)
                } catch (ERROR: Exception) {
                    getMyDLdeletAlertResponseError.postValue("error")
                    Log.d("RcDelete-", ERROR.localizedMessage)

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                getMyDLdeletAlertResponseError.postValue(t?.toString())
            }
        })
    }


    //for update the virtual Rc Doc -- >
    fun update_virtualRcDoc(doc_id: String, docType: String, con: Context) {
        val mId = Settings.Secure.getString(con.contentResolver, Settings.Secure.ANDROID_ID)
        var userSession = UserSessionManager(con)
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            RcUtilFields.getParamVirtualDoc(
                doc_id,
                docType,
                mId,
                userSession.getMobileNo(),
                userSession.getCitizenToken(),
                userSession.getID()
            ).toString()
        )
        val res = repository.updateVirtualDoc(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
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
                    val mMyRcDeletResponse: MyRcDeletResponse =
                        gson.fromJson(decryptedString.toString(), MyRcDeletResponse::class.java)

                    updateVirtualDocSuccess.postValue(mMyRcDeletResponse)
                } catch (ERROR: Exception) {
                    updateVirtualDocError.postValue("error")
                    Log.d("virtualRcDoc", ERROR.localizedMessage)

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                updateVirtualDocError.postValue(t?.toString())
            }
        })
    }

// for Rec -Case --

    fun doReceiveRC(recordId: String, docId: String, con: Context) {
        val mId = Settings.Secure.getString(con.contentResolver, Settings.Secure.ANDROID_ID)
        var UserSessionManager = UserSessionManager(con)

        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            RcUtilFields.getReceiceRC(
                recordId,
                docId,
                mId,
                UserSessionManager.getMobileNo().toString(),
                UserSessionManager.getCitizenToken(),
                UserSessionManager.getID()
            ).toString()
        )

        val response = repository.UpdateVirtualRC(requestBody, currentTime)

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
                    //Log.d("napix-update-rc-dec", decryptedString.toString())
                    val gson = Gson()
                    val mRcModelsDet: RcModelsDet =
                        gson.fromJson(decryptedString.toString(), RcModelsDet::class.java)

                    UpdateRC.postValue(mRcModelsDet)
                } catch (e: Exception) {
                    //  Log.d("napix-update-rc-",e.localizedMessage)
                    UpdateRCError.postValue("Error")
                }

            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                UpdateRCError.postValue(t?.message)
            }
        })
    }


}

