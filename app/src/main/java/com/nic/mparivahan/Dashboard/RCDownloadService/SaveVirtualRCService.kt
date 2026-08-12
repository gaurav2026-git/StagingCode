package com.nic.mparivahan.Dashboard.RCDownloadService

import android.annotation.SuppressLint
import android.content.Context
import android.provider.Settings
import android.util.Log
import androidx.work.*
import com.google.gson.Gson
import com.nic.mparivahan.APIController
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dl.DLServiceWithoutDobModel.DLWithoutdobModel
import com.nic.mparivahan.Dl.DlInterface.DlService
import com.nic.mparivahan.Dl.DlUtils.DlUtilFields
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.RC.Model.GetVirtualDocDetails
import com.nic.mparivahan.RC.Model.MparCitizenDocInfo
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.Session.ApiCallingTimer
import com.nic.mparivahan.Session.UserSessionManager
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


class SaveVirtualRCService(var context: Context, workerParams: WorkerParameters) : Worker(context, workerParams)
{

    override fun doWork(): Result
    {
        try
        {
            var doc_id: String = inputData.getString("RC").toString()
            var gson = Gson()
            var jsonCitizen = gson.fromJson(doc_id,GetVirtualDocDetails::class.java)
            rcLoader(jsonCitizen)

        } catch (e: Exception)
        {
            Log.e("eRRO", e.printStackTrace().toString())

        }
        return Result.success()
    }

    fun rcLoader(virtualdetails:GetVirtualDocDetails)
    {

        var validateTimer =  ApiCallingTimer(context)
        val dateFormat: DateFormat = SimpleDateFormat("dd-MM-yyyy")
        val date = Date()
        var TodayDate = dateFormat.format(date)
        validateTimer.saveTimer(TodayDate)
        var databasehelper = DatabaseHelper(context)
        var mparCitizenDocInfo: ArrayList<MparCitizenDocInfo> = virtualdetails.mparCitizenDocInfo

        if(mparCitizenDocInfo.size>0)
        {
            val helper: DatabaseHelper = DatabaseHelper.getInstance(context)
            helper.deleteCreateDocRCTable()
            helper.close()
        }
        for (i in  mparCitizenDocInfo.indices)
        {
            if(mparCitizenDocInfo[i].docType.trim().equals("RC",true))
            {
                var count =  databasehelper.saveRCDetails(mparCitizenDocInfo[i].docNumber,mparCitizenDocInfo[i].docId.toString(), null, 0)
                RCDownloads.doDownloadRC(context, mparCitizenDocInfo[i].docId.toString())
            }

            if(mparCitizenDocInfo[i].docType.trim().equals("DL",true))
            {
                if(!DashUtils.is_Null(mparCitizenDocInfo[i].docDob))
                {
                    var dl_number:String = mparCitizenDocInfo[i].docNumber
                    if(DashUtils.is_Null(mparCitizenDocInfo[i].docDob) || mparCitizenDocInfo[i].docDob.equals("null",true))
                    {
                          getDOB(dl_number,mparCitizenDocInfo[i].docId.toString(),context)
                    }
                    else
                    {
                        var count =  databasehelper.saveDLDetails(dl_number, null,mparCitizenDocInfo[i].docId.toString(),mparCitizenDocInfo[i].docDob)
                    }
                }
                else
                {
                    getDOB(mparCitizenDocInfo[i].docNumber,mparCitizenDocInfo[i].docId.toString(),context)

                }

            }

        }
    }


    fun getDOB(dl:String,doc:String,context: Context)
    {
        val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
        var UserSessionManager = UserSessionManager(context)
        var currentTime: String = System.currentTimeMillis().toString()
        val mDlService = DlService.getInstance(context)
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), DlUtilFields.getRequestParamV1(dl,null,context,mId,UserSessionManager.getMobileNo()).toString())
        val response =  mDlService.getDlDetailsWitoutDOB(NapixCons.getNexgenNrapi()+ APIController.getInstance().GetLicenceDetails(),requestBody, currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(call: Call<SecurityModle>, response: Response<SecurityModle>) {
                try
                {
                    val res = response?.body()
                    var decryptedString: String =
                            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
                            {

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
                    val mDLNewServiceModle: DLWithoutdobModel = gson.fromJson(decryptedString.toString(), DLWithoutdobModel::class.java)
                    if(!DashUtils.is_Null(mDLNewServiceModle.dlobj.dlLicno))
                    {
                        var databaseHelper = DatabaseHelper(context)
                        var count =  databaseHelper.saveOrUpdateDLDetails(mDLNewServiceModle.dlobj.dlLicno.trim(), null,doc,mDLNewServiceModle.bioObj?.bioDob)


                    }
                    else
                    {
                        var databaseHelper = DatabaseHelper(context)
                        var count =  databaseHelper.saveOrUpdateDLDetails(dl, null,doc,null)

                        //deletDOC(doc,context)
                    }
                }
                catch (erro:Exception)
                {
                    erro.printStackTrace()
                  //  deletDOC(doc,context)
                    var databaseHelper = DatabaseHelper(context)
                    var count =  databaseHelper.saveOrUpdateDLDetails(dl, null,doc,null)


                }
            }
            override fun onFailure(call: Call<SecurityModle>, t: Throwable?)
            {
                var databaseHelper = DatabaseHelper(context)
                var count =  databaseHelper.saveOrUpdateDLDetails(dl, null,doc,null)

            }
        })
    }

    companion object
    {
        @SuppressLint("RestrictedApi")
        fun doSaveRC(context: Context, list: GetVirtualDocDetails)
        {
            try
            {
                var gson = Gson()
                var jsonCitizen = gson.toJson(list)
                val myData: Data = Data.Builder(). put("RC",jsonCitizen).build()
                val uploadDataConstraints = Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()
                val oneTimeWorkRequest = OneTimeWorkRequest.Builder(SaveVirtualRCService::class.java)
                        .setInputData(myData)
                        .setConstraints(uploadDataConstraints)
                        .build()
                WorkManager.getInstance(context).enqueue(oneTimeWorkRequest)

            }
            catch (e:Exception)
            {

            }
        }

    }

}

