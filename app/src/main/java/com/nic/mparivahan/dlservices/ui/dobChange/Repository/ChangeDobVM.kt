package com.nic.mparivahan.dlservices.ui.dobChange.Repository

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MediatorLiveData
import com.nic.mparivahan.dlservices.data.model.duplicatedl.GetAckDetForGivenDLNumberResponse
import com.nic.mparivahan.dlservices.data.model.duplicatedl.GetReasonsTransWiseResponse
import com.nic.mparivahan.dlservices.data.repo.duplicatedl.GetAckDetForGivenDLNumberRepository
import com.nic.mparivahan.dlservices.data.repo.duplicatedl.GetReasonsTransWiseRepository
import com.nic.mparivahan.dlservices.data.repo.replacement.GetAckDetForReplecmentRepository

class ChangeDobVM(val app: Application) : AndroidViewModel(app) {


    var getAckDetForGivenDLNumber: MediatorLiveData<GetAckDetForGivenDLNumberResponse> =
        MediatorLiveData()

    fun getDobChangeForGivenDLNumber(
        dlno: String?,
        dob: String?,
        rtoCodeDLTr: String?,
        changeDobReasonCode: String?,
        changeDobReasonName: String?,
        willtoDonateOrgans: String?,
        dlHolderAltMobMum: String?,
        mobileNumber: String,
        changedDob: String?,
        applcatgDLserReq: String?,
        eKYCId : String, eKYCOpted : String,
        eKYCGender: String, eKYCPhoto: String

    ) {
        try {
            val dlRepo = ChangeDobForGivDLNumberRepository(
                app,
                dlno,
                changedDob,
                rtoCodeDLTr,
                willtoDonateOrgans,
                dlHolderAltMobMum,
                mobileNumber,
                applcatgDLserReq,
                dob,
                changeDobReasonName,
                changeDobReasonCode,
                eKYCId, eKYCOpted, eKYCGender, eKYCPhoto
            )
            getAckDetForGivenDLNumber.addSource(
                dlRepo.dlResponseData,
                getAckDetForGivenDLNumber::setValue
            )

        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}