package com.nic.mparivahan.dlservices.ui.mobileupdate

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MediatorLiveData
import com.nic.mparivahan.dlservices.data.model.mobupdate.DlUpdateMobResponse
import com.nic.mparivahan.dlservices.data.model.mobupdate.GetMobDetailsResponse
import com.nic.mparivahan.dlservices.data.repo.mobupdate.DlGetMobileRepository
import com.nic.mparivahan.dlservices.data.repo.mobupdate.DlUpdateMobileRepository
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*

class DlMobileUpdateVM(val app: Application) : AndroidViewModel(app) {

    var getDlMobStatus: MediatorLiveData<GetMobDetailsResponse> = MediatorLiveData()
    fun getMobileDetails(p2Dob: String, p3Type: String, enc: Boolean, p1DlNumber: String) {
        try {
            val dlRepo = DlGetMobileRepository(app, formatdate(p2Dob), p3Type, enc, p1DlNumber)
            getDlMobStatus.addSource(dlRepo.dlResponseData, getDlMobStatus::setValue)

        } catch (e: Exception) {
        }
    }

    var mobDlUpdateStatus: MediatorLiveData<DlUpdateMobResponse> = MediatorLiveData()
    fun updateMobile(
        p2Dob: String,
        p3Type: String,
        p4OldMob: String,
        enc: Boolean,
        p1DlNumber: String,
        p5NewMob: String
    ) {
        try {
            val dlRepo = DlUpdateMobileRepository(
                app,
                formatdate(p2Dob),
                p3Type,
                p4OldMob,
                enc,
                p1DlNumber,
                p5NewMob
            )
            mobDlUpdateStatus.addSource(dlRepo.dlResponseData, mobDlUpdateStatus::setValue)

        } catch (e: Exception) {
        }
    }

    fun formatdate(fdate: String): String {
        var datetime = ""
        val inputFormat: java.text.DateFormat = SimpleDateFormat("dd-MMM-yyyy")
        val d = SimpleDateFormat("dd-MM-yyyy")
        try {
            val convertedDate: Date = inputFormat.parse(fdate)
            datetime = d.format(convertedDate)
        } catch (e: ParseException) {
        }
        return datetime
    }
}