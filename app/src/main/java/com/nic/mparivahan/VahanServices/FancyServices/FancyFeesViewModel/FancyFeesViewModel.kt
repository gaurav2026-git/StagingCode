package com.nic.mparivahan.VahanServices.FancyServices.FancyFeesViewModel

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
import com.nic.mparivahan.VahanServices.FancyServices.FancyFeesModel.FancyFeesModel
import com.nic.mparivahan.VahanServices.FancyServices.FancyFeesRepository.FancyFeesRepository
import com.nic.mparivahan.VahanServices.PUCCCertificatesDownload.PUCCCertificateModel.PUCCCertificateModel
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.io.BufferedOutputStream
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.util.*

class FancyFeesViewModel constructor(private val repository: FancyFeesRepository) : ViewModel()
{

    val vahanPrinReceipt = MutableLiveData<String>()
    val vahanPrinReceiptError = MutableLiveData<String>()


    //vahan receipt -- >
    fun validateReceipt(stateCode:String,receipt_no:String)
    {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.FancyFeesRec(receipt_no,stateCode).toString())
        val res = repository.validateDownloadReceipt(requestBody,currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            @RequiresApi(Build.VERSION_CODES.O)
            override fun onResponse(call: Call<SecurityModle>?, response: Response<SecurityModle>?) {
                try
                {
                    if (response?.code()==200)
                    {
                        var res = response.body()
                        var decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                        val gson = Gson()
                        val fancyFeeModel: FancyFeesModel = gson.fromJson(decryptedString, FancyFeesModel::class.java)
                        Log.e("fancyFeeModel",fancyFeeModel.toString())
                        if(fancyFeeModel.status?.equals("SUCCESS")!!)
                        {
                            val data1: ByteArray =  Base64.getDecoder().decode(fancyFeeModel.data)
                            var application = receipt_no+"_"+System.currentTimeMillis()
                            if (writeResponseBodyToDisk(data1, application))
                            {
                                vahanPrinReceipt.postValue(application)
                            }
                            else
                            {
                                vahanPrinReceipt.postValue("")
                            }
                        }
                        else
                        {
                            if(DashUtils.is_Null(fancyFeeModel.status))
                            {
                                vahanPrinReceiptError.postValue("Error")
                            }
                            else
                            {
                                vahanPrinReceiptError.postValue(fancyFeeModel.message.toString())
                            }
                        }
                    }
                    else
                    {
                        vahanPrinReceiptError.postValue("Error")
                    }
                }
                catch (e:Exception)
                {
                    vahanPrinReceiptError.postValue("Error")
                    Log.e("Error2", "Error ${e.printStackTrace()}")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?)
            {
                vahanPrinReceiptError.postValue(t?.toString())
                Log.e("Error3", "Error ${t.toString()}")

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
            Log.e("checkFancy",toString())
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
