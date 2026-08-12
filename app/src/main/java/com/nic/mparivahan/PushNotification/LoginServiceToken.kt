package com.nic.mparivahan.PushNotification

import android.content.Context
import android.provider.Settings
import android.util.Log
import androidx.work.Constraints
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.Worker
import androidx.work.WorkerParameters
import com.google.gson.Gson
import com.nic.mparivahan.APIController
import com.nic.mparivahan.Account.Model.UserLoginModel
import com.nic.mparivahan.Account.SignService
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.Session.ApiCallingTimer
import com.nic.mparivahan.Session.UserSessionManager
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.Base64


class LoginServiceToken(var context: Context, workerParams: WorkerParameters) :
    Worker(context, workerParams) {
    override fun doWork(): Result {
        try {
            login()
        } catch (e: Exception) {
            //    Log.e("eRRO", e.printStackTrace().toString())

        }
        return Result.success()
    }

    fun login() {
        val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)

        var currentTime: String = System.currentTimeMillis().toString()
        var userSession = UserSessionManager(context)
        var login = SignService.getInstance(context)
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtilityUserAccout.userLogin(
                userSession.getID(),
                userSession.getMobileNo(),
                mId,
                userSession.getMpin(),
                context
            ).toString()
        )

        var request = login.getUserLogin(
            NapixCons.getNexGenCitizen() + APIController.getInstance().UserLogin(),
            requestBody,
            currentTime
        )
        request.enqueue(object : Callback<SecurityModle> {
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
                    //  Log.d("loginToken", decryptedString)
                    val gson = Gson()
                    val mUserLoginModel: UserLoginModel =
                        gson.fromJson(decryptedString.toString(), UserLoginModel::class.java)
                    mUserLoginModel.token?.let { userSession.saveCitizenToken(it) }
                    //   SaveFireBaseTokenService.deviceService(context)

                } catch (ERROR: Exception) {
                    Log.d("loginToken-", ERROR.localizedMessage)
                    ERROR.printStackTrace()
                    var userSessionManager = UserSessionManager(context)
                    if (userSessionManager.isloggin()) {
                        userSessionManager.logoutUser()
                        val helper: DatabaseHelper = DatabaseHelper.getInstance(context)
                        helper.deleteCreateDocTable()
                        helper.close()
                        var validateTimer = ApiCallingTimer(context)
                        validateTimer.logoutUser()
                        // getNapixToken(this)
                        NaxpToKenService.NapixToken(context)
                    }


                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                //      Log.e("Login eRRO", t?.message.toString())

                var userSessionManager = UserSessionManager(context)
                if (userSessionManager.isloggin()) {
                    userSessionManager.logoutUser()
                    val helper: DatabaseHelper = DatabaseHelper.getInstance(context)
                    helper.deleteCreateDocTable()
                    helper.close()
                    var validateTimer = ApiCallingTimer(context)
                    validateTimer.logoutUser()
                    // getNapixToken(this)
                    NaxpToKenService.NapixToken(context)
                }

            }
        })


    }


    companion object {
        fun loginService(context: Context) {
            val uploadDataConstraints =
                Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()
            val oneTimeWorkRequest = OneTimeWorkRequestBuilder<LoginServiceToken>()
                .setConstraints(uploadDataConstraints)
                .build()
            WorkManager.getInstance(context).enqueue(oneTimeWorkRequest)
        }

    }

}