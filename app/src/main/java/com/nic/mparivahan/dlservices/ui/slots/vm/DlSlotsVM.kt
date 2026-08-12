package com.nic.mparivahan.dlservices.ui.slots.vm

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MediatorLiveData
import com.nic.mparivahan.dlservices.data.repo.DlRenewalSlotsRepository
import com.nic.mparivahan.dlservices.ui.slots.calendar.SlotDetailsItemResponse
import com.nic.mparivahan.dlservices.ui.slots.repo.DlInstSlotsDetRepository
import com.nic.mparivahan.dlservices.ui.slots.repo.DlSlotsApplDateRepository
import com.nic.mparivahan.dlservices.ui.slots.repo.DlSlotsDetRepository
import com.nic.mparivahan.dlservices.ui.slots.repo.LlInstSlotsRepositiry
import com.nic.mparivahan.dlservices.ui.slots.repo.LlSlotsApplRepository
import com.nic.mparivahan.dlservices.ui.slots.repo.LlSlotsRepository
import org.json.JSONObject

class DlSlotsVM(val app: Application) : AndroidViewModel(app) {

    var getApplDtDet: MediatorLiveData<JSONObject> = MediatorLiveData()
    fun getApplDtDet(applicationNumber: String, dob: String){
        val dlRepo = DlSlotsApplDateRepository(app,applicationNumber, dob)
        getApplDtDet.addSource(dlRepo.getData, getApplDtDet::setValue)
    }

    var getSlotDet: MediatorLiveData<JSONObject> = MediatorLiveData()
    fun getSlotDet(rtocd: String, campid: String, campcd: String){

        val dlRepo = DlSlotsDetRepository(app, rtocd, campid, campcd)
        getSlotDet.addSource(dlRepo.getData, getSlotDet::setValue)
    }

    var insSltDet: MediatorLiveData<JSONObject> = MediatorLiveData()
    fun insSltDet(rtocd: String, applNo: String,
                  slotDate: String, slotNo: String, campid: String, campcd: String){
        val dlRepo = DlInstSlotsDetRepository(app,rtocd, applNo, slotDate, slotNo, campid, campcd)
        insSltDet.addSource(dlRepo.getData, insSltDet::setValue)
    }

    var getLlApplDtDet: MediatorLiveData<JSONObject> = MediatorLiveData()
    fun getLlApplDtDet(applicationNumber: String, dob: String){
        val dlRepo = LlSlotsApplRepository(app,applicationNumber, dob)
        getLlApplDtDet.addSource(dlRepo.getData, getLlApplDtDet::setValue)
    }

    var getLlSlotDet: MediatorLiveData<JSONObject> = MediatorLiveData()
    fun getLlSlotDet(rtocd: String, campid: String, campcd: String){

        val dlRepo = LlSlotsRepository(app, rtocd, campid, campcd)
        getLlSlotDet.addSource(dlRepo.getData, getLlSlotDet::setValue)
    }

    var insLlSltDet: MediatorLiveData<JSONObject> = MediatorLiveData()
    fun insLlSltDet(rtocd: String, applNo: String,
                  slotDate: String, slotNo: String, campid: String, campcd: String){
        val dlRepo = LlInstSlotsRepositiry(app,rtocd, applNo, slotDate, slotNo, campid, campcd)
        insLlSltDet.addSource(dlRepo.getData, insLlSltDet::setValue)
    }
}