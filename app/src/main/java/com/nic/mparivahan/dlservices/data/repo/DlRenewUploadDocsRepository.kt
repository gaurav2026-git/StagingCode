package com.nic.mparivahan.dlservices.data.repo

import android.app.Application
import android.util.Log
import androidx.annotation.WorkerThread
import androidx.lifecycle.MutableLiveData
import com.google.gson.Gson
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.DLServicesAuth.SarathiApiConstants
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.VahanServices.VahanLog.ApiMonitorLog
import com.nic.mparivahan.dlservices.data.model.temp.DocumentListItem
import com.nic.mparivahan.dlservices.data.model.temp.UploadedDocResponse
import com.nic.mparivahan.dlservices.data.network.ApiInstance
import com.nic.mparivahan.dlservices.data.network.DlRenewalServicesStatus
import com.nic.mparivahan.dlservices.data.network.NetworkStatus.Companion.networkAvailable
import com.nic.mparivahan.dlservices.ui.dms.uploadmodel.DocUploadRequest
import com.nic.mparivahan.dlservices.ui.dms.uploadmodel.UploadDocsBeanItem
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.*

class DlRenewUploadDocsRepository(
    private var mApp: Application,
    private var lastEndorseRTOCode: String,
    private var docs: List<DocumentListItem?>
) {

    val data = MutableLiveData<UploadedDocResponse>()

    init {
        CoroutineScope(Dispatchers.IO).launch {
            getDocStatusService()
        }
    }

    @WorkerThread
    suspend fun getDocStatusService() {
        if (networkAvailable(mApp)) {
            val currentTime = System.currentTimeMillis().toString()

            val service = ApiInstance.getInstance(mApp).create(DlRenewalServicesStatus::class.java)
            try {
                val obj = getuploadlist(docs)
                val res = service.uploadDlDocuments(obj, currentTime)
                //  Log.e("Result--> upl", res.toString())
                try {
                    var decryptedString: String =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(Base64.getDecoder().decode(res.data))
                            ).toString()
                        } else {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(
                                    android.util.Base64.decode(
                                        res.data,
                                        android.util.Base64.DEFAULT
                                    )
                                )
                            ).toString()
                        }
                    val typeCasted =
                        Gson().fromJson(decryptedString, UploadedDocResponse::class.java)
                    data.postValue(typeCasted)
                    Log.e("Result--> upl", decryptedString.toString())
//                    ApiMonitorLog.SaveAPIMonitoringLogs(mApp,
//                        Contstant.SARTHI_SERVICE, SarathiApiConstants.manageDocs,
//                        SarathiApiConstants.response_code, SarathiApiConstants.response_msg)

                } catch (e: Exception) {
                    e.printStackTrace()
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        mApp,
                        Contstant.SARTHI_SERVICE, SarathiApiConstants.manageDocs,
                        Contstant.SessionTimeOut,
                        Contstant.SessionTimeOutMessage
                    )
                }
            } catch (e: Exception) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    mApp,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.manageDocs,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )
            }
        }
    }

    class UploadDocsBean {
        override fun toString(): String {
            return " '{' $uploadDocsBean1}"
        }

        private var uploadDocsBean1: HashMap<String, ArrayList<HashMap<*, *>>>? = null
        fun setUploadDocsBean(uploadDocsBean: HashMap<String, ArrayList<HashMap<*, *>>>?) {
            uploadDocsBean1 = uploadDocsBean
        }
    }

    /*    private fun getParams(docs: List<DocumentListItem?>): UploadDocsBean {

            val bean = UploadDocsBean()
            val map = HashMap<String, ArrayList<HashMap<*, *>>>()
            map["uploadDocsBean"] = getuploadlist(docs)
            bean.setUploadDocsBean(map)

            val gson = Gson()
            val payloadStr = gson.toJson(map)
            Log.e("request-dms", payloadStr)
            return bean
        }*/

    private fun getuploadlist(docList: List<DocumentListItem?>): DocUploadRequest {
        val uploadDocsBeans = ArrayList<UploadDocsBeanItem?>()
        if (docList.isNotEmpty()) {
            docList.forEach {
                var bean = UploadDocsBeanItem()
                if (it?.uRI != null) {

                    bean.forMultiple = false
                    bean.savedInDMS = false
                    bean.rtoCode = lastEndorseRTOCode
                    bean.isTemp = true

                    bean.applNo = it.application_no
                    bean.docCode = it.id
                    bean.stateCode = it.stateCode
                    bean.transCode = it.transationCode

                    bean.issuerDesg = it.issueAuthDesg
                    bean.issueDate = it.issueDate
                    bean.docNo = it.docNo

                    bean.proofCode = it.proofCode

                    if (it.docStatus != null) {
                        bean.docUpStatus = it.docStatus
                        //bean.docseqNo = it.docseqNo
                        // bean.docURL = it.docURL
                    } else {
                        bean.docUpStatus = "I"
                    }

                    bean.fileName = it.fileNmae
                    bean.folderName = it.application_no
                    bean.fileToUpload = it.fileToUpload
                    bean.contactNo = it.contactNo

                    uploadDocsBeans.add(bean)
                }
            }
        }
        // Document Upload Changes
        return DocUploadRequest(uploadDocsBeans,"mobSARATHI","657d1c758e2e95af0014e16f5109f933")
    }
}