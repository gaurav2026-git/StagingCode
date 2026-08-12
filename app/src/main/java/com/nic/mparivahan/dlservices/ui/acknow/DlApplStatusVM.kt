package com.nic.mparivahan.dlservices.ui.acknow

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MediatorLiveData
import com.nic.mparivahan.dlservices.data.model.DlApplStatusDto
import com.nic.mparivahan.dlservices.data.model.DlStatusDycptResponse
import com.nic.mparivahan.dlservices.data.model.DlStatusRequest
import com.nic.mparivahan.dlservices.data.repo.DlRenewalStatusRepository
import com.nic.mparivahan.dlservices.ui.slots.DlSlotsAcknoRepository
import com.nic.mparivahan.dlservices.utilities.formatdate
import org.json.JSONObject

class DlApplStatusVM(val app: Application) : AndroidViewModel(app) {

    //var dlStatusRequestObser: MutableLiveData<DlStatusRequest> = MutableLiveData()
    //var dlStatusRequest: DlStatusRequest = DlStatusRequest("1628721","10/07/1976")

    var getDlApplStatus : MediatorLiveData<DlApplStatusDto> = MediatorLiveData()
    fun checkDlApplStatus(applNo: String, dob: String){
        val dlRepo = DlRenewalStatusRepository(app, DlStatusRequest(applNo,
            formatdate(dob, "dd-MM-yyyy", "dd/MM/yyyy")
        ))
        getDlApplStatus.addSource(dlRepo.dlResponseData, getDlApplStatus::setValue)
    }

    /*var dlDocStatus: MediatorLiveData<DlStatusDocResponse> = MediatorLiveData()
    fun getDocumentEligible(request: DlStatusDoc){
        val dlRepo = DlRenewDocStatusRepository(app,request)
        dlDocStatus.addSource(dlRepo.responseData, dlDocStatus::setValue)
    }

    var getApplStatus : MediatorLiveData<DlApplStatusResponse> = MediatorLiveData()
    fun checkApplStatus(applNo: String, dob: String){
        val dlRepo = DlApplStatusRepository(app, applNo, dob)
        getApplStatus.addSource(dlRepo.getData, getApplStatus::setValue)
    }*/

    var getAcknoSlotsStatus : MediatorLiveData<JSONObject> = MediatorLiveData()
    fun checkAcknoSlotsStatus(applNo: String, dob: String){
        val dlRepo = DlSlotsAcknoRepository(app, applNo, dob)
        getAcknoSlotsStatus.addSource(dlRepo.getData, getAcknoSlotsStatus::setValue)
    }

    var getApplStatusCl : MediatorLiveData<DlApplStatusDto> = MediatorLiveData()
    fun checkDlApplStatusCl(applNo: String, dob: String){
        val dlRepo = DlRenewalStatusRepository(app, DlStatusRequest(applNo, dob))
        getApplStatusCl.addSource(dlRepo.dlResponseData, getApplStatusCl::setValue)
    }


}