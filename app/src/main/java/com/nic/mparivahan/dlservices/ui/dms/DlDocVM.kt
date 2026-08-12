package com.nic.mparivahan.dlservices.ui.dms

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MediatorLiveData
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.dlservices.data.model.DlApplStatusDto
import com.nic.mparivahan.dlservices.data.model.DlStatusDycptResponse
import com.nic.mparivahan.dlservices.data.model.DlStatusRequest
import com.nic.mparivahan.dlservices.data.model.UploadDocFlowResponse
import com.nic.mparivahan.dlservices.data.model.temp.DocumentListItem
import com.nic.mparivahan.dlservices.data.model.temp.InsertedUploadDocResponse
import com.nic.mparivahan.dlservices.data.model.temp.UploadDocListResponse
import com.nic.mparivahan.dlservices.data.model.temp.UploadedDocResponse
import com.nic.mparivahan.dlservices.data.repo.*
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.dlservices.data.model.idp.IdpSubmitRequestStaging
import com.nic.mparivahan.dlservices.ui.acknow.DlApplStatusRepository
import com.nic.mparivahan.dlservices.ui.acknow.DlApplStatusResponse
import com.nic.mparivahan.dlservices.utilities.formatdate

class DlDocVM(val app: Application) : AndroidViewModel(app) {

    var getApplStatus: MediatorLiveData<DlApplStatusResponse> = MediatorLiveData()
    fun checkApplStatus(applNo: String, dob: String) {
        try {
            val dlRepo = DlApplStatusRepository(app, applNo, dob)
            getApplStatus.addSource(dlRepo.getData, getApplStatus::setValue)
        } catch (e: Exception) {
        }
    }

    var getDlApplStatus: MediatorLiveData<DlApplStatusDto> = MediatorLiveData()
    fun checkDlStatus(applNo: String, dob: String) {
        try {
            val dlRepo = DlRenewalStatusRepository(
                app, DlStatusRequest(
                    applNo,
                    formatdate(dob, MultiServiceConstants.dd_MM_yyyy, MultiServiceConstants.dd_slash)
                )
            )
            getDlApplStatus.addSource(dlRepo.dlResponseData, getDlApplStatus::setValue)

        } catch (e: Exception) {
        }
    }

    var dlDocStatus: MediatorLiveData<UploadDocListResponse> = MediatorLiveData()
    fun getDocument(
        applicationNumber: String,
        stateCd: String,
        serviceCode: String,
        apdApplicant: String
    ) {
        try {

            val dlRepo = DlRenewDocsRepository(app, applicationNumber, stateCd, serviceCode, apdApplicant)
            dlDocStatus.addSource(dlRepo.responseData, dlDocStatus::setValue)
/*
            if(Contstant.Nexgendebug){
                val dlRepo = DlRenewDocsRepository(app, applicationNumber, stateCd, serviceCode, apdApplicant)
                dlDocStatus.addSource(dlRepo.responseData, dlDocStatus::setValue)
            }else{
                val dlRepo = DlRenewDocsRepositoryStaging(app, applicationNumber, stateCd, serviceCode, apdApplicant)
                dlDocStatus.addSource(dlRepo.responseData, dlDocStatus::setValue)
            }
*/
        } catch (e: Exception) {

        }
    }

    var dlCustomDocStatus: MediatorLiveData<UploadDocListResponse> = MediatorLiveData()
    fun getCustomDocument(applicationNumber: String, stateCd: String, serviceCode: String) {
        try {
            val dlRepo = DlRenewCustomDocsRepository(app, applicationNumber, stateCd, serviceCode)
            dlCustomDocStatus.addSource(dlRepo.responseData, dlCustomDocStatus::setValue)
        } catch (e: Exception) {

        }
    }

    var dlInsertedDocStatus: MediatorLiveData<InsertedUploadDocResponse> = MediatorLiveData()
    fun getInsertedDocument(applicationNumber: String, stateCd: String) {
        try {
            val dlRepo = DlRenewInsertedDocsRepository(app, applicationNumber, stateCd)
            dlInsertedDocStatus.addSource(dlRepo.responseData, dlInsertedDocStatus::setValue)
        } catch (e: Exception) {

        }
    }

    var uploadDoc: MediatorLiveData<UploadedDocResponse> = MediatorLiveData()
    fun uploadDocument(rtoCode: String, docs: List<DocumentListItem?>) {
        try {
            val dlRepo = DlRenewUploadDocsRepository(app, rtoCode, docs)
            uploadDoc.addSource(dlRepo.data, uploadDoc::setValue)
        } catch (e: Exception) {
        }
    }

    var uploadDocFlow: MediatorLiveData<UploadDocFlowResponse> = MediatorLiveData()
    fun uploadDocFlow(applNo: String, transCode: String, stateCode: String, rtoCode: String) {
        try {
            val dlRepo =
                DlRenewalUploadDocFlowRepository(app, applNo, transCode, stateCode, rtoCode)
            uploadDocFlow.addSource(dlRepo.responseData, uploadDocFlow::setValue)
        } catch (e: Exception) {

        }
    }

}