package com.nic.mparivahan.ProfileDetails.ViewModel

import android.content.Context
import android.provider.Settings
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.ProfileDetails.JavaModek.Root
import com.nic.mparivahan.ProfileDetails.Model.FetchProfileImgResponseModel
import com.nic.mparivahan.ProfileDetails.Model.SaveProfileModel
import com.nic.mparivahan.ProfileDetails.Model.UpdateCitizenProfile
import com.nic.mparivahan.ProfileDetails.Model.UploadProfileImgResponseModel
import com.nic.mparivahan.ProfileDetails.ModleRef.profiledetails
import com.nic.mparivahan.ProfileDetails.ProfileUtils.ProfileUtilsFields
import com.nic.mparivahan.ProfileDetails.Repository.UserBloodRepository
import com.nic.mparivahan.ProfileDetails.StateUpdate.StateUpdateResponse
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


class UserBloodViewModel constructor(private val repository: UserBloodRepository) : ViewModel() {

    var mBloodGroupModel = MutableLiveData<Root>()
    var mBloodError = MutableLiveData<String>()

    var mgetCitizenProfile = MutableLiveData<profiledetails>()

    var mSaveProfileModel = MutableLiveData<SaveProfileModel>()
    var updateCitizenProfile = MutableLiveData<UpdateCitizenProfile>()
    var errorMessage = MutableLiveData<String>()
    var mPinSaveStatus = MutableLiveData<Int>()


    var uploadProfileImgResponse = MutableLiveData<UploadProfileImgResponseModel>()
    var errorUploadProfileImgResponse = MutableLiveData<String>()

    var fetchProfileImgResponse = MutableLiveData<FetchProfileImgResponseModel>()
    var errorFetchProfileImgResponse = MutableLiveData<String>()

    var updateStateVM = MutableLiveData<StateUpdateResponse>()
    var updateProfileError = MutableLiveData<String>()

    fun getUserBloodDetails() {

        var currentTime: String  = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            ProfileUtilsFields.getBloodMasterRequestParam().toString()
        )
        val response = repository.getBloodDetails(requestBody,currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {

                try
                {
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
                    val Root: Root =
                            gson.fromJson(decryptedString.toString(), Root::class.java)


                    mBloodGroupModel.postValue(Root)

                } catch (erro: Exception) {
                    mBloodError.postValue("Error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                mBloodError.postValue(t?.message)
            }
        })
    }

    fun saveUserProfile(
        userDob: String, userHeight: Int, userWeight: Int,
        userId: Int, userBlood: String, userGender: String
    ) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            ProfileUtilsFields.profileRequestParams(
                userDob, userHeight, userWeight, userId,
                userBlood, userGender
            ).toString()
        )
        var currentTime: String  =System.currentTimeMillis().toString()

        val response = repository.saveProfileDetails(requestBody,currentTime)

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
                    val SaveProfileModel: SaveProfileModel =
                            gson.fromJson(decryptedString.toString(), SaveProfileModel::class.java)

                    mSaveProfileModel.postValue(SaveProfileModel)
                } catch (erro: Exception) {
                    errorMessage.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorMessage.postValue(t?.message)
            }
        })
    }

    fun updateProfile(
        cpRecordId: Long, cpCtzId: Long, cpBloodGrp: String, cpDob: String,
        cpGender: String, cpHeight: Int, cpWeight: Int
    ) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            ProfileUtilsFields.updateRequestParams(
                cpRecordId, cpCtzId, cpBloodGrp, cpDob,
                cpGender, cpHeight, cpWeight
            ).toString()
        )
        var currentTime: String  = System.currentTimeMillis().toString()
        val response = repository.updateCitizenProfile(requestBody,currentTime)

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
                    val UpdateCitizenProfile: UpdateCitizenProfile =
                            gson.fromJson(decryptedString.toString(), UpdateCitizenProfile::class.java)

                  //  Log.d("update_pro_resp", response?.body().toString())
                    updateCitizenProfile.postValue(UpdateCitizenProfile)
                } catch (erro: Exception) {
                    errorMessage.postValue("update_pro_error" + erro.message)
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorMessage.postValue(t?.message)
            }
        })
    }

    fun getCitizenProfile(userId: Long,con:Context)
    {
        val mId = Settings.Secure.getString(con.contentResolver, Settings.Secure.ANDROID_ID)
        var userSession = UserSessionManager(con)
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            ProfileUtilsFields.getCitizenProfile(userId,mId,userSession.getMobileNo(),userSession.getCitizenToken()).toString()
        )
        var currentTime: String  = System.currentTimeMillis().toString()
        val response = repository.getCitizenProfile(requestBody,currentTime)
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
                    val profiledetails: profiledetails =
                            gson.fromJson(decryptedString, profiledetails::class.java)

                    mgetCitizenProfile.postValue(profiledetails)
                }
                catch (erro: Exception)
                {
                    errorMessage.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorMessage.postValue(t?.message)
            }
        })
    }

    fun uploadProfileImg(userId: Long, imgPath: String,ctzMpinStatus:Boolean) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
                ProfileUtilsFields.getImgRequestParams(userId, imgPath,ctzMpinStatus).toString()
        )

        var currentTime: String  = System.currentTimeMillis().toString()

        val request = repository.uploadProfileImg(requestBody,currentTime)
        request.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                    call: Call<SecurityModle>,
                    response: Response<SecurityModle>
            ) {
                if (response.code() == 200) {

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
                    val UploadProfileImgResponseModel: UploadProfileImgResponseModel =
                            gson.fromJson(decryptedString.toString(), UploadProfileImgResponseModel::class.java)

                    uploadProfileImgResponse.postValue(UploadProfileImgResponseModel)
                }else {
                    errorUploadProfileImgResponse.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                errorUploadProfileImgResponse.postValue("Error")
            }

        })
    }


    fun fetchProfileImg(userId: Long,ctzMpinStatus:Boolean)
    {
        var currentTime: String  = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
                ProfileUtilsFields.getImgFetchReqParams(userId,ctzMpinStatus).toString()
        )

        val request = repository.fetchProfileImg(requestBody,currentTime)
        request.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                    call: Call<SecurityModle>,
                    response: Response<SecurityModle>
            ) {
                if (response.code() == 200)
                {
                    try
                    {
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
                        val FetchProfileImgResponseModel: FetchProfileImgResponseModel =
                                gson.fromJson(decryptedString.toString(), FetchProfileImgResponseModel::class.java)


                        //Log.e("String-Fectimgae",decryptedString)
                        fetchProfileImgResponse.postValue(FetchProfileImgResponseModel)

                    }
                    catch (e:Exception)
                    {
                        errorFetchProfileImgResponse.postValue("Error")

                    }
                }
                else
                {
                    errorFetchProfileImgResponse.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                errorFetchProfileImgResponse.postValue("Error")
            }

        })
    }

    // save ctz mPin-->
    fun saveCtzmPin(userId: String,con:Context)
    {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), userId.toString())
        var currentTime: String  = System.currentTimeMillis().toString()
        val response = repository.saveStateRepo(requestBody,currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try
                {
                    val res = response?.body()
                    var decryptedString: String =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(Base64.getDecoder().decode(res?.data))
                            ).toString()
                        }
                        else
                        {
                            SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
                        }
                    val gson = Gson()
                    val StateUpdateResponse: StateUpdateResponse = gson.fromJson(decryptedString.toString(), StateUpdateResponse::class.java)
                    if (StateUpdateResponse.statusCode.equals("CTZN001",true))
                    {
                        try
                        {
                            var mSessionmanger = UserSessionManager(con)
                            mSessionmanger.createUserSession(
                                StateUpdateResponse.mparCitizenUser.ctzRecordId.toString(),
                                StateUpdateResponse.mparCitizenUser.ctzMobile,
                                StateUpdateResponse.mparCitizenUser.ctzDispName,
                                StateUpdateResponse.mparCitizenUser.ctzEmail,
                                mSessionmanger.getMpin().toString(),
                                StateUpdateResponse.mparCitizenUser.ctzStateCd, true,StateUpdateResponse.mparCitizenUser.ctzMpinStatus)
                            mPinSaveStatus.postValue(1)
                        }
                        catch (e:Exception)
                        {
                            mPinSaveStatus.postValue(0)
                        }
                    }
                    else
                    {
                        mPinSaveStatus.postValue(0)
                    }
                }
                catch (erro: Exception)
                {
                    errorMessage.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorMessage.postValue(t?.message)
            }
        })
    }



}