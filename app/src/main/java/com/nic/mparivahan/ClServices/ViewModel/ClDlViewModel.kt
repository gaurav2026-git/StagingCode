package com.nic.mparivahan.ClServices.ViewModel

import android.content.Context
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.ClServices.Pojo.GetClPojo
import com.nic.mparivahan.ClServices.Pojo.NewClPojo.NewClPojo
import com.nic.mparivahan.ClServices.Pojo.ServiceSubmitResponse
import com.nic.mparivahan.ClServices.Repository.ClDlRepo
import com.nic.mparivahan.ClServices.Utils.ServiceUtils
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.DLServicesAuth.SarathiApiConstants
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.VahanServices.VahanLog.ApiMonitorLog
import com.nic.mparivahan.dlservices.data.repo.hillpackage.HillTrResponse
import com.nic.mparivahan.dlservices.ui.appcancel.Pojo.CancelAppPojo
import com.nic.mparivahan.dlservices.ui.appcancel.Pojo.DLDetailsForCancelApplPojo
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*


class ClDlViewModel constructor(private val repository: ClDlRepo) : ViewModel() {

    var mGetClPojo = MutableLiveData<GetClPojo>()

    var mServiceSubmitResponse = MutableLiveData<ServiceSubmitResponse>()

    var mHillTrResponse = MutableLiveData<HillTrResponse>()

    var mCancelAppPojo = MutableLiveData<CancelAppPojo>()

    var mDlDetailsForCancelAppPojo = MutableLiveData<DLDetailsForCancelApplPojo>()

    var mNewClPojo = MutableLiveData<NewClPojo>()

    val errorM = MutableLiveData<String>()
    val verifyImage = MutableLiveData<String>()

/*
    fun clVM(cl: String, db: String) {
        val requestBody: RequestBody = RequestBody.create(
            MediaType.parse("application/json"), JSONObject().toString()
        )
        val response = repository.getClRepo(requestBody, cl, db)

        response.enqueue(object : Callback<GetClPojo> {
            override fun onResponse(
                call: Call<GetClPojo>?,
                response: Response<GetClPojo>?
            ) {
                try {

                    mGetClPojo.postValue(response?.body())
                    Log.v("dl_response", response?.body().toString())

                } catch (erro: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<GetClPojo>?, t: Throwable?) {
                //  Log.d("dl_response2","response?.body().toString()")
                errorM.postValue("error")
            }
        })
    }

    fun submitService(
        clState: String, clRto: String, serviceCode: String,
        clNumber: String, dateOfBirth: String
    ) {
        val requestBody: RequestBody = RequestBody.create(
            MediaType.parse("application/json"),
            ServiceUtils.submitService(
                clState,
                clRto,
                serviceCode,
                clNumber,
                dateOfBirth
            ).toString()
        )

        val response = repository.submitClService(requestBody)

        response.enqueue(object : Callback<ServiceSubmitResponse> {
            override fun onResponse(
                call: Call<ServiceSubmitResponse>?,
                response: Response<ServiceSubmitResponse>?
            ) {
                try {
                    mServiceSubmitResponse.postValue(response?.body())
                } catch (erro: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<ServiceSubmitResponse>?, t: Throwable?) {
                errorM.postValue("error")
            }
        })
    }

    fun changeNameService(
        stateCode: String,
        rtoCode: String,
        fName: String,
        mName: String,
        lName: String,
        rfName: String,
        rmName: String,
        rlName: String,
        relationTypeEntry: String,
        fullName: String,
        relFullName: String,
        serviceCode: String,
        dlValue: String,
        dobValue: String
    ) {
        val requestBody: RequestBody = RequestBody.create(
            MediaType.parse("application/json"),
            ServiceUtils.changeNameUtil(
                stateCode,
                rtoCode,
                fName,
                mName,
                lName,
                rfName,
                rmName,
                rlName,
                relationTypeEntry,
                fullName,
                relFullName,
                serviceCode,
                dlValue,
                dobValue
            ).toString()
        )

        val response = repository.submitClService(requestBody)

        response.enqueue(object : Callback<ServiceSubmitResponse> {
            override fun onResponse(
                call: Call<ServiceSubmitResponse>?,
                response: Response<ServiceSubmitResponse>?
            ) {
                try {
                    mServiceSubmitResponse.postValue(response?.body())
                } catch (erro: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<ServiceSubmitResponse>?, t: Throwable?) {
                errorM.postValue("error")
            }
        })
    }

    fun changeAddressCl(
        clState: String,
        clRto: String,
        permHouseNo: String,
        permStreet: String,
        permLocation: String,
        permPinCode: String,
        presHouseNo: String,
        presStreet: String,
        presLocation: String,
        presPinCode: String,
        permDistrict: String,
        permVillageOrTown: String,
        presDistrict: String,
        presVillageOrTown: String,
        permSubDistrict: String,
        presSubDistrict: String,
        serviceCode: String,
        clNumber: String,
        dateOfBirth: String
    ) {
        val requestBody: RequestBody = RequestBody.create(
            MediaType.parse("application/json"),
            ServiceUtils.changeAddUtil(
                clState,
                clRto,
                permHouseNo,
                permStreet,
                permLocation,
                permPinCode,
                presHouseNo,
                presStreet,
                presLocation,
                presPinCode,
                permDistrict,
                permVillageOrTown,
                presDistrict,
                presVillageOrTown,
                permSubDistrict,
                presSubDistrict,
                serviceCode,
                clNumber,
                dateOfBirth
            ).toString()
        )

        val response = repository.submitClService(requestBody)

        response.enqueue(object : Callback<ServiceSubmitResponse> {
            override fun onResponse(
                call: Call<ServiceSubmitResponse>?,
                response: Response<ServiceSubmitResponse>?
            ) {
                try {
                    mServiceSubmitResponse.postValue(response?.body())
                } catch (error: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<ServiceSubmitResponse>?, t: Throwable?) {
                errorM.postValue("error")
            }
        })
    }

    fun getHillValues(stateCode: String) {
        val requestBody: RequestBody = RequestBody.create(
            MediaType.parse("application/json"),
            ServiceUtils.HillValuesRequest(
                stateCode
            ).toString()
        )

        val response = repository.getHillRepo(requestBody)

        response.enqueue(object : Callback<HillTrResponse> {
            override fun onResponse(
                call: Call<HillTrResponse>?,
                response: Response<HillTrResponse>?
            ) {
                try {
                    mHillTrResponse.postValue(response?.body())
                } catch (error: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<HillTrResponse>?, t: Throwable?) {
                errorM.postValue("error")
            }
        })
    }

    fun appCancelModel(appNumber: String, dob: String) {
        val requestBody: RequestBody = RequestBody.create(
            MediaType.parse("application/json"),
            ServiceUtils.appCancelRequest(
                appNumber, dob
            ).toString()
        )

        val response = repository.appCancelRepo(requestBody)

        response.enqueue(object : Callback<CancelAppPojo> {
            override fun onResponse(
                call: Call<CancelAppPojo>?,
                response: Response<CancelAppPojo>?
            ) {
                try {
                    mCancelAppPojo.postValue(response?.body())
                } catch (error: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<CancelAppPojo>?, t: Throwable?) {
                errorM.postValue("error")
            }
        })
    }

    fun getDlDetailsForCancelAppl(appNumber: String, dob: String) {
        val requestBody: RequestBody = RequestBody.create(
            MediaType.parse("application/json"),
            ServiceUtils.dlDetailsForCancelAppl(
                appNumber, dob
            ).toString()
        )

        val response = repository.getDlDetailsForCancelAppl(requestBody)

        response.enqueue(object : Callback<DLDetailsForCancelApplPojo> {
            override fun onResponse(
                call: Call<DLDetailsForCancelApplPojo>,
                response: Response<DLDetailsForCancelApplPojo>
            ) {
                try {
                    mDlDetailsForCancelAppPojo.postValue(response.body())
                } catch (error: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<DLDetailsForCancelApplPojo>, t: Throwable) {
                errorM.postValue("error")
            }
        })
    }

    fun newClModel(
        newclState: String,
        newclRto: String,
        newclPresState: String,
        newclPermState: String,
        newclPresDistrict: String,
        newclPermDistrict: String,
        newclPresSubDistrict: String,
        newclPermSubDistrict: String,
        newclPresHouseNo: String,
        newclPermHouseNo: String,
        newclPresStreet: String,
        newclPermStreet: String,
        newclPresPincode: String,
        newclPermPincode: String,
        newclPresVillageOrTownCode: String,
        newclPermVillageOrTownCode: String,
        newclPresVillageOrTown: String,
        newclPermVillageOrTown: String,
        newclFname: String,
        newclMname: String,
        newclLname: String,
        newclRelation: String,
        newclRFname: String,
        newclRMname: String,
        newclRLname: String,
        newclGender: String,
        newclDateofBirth: String,
        newclEduQ: String,
        newclBlood: String,
        newclMobile: String
    ) {
        val requestBody: RequestBody = RequestBody.create(
            MediaType.parse("application/json"),
            ServiceUtils.newClRequest(
                newclState,
                newclRto,
                newclPresState,
                newclPermState,
                newclPresDistrict,
                newclPermDistrict,
                newclPresSubDistrict,
                newclPermSubDistrict,
                newclPresHouseNo,
                newclPermHouseNo,
                newclPermPincode,
                newclPresStreet,
                newclPermStreet,
                newclPresPincode,
                newclPresVillageOrTownCode,
                newclPermVillageOrTownCode,
                newclPresVillageOrTown,
                newclPermVillageOrTown,
                newclFname,
                newclMname,
                newclLname,
                newclRelation,
                newclRFname,
                newclRMname,
                newclRLname,
                newclGender,
                newclDateofBirth,
                newclEduQ,
                newclBlood,
                newclMobile,
            ).toString()
        )

        val response = repository.newClRepo(requestBody)

        response.enqueue(object : Callback<NewClPojo> {
            override fun onResponse(
                call: Call<NewClPojo>,
                response: Response<NewClPojo>
            ) {
                try {
                    mNewClPojo.postValue(response.body())
                } catch (error: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<NewClPojo>, t: Throwable) {
                errorM.postValue("error")
            }
        })
    }
*/

/*
    fun verifyImageModel(sourceImage: String, targetImage : String) {
        val requestBody: RequestBody = RequestBody.create(
            MediaType.parse("application/json"),
            ServiceUtils.verifyImageUtils(
                sourceImage, targetImage
            ).toString()
        )

        val response = repository.verifyImageRepo(requestBody)

        response.enqueue(object : Callback<String> {
            override fun onResponse(
                call: Call<String>,
                response: Response<String>
            ) {
                try {
                    verifyImage.postValue(response.body())
                } catch (error: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<String>, t: Throwable) {
                errorM.postValue("error")
            }
        })
    }
*/

    fun verifyImageModel(sourceImage: String, targetImage: String) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            ServiceUtils.verifyImageUtils(
                sourceImage, targetImage
            ).toString()
        )

        val currentTime = System.currentTimeMillis().toString()
        val response = repository.verifyImageRepo(requestBody, currentTime)

        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                try {
                    val res = response?.body()
                    var decryptedString =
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
                    Log.d("image_response", decryptedString)
                    verifyImage.postValue(decryptedString)
                } catch (error: Exception) {
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                errorM.postValue("error")
            }
        })
    }

    fun changeAddressCl(context: Context,
        clState: String,
        clRto: String,
        permHouseNo: String,
        permStreet: String,
        permLocation: String,
        permPinCode: String,
        presHouseNo: String,
        presStreet: String,
        presLocation: String,
        presPinCode: String,
        permDistrict: String,
        permVillageOrTown: String,
        presDistrict: String,
        presVillageOrTown: String,
        permSubDistrict: String,
        presSubDistrict: String,
        serviceCode: String,
        clNumber: String,
        dateOfBirth: String
    ) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            ServiceUtils.changeAddUtil(
                clState,
                clRto,
                permHouseNo,
                permStreet,
                permLocation,
                permPinCode,
                presHouseNo,
                presStreet,
                presLocation,
                presPinCode,
                permDistrict,
                permVillageOrTown,
                presDistrict,
                presVillageOrTown,
                permSubDistrict,
                presSubDistrict,
                serviceCode,
                clNumber,
                dateOfBirth
            ).toString()
        )

        val currentTime = System.currentTimeMillis().toString()
        val response = repository.submitClService(requestBody, currentTime)

        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {

                try {

//                    ApiMonitorLog.SaveAPIMonitoringLogs(
//                        context,
//                        Contstant.SARTHI_SERVICE, SarathiApiConstants.getCLOnServices,
//                        response!!.code().toString(), response.message().toString()
//                    )

                    val res = response?.body()
                    var decryptedString =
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
                    Log.d("submit_response", decryptedString)
                    val gson = Gson()
                    val serviceSubmitResponse: ServiceSubmitResponse =
                        gson.fromJson(
                            decryptedString,
                            ServiceSubmitResponse::class.java
                        )

                    Log.d("response", response?.body().toString())
                    mServiceSubmitResponse.postValue(serviceSubmitResponse)
                } catch (error: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorM.postValue("error")
                ApiMonitorLog.SaveAPIMonitoringLogs(context,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.getCLOnServices,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )

            }
        })
    }

    fun newClModel(
        context: Context,
        newclState: String,
        newclRto: String,
        newclPresState: String,
        newclPermState: String,
        newclPresDistrict: String,
        newclPermDistrict: String,
        newclPresSubDistrict: String,
        newclPermSubDistrict: String,
        newclPresHouseNo: String,
        newclPermHouseNo: String,
        newclPresStreet: String,
        newclPermStreet: String,
        newclPresPincode: String,
        newclPermPincode: String,
        newclPresVillageOrTownCode: String,
        newclPermVillageOrTownCode: String,
        newclPresVillageOrTown: String,
        newclPermVillageOrTown: String,
        newclFname: String,
        newclMname: String,
        newclLname: String,
        newclRelation: String,
        newclRFname: String,
        newclRMname: String,
        newclRLname: String,
        newclGender: String,
        newclDateofBirth: String,
        newclEduQ: String,
        newclBlood: String,
        newclMobile: String
    ) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            ServiceUtils.newClRequest(
                newclState,
                newclRto,
                newclPresState,
                newclPermState,
                newclPresDistrict,
                newclPermDistrict,
                newclPresSubDistrict,
                newclPermSubDistrict,
                newclPresHouseNo,
                newclPermHouseNo,
                newclPermPincode,
                newclPresStreet,
                newclPermStreet,
                newclPresPincode,
                newclPresVillageOrTownCode,
                newclPermVillageOrTownCode,
                newclPresVillageOrTown,
                newclPermVillageOrTown,
                newclFname,
                newclMname,
                newclLname,
                newclRelation,
                newclRFname,
                newclRMname,
                newclRLname,
                newclGender,
                newclDateofBirth,
                newclEduQ,
                newclBlood,
                newclMobile,
            ).toString()
        )

        val currentTime = System.currentTimeMillis().toString()
        val response = repository.newClRepo(requestBody, currentTime)

        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {

                try {

                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        Contstant.SARTHI_SERVICE, SarathiApiConstants.newCL,
                        response!!.code().toString(), response.message().toString()
                    )

                    val res = response?.body()
                    var decryptedString =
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
                    Log.d("submit_response", decryptedString)
                    val gson = Gson()
                    val newClPojo: NewClPojo =
                        gson.fromJson(
                            decryptedString,
                            NewClPojo::class.java
                        )
                    Log.d("response", response?.body().toString())
                    mNewClPojo.postValue(newClPojo)
                } catch (error: Exception) {
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorM.postValue("error")
                ApiMonitorLog.SaveAPIMonitoringLogs(context,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.newCL,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )

            }
        })
    }

    fun appCancelModel(
        context: Context,
        appNumber: String, dob: String
    ) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            ServiceUtils.appCancelRequest(
                appNumber, dob
            ).toString()
        )

        val currentTime = System.currentTimeMillis().toString()
        val response = repository.appCancelRepo(requestBody, currentTime)

        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {

                try {

                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        Contstant.SARTHI_SERVICE, SarathiApiConstants.cancelLLAppMob,
                        response!!.code().toString(), response.message().toString()
                    )

                    val res = response?.body()
                    var decryptedString =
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
                    val cancelAppPojo: CancelAppPojo =
                        gson.fromJson(
                            decryptedString,
                            CancelAppPojo::class.java
                        )
                    Log.d("response", response?.body().toString())
                    mCancelAppPojo.postValue(cancelAppPojo)
                } catch (error: Exception) {
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorM.postValue("error")
                ApiMonitorLog.SaveAPIMonitoringLogs(context,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.cancelLLAppMob,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )

            }
        })

    }

    fun getHillValues(context: Context,
        stateCode: String
    ) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            ServiceUtils.HillValuesRequest(
                stateCode
            ).toString()
        )

        val currentTime = System.currentTimeMillis().toString()
        val response = repository.getHillRepo(requestBody, currentTime)

        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {

                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        Contstant.SARTHI_SERVICE, SarathiApiConstants.getHZHillDrivingSchoolsForST,
                        response!!.code().toString(), response.message().toString()
                    )

                    val res = response?.body()
                    var decryptedString =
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
                    Log.d("Response", decryptedString)
                    val gson = Gson()
                    val hillTrResponse: HillTrResponse =
                        gson.fromJson(
                            decryptedString.toString(),
                            HillTrResponse::class.java
                        )

                    Log.d("response", response?.body().toString())
                    mHillTrResponse.postValue(hillTrResponse)
                } catch (error: Exception) {
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorM.postValue("error")
                ApiMonitorLog.SaveAPIMonitoringLogs(context,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.getHZHillDrivingSchoolsForST,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )

            }
        })
    }

    fun submitService(context: Context,
        clState: String, clRto: String, serviceCode: String,
        clNumber: String, dateOfBirth: String
    ) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            ServiceUtils.submitService(
                clState,
                clRto,
                serviceCode,
                clNumber,
                dateOfBirth
            ).toString()
        )

        val currentTime = System.currentTimeMillis().toString()
        val response = repository.submitClService(requestBody, currentTime)

        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {

                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        Contstant.SARTHI_SERVICE, SarathiApiConstants.getCLOnServices,
                        response!!.code().toString(), response.message().toString()
                    )

                    val res = response?.body()
                    var decryptedString =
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
                    Log.d("submit_response", decryptedString)
                    val gson = Gson()
                    val serviceSubmitResponse: ServiceSubmitResponse =
                        gson.fromJson(
                            decryptedString,
                            ServiceSubmitResponse::class.java
                        )

                    Log.d("response", response?.body().toString())
                    mServiceSubmitResponse.postValue(serviceSubmitResponse)
                } catch (error: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorM.postValue("error")
                ApiMonitorLog.SaveAPIMonitoringLogs(context,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.getCLOnServices,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )

            }
        })
    }

    fun changeNameService(
        context: Context,
        stateCode: String,
        rtoCode: String,
        fName: String,
        mName: String,
        lName: String,
        rfName: String,
        rmName: String,
        rlName: String,
        relationTypeEntry: String,
        fullName: String,
        relFullName: String,
        serviceCode: String,
        dlValue: String,
        dobValue: String
    ) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            ServiceUtils.changeNameUtil(
                stateCode,
                rtoCode,
                fName,
                mName,
                lName,
                rfName,
                rmName,
                rlName,
                relationTypeEntry,
                fullName,
                relFullName,
                serviceCode,
                dlValue,
                dobValue
            ).toString()
        )

        val currentTime = System.currentTimeMillis().toString()
        val response = repository.submitClService(requestBody, currentTime)

        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {

                try {

                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        Contstant.SARTHI_SERVICE, SarathiApiConstants.getCLOnServices,
                        response!!.code().toString(), response.message().toString()
                    )

                    val res = response?.body()
                    var decryptedString =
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
                    Log.d("submit_response", decryptedString)
                    val gson = Gson()
                    val serviceSubmitResponse: ServiceSubmitResponse =
                        gson.fromJson(
                            decryptedString,
                            ServiceSubmitResponse::class.java
                        )

                    Log.d("response", response?.body().toString())
                    mServiceSubmitResponse.postValue(serviceSubmitResponse)
                } catch (error: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorM.postValue("error")
                ApiMonitorLog.SaveAPIMonitoringLogs(context,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.getCLOnServices,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )

            }
        })
    }

    fun getDlDetailsForCancelAppl(context: Context,
                                  appNumber: String, dob: String) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            ServiceUtils.dlDetailsForCancelAppl(
                appNumber, dob
            ).toString()
        )

        val currentTime = System.currentTimeMillis().toString()
        val response = repository.getDlDetailsForCancelAppl(requestBody, currentTime)

        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {

                try {

                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        Contstant.SARTHI_SERVICE, SarathiApiConstants.getLLdetails,
                        response!!.code().toString(), response.message().toString()
                    )

                    val res = response?.body()
                    var decryptedString =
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
                    Log.d("submit_response", decryptedString)
                    val gson = Gson()
                    val dLDetailsForCancelApplPojo: DLDetailsForCancelApplPojo =
                        gson.fromJson(
                            decryptedString,
                            DLDetailsForCancelApplPojo::class.java
                        )

                    Log.d("response", response?.body().toString())
                    mDlDetailsForCancelAppPojo.postValue(dLDetailsForCancelApplPojo)

                } catch (error: Exception) {
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorM.postValue("error")
                ApiMonitorLog.SaveAPIMonitoringLogs(context,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.getLLdetails,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )

            }
        })
    }

    fun clVM(context: Context, clNumber: String, dob: String) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            ServiceUtils.getClData(
                clNumber,
                dob,
            ).toString()
        )

        val currentTime = System.currentTimeMillis().toString()
        val response = repository.getCLData(requestBody, currentTime)


        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {

                try {

                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        Contstant.SARTHI_SERVICE, SarathiApiConstants.getCLData,
                        response!!.code().toString(), response.message().toString()
                    )

                    val res = response?.body()
                    var decryptedString =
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
                    Log.d("submit_response", decryptedString)
                    val gson = Gson()
                    val getClPojo: GetClPojo =
                        gson.fromJson(
                            decryptedString,
                            GetClPojo::class.java
                        )

                    Log.d("response", response?.body().toString())
                    mGetClPojo.postValue(getClPojo)

                } catch (error: Exception) {
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorM.postValue("error")
                ApiMonitorLog.SaveAPIMonitoringLogs(context,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.getCLData,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )

            }
        })
    }
}