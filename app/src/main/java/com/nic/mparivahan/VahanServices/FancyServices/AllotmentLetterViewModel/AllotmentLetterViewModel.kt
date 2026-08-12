package com.nic.mparivahan.VahanServices.FancyServices.AllotmentLetterViewModel

import android.os.Build
import android.os.Environment
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.JavaSecure.DecryptedUtils
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.VahanServices.FancyServices.AllotmentLetterModel.AllotmentLetterModel
import com.nic.mparivahan.VahanServices.FancyServices.AllotmentLetterServices.AllotmentLetterRepository
import com.nic.mparivahan.VahanServices.RenewalOfPermit.RPSaveToDraftModel.RPSaveToDraftResponse
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.io.BufferedOutputStream
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.util.*

class AllotmentLetterViewModel constructor(private val repository: AllotmentLetterRepository) : ViewModel()
{

    val auctionStatusView = MutableLiveData<String>()
    val auctionStatusError = MutableLiveData<String>()
    fun validateReceipt(recptNumber:String)
    {
        var currentTime: String = System.currentTimeMillis().toString()
        var json = JSONObject()
        json.put("receiptNo",recptNumber)
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), json.toString())
        val res = repository.allotmentLetter(requestBody,currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            @RequiresApi(Build.VERSION_CODES.O)
            override fun onResponse(call: Call<SecurityModle>?, response: Response<SecurityModle>?) {

                try
                {
                    val respo = response?.body()
                    var decryptedString = DecryptedUtils.getDecResult(currentTime, respo!!.data!!)
                    val gson = Gson()
                    val appLetterModel: AllotmentLetterModel = gson.fromJson(decryptedString, AllotmentLetterModel::class.java)

                    if(appLetterModel.status.equals("SUCCESS",true))
                   {
                        var appl_no = recptNumber+"_"+System.currentTimeMillis()
                       val data1: ByteArray =  Base64.getDecoder().decode(appLetterModel.data)
                       if (writeResponseBodyToDisk(data1, appl_no))
                       {
                           auctionStatusView.postValue(appl_no)
                       }
                       else
                       {
                           auctionStatusError.postValue("Error")
                       }
                   }
                    else
                   {
                       if(DashUtils.is_Null(appLetterModel.status))
                       {
                           auctionStatusError.postValue("Error")
                       }
                       else
                       {
                           auctionStatusError.postValue(appLetterModel.status.toString())
                       }
                   }
                }
                catch (e:Exception)
                {
                    auctionStatusError.postValue("Error")
                    Log.e("Error2", "Error ${e.printStackTrace()}")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?)
            {
                auctionStatusError.postValue(t.toString())
            }
        })
    }
    @RequiresApi(Build.VERSION_CODES.O)
    private fun writeResponseBodyToDisk(body: ByteArray, rc_no: String):Boolean {
        try {
            var timeStap = System.currentTimeMillis()
            var fileName = rc_no+".pdf"
            val futureStudioIconFile: File = File(
                Environment
                    .getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                    .toString() + "/" + fileName
            )
            if(futureStudioIconFile.exists())
            {
                futureStudioIconFile.delete()
            }
            writeToFile(body, futureStudioIconFile)
        }
        catch (e: IOException)
        {
            return false
        }
        return true
    }

    private fun writeToFile(toString: ByteArray, futureStudioIconFile: File) {
        var bos: BufferedOutputStream? = null

        try {
            val fos = FileOutputStream(futureStudioIconFile)
            bos = BufferedOutputStream(fos)
            bos.write(toString)
        } finally {
            if (bos != null) {
                try {
                    bos.flush()
                    bos.close()
                } catch (e: java.lang.Exception) {
                }
            }
        }
    }




}
