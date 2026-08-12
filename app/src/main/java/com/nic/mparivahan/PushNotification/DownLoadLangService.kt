package com.nic.mparivahan.PushNotification

import android.content.Context
import android.util.Log
import androidx.work.*
import com.google.gson.Gson
import com.nic.mparivahan.Account.Model.StateMaster
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.FetchVahanLog.FetchVahanLog.FetchVahanUtils
import com.nic.mparivahan.Language.LanguageService
import com.nic.mparivahan.Language.Modle.GetLanguageStrings
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.Session.ApiCallingTimer
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.PaggingSession
import com.nic.mparivahan.Welcome.VersionService
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.text.DateFormat
import java.text.SimpleDateFormat
import java.util.*
import kotlin.Exception


class DownLoadLangService(var context: Context, workerParams: WorkerParameters) : Worker(context, workerParams)
{
    override fun doWork(): Result
    {
        try
        {
            var langSession = LanguageKeySession(context)
            if(!langSession.getlangCode().equals("english"))
            {
                startDownload(context)
            }
            else
            {
                startDownload(context)
            }
        }
        catch (e:Exception)
        {

        }
        return Result.success()
    }

    fun startDownload(context: Context)
    {
        var langSession = LanguageKeySession(context)
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            FetchVahanUtils.getLangListValUtils(langSession.getlangCode().toString()).toString()
        )
        val languageService = LanguageService.getInstance(context)
        val response = languageService.getLanguageValRepo(requestBody,currentTime)
        response.enqueue(object : Callback<SecurityModle>
        {
            override fun onResponse(call: Call<SecurityModle>, response: Response<SecurityModle>)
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
                    val langJsonObject: GetLanguageStrings = gson.fromJson(decryptedString, GetLanguageStrings::class.java)


                    if (langJsonObject.langJSON.size>0)
                    {
                        var listVal = langJsonObject.langJSON
                        for (i in listVal.indices)
                        {
                            if(DashUtils.is_Null(listVal.get(i).text_value))
                            {
                            }
                            langSession.setPrefsData(listVal.get(i).text_code?.trim(), listVal.get(i).text_value?.trim())
                        }
                    }

                    var validateTimer =  ApiCallingTimer(context)
                    val dateFormat: DateFormat = SimpleDateFormat("dd-MM-yyyy")
                    val date = Date()
                    var TodayDate = dateFormat.format(date)
                    validateTimer.saveLangTimer((TodayDate))

                }
                catch (e:NullPointerException)
                {

                }
                catch (ERROR: Exception)
                {
                    ERROR.printStackTrace()
                }
            }
            override fun onFailure(call: Call<SecurityModle>, t: Throwable)
            {

            }
        })
    }


    companion object
    {
        fun downLoadLanguage(context: Context)
        {
            val uploadDataConstraints = Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()
            val oneTimeWorkRequest = OneTimeWorkRequestBuilder<DownLoadLangService>()
                    .setConstraints(uploadDataConstraints)
                    .build()
            WorkManager.getInstance(context).enqueue(oneTimeWorkRequest)
        }

    }

}