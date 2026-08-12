package com.nic.mparivahan.VahanServices.DuplicateFitnessCertificateDownload.DFCViewModel

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.nic.mparivahan.VahanServices.DuplicateFitnessCertificateDownload.DFCModel.DFCModel
import com.nic.mparivahan.VahanServices.DuplicateFitnessCertificateDownload.DFCRepository.DFCRepo
import com.nic.mparivahan.VahanServices.DuplicateFitnessCertificateDownload.DuplicateFitnessCertificateDownload
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.io.BufferedOutputStream
import java.util.*
import java.io.*


class DFCViewModel constructor(private val repository: DFCRepo) : ViewModel()
{

    val vahanPrinReceipt = MutableLiveData<String>()
    val vahanPrinReceiptError = MutableLiveData<String>()

    //vahan receipt -- >
    fun validateReceipt(
        applNo: String,
        duplicateFitnessCertificateDownload: DuplicateFitnessCertificateDownload
    )
    {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.dfcCertificateDownload(applNo).toString())
      //  val res = repository.validateDownloadReceipt(requestBody,currentTime)
        val res = repository.validateDownloadReceipt(applNo)

        res.enqueue(object : Callback<DFCModel> {
            @RequiresApi(Build.VERSION_CODES.O)
            override fun onResponse(call: Call<DFCModel>?, response: Response<DFCModel>?) {
                try {


                        val res = response?.body()
                        Log.e("dataDFC", res!!.data.toString())

                        /*var decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                        val gson = Gson()
                        val mfpResponse: DFCModel =
                            gson.fromJson(decryptedString, PUCCCertificateModel::class.java)
                        */
                        if(res?.apiMessage?.developerMessage.equals("Success")!!)
                        {
                            Log.e("dataDFC", res!!.data.toString())
                            val data1: ByteArray =  Base64.getDecoder().decode(res!!.data)

                            var application = applNo+"_"+System.currentTimeMillis()
                            if (writeResponseBodyToDisk(data1, application,duplicateFitnessCertificateDownload))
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

                            vahanPrinReceiptError.postValue(res!!.apiMessage.developerMessage.toString())
                        }

                }
                catch (e:Exception)
                {
                    vahanPrinReceiptError.postValue("Error")
                    Log.e("Error2", "Error ${e.printStackTrace()}")
                }
            }

            override fun onFailure(call: Call<DFCModel>?, t: Throwable?)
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
