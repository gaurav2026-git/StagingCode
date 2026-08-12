package com.nic.mparivahan.NewDlScreen.NewApi

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MediatorLiveData
import org.json.JSONObject

class NewDlSlotsModel(val app: Application) : AndroidViewModel(app) {

    var getDlApplicantDet: MediatorLiveData<JSONObject> = MediatorLiveData()
    fun getDlSlotDet(applicationNumber: String, dob: String) {
        val dlRepo = NewDlApplicantDetails(app, applicationNumber, dob)
        getDlApplicantDet.addSource(dlRepo.getData, getDlApplicantDet::setValue)
    }


    var fetchNewDlSlots: MediatorLiveData<JSONObject> = MediatorLiveData()
    fun fetchNewDlSlots(
        applNo: String,
        dob: String,
        rtocd: String,
        campcd: String,
        campid: String,
        trackcd: String,
        selcovs: String,
        sltCatgCovs: String
    ) {
        val dlRepo =  NewDlFetchRepo(app, applNo, dob, rtocd, campcd, campid, trackcd, selcovs, sltCatgCovs)
        fetchNewDlSlots.addSource(dlRepo.getData, fetchNewDlSlots::setValue)
    }

    var saveDlSlot: MediatorLiveData<JSONObject> = MediatorLiveData()
    fun saveDlSlot(
        applNo: String,
        dob: String,
        rtocd: String,
        campcd: String,
        campid: String,
        trackcd: String,
        slotDate: String,
        bookslotstr: String,
        subOfcCd: String
    ) {

        val dlRepo = SaveSlotRepo(
            app,
            applNo,
            dob,
            rtocd,
            campcd,
            campid,
            trackcd,
            slotDate,
            bookslotstr,
            subOfcCd
        )
        saveDlSlot.addSource(dlRepo.getData, saveDlSlot::setValue)
    }

}