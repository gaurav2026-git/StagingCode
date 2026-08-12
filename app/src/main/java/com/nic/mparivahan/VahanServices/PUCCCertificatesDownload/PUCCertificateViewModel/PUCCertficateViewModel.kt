package com.nic.mparivahan.VahanServices.PUCCCertificatesDownload.PUCCertificateViewModel

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.JavaSecure.DecryptedUtils
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.VahanServices.DuplicateFitnessCertificateDownload.DuplicateFitnessCertificateDownload
import com.nic.mparivahan.VahanServices.PUCCCertificatesDownload.PUCCCertificateDownload
import com.nic.mparivahan.VahanServices.PUCCCertificatesDownload.PUCCCertificateModel.PUCCCertificateModel
import com.nic.mparivahan.VahanServices.PUCCCertificatesDownload.PUCCertificateRepository.PUCCertificateRepo
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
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

class PUCCertficateViewModel constructor(private val repository: PUCCertificateRepo) : ViewModel()
{

    val vahanPrinReceipt = MutableLiveData<String>()
    val vahanPrinReceiptError = MutableLiveData<String>()

    //vahan receipt -- >
    fun validateReceipt(regNo:String,chasisNo:String, pucc :PUCCCertificateDownload)
    {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.puccCertficate(regNo,chasisNo).toString()
        )
        val res = repository.validateDownloadReceipt(requestBody,currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            @RequiresApi(Build.VERSION_CODES.O)
            override fun onResponse(call: Call<SecurityModle>?, response: Response<SecurityModle>?) {
                try {

                    if (response?.code()==200)
                    {
                        val res = response?.body()
                        var decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                        val gson = Gson()
                        val mfpResponse: PUCCCertificateModel =
                            gson.fromJson(decryptedString, PUCCCertificateModel::class.java)
                        if(mfpResponse?.statusDescr?.equals("Success")!!)
                        {
                            val data1: ByteArray =  Base64.getDecoder().decode(mfpResponse!!.pdfData)

                            var application = regNo+"_"+System.currentTimeMillis()
                            if (writeResponseBodyToDiskPolluction(data1, application,pucc))
                            {

                                vahanPrinReceipt.postValue(application)
                            }
                            else
                            {
                                vahanPrinReceipt.postValue("Error")

                            }
                        }
                        else
                        {
                            if(DashUtils.is_Null(mfpResponse.statusDescr))
                            {
                                vahanPrinReceiptError.postValue("Error")
                            }
                            else
                            {
                                vahanPrinReceiptError.postValue(mfpResponse.statusDescr.toString())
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
    private fun writeResponseBodyToDisk(
        body: ByteArray,
        rc_no: String,
        duplicateFitnessCertificateDownload: DuplicateFitnessCertificateDownload
    ):Boolean {
        try {
            var timeStap = System.currentTimeMillis()
            var fileName = "fitness_pdf_file.pdf"

            val filesDir = duplicateFitnessCertificateDownload.filesDir
            val pdfFile = File(filesDir, fileName)
            Log.e("filepath",filesDir.path.toString())

            if(pdfFile.exists())
            {
                pdfFile.delete()
            }
            writeToFile(body, pdfFile)
        }
        catch (e: IOException)
        {
            return false
        }
        return true
    }

    private fun writeResponseBodyToDiskPolluction(
        body: ByteArray,
        rc_no: String,
        duplicateFitnessCertificateDownload: PUCCCertificateDownload
    ):Boolean {
        try {
            var timeStap = System.currentTimeMillis()
            var fileName = "fitness_pdf_file.pdf"

            val filesDir = duplicateFitnessCertificateDownload.filesDir
            val pdfFile = File(filesDir, fileName)
            Log.e("filepath",filesDir.path.toString())

            if(pdfFile.exists())
            {
                pdfFile.delete()
            }
            writeToFile(body, pdfFile)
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
