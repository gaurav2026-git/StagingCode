package com.nic.mparivahan.dlservices.data.repo.hillpackage

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MediatorLiveData

class hillVM(val app: Application) : AndroidViewModel(app) {


/*    var getReasonsTransWise: MediatorLiveData<GetReasonsTransWiseResponse> = MediatorLiveData()
    fun getReasonsTransWise() {
        try {
            val dlRepo = GetReasonsTransWiseRepository(app)
            getReasonsTransWise.addSource(dlRepo.dlResponseData, getReasonsTransWise::setValue)

        } catch (e: Exception) {
        }
    }*/

    var hillRepo: MediatorLiveData<HillResponse> = MediatorLiveData()

    fun submitHillRequest(
        dlno: String?,
        dob: String?,
        rtoCodeDLTr: String?,
        applcatgDLserReq: String?,
        dlHolderAltMobMum: String?,
        willtoDonateOrgans: String?,
        mobileNumber : String?,
        declaringcheck: String?,
        hillcertificate: String?,
        hillissueDate: String?,
        hillvalidFrom: String?,
        hillvalidTo: String?,
        hilldrivingschool: String?,
        hillissby: String?,
        agentId: String?,
        agentIpAddress: String?,
        agentPwd: String?,
        agentServiceName: String?,
        eKYCId: String, eKYCOpted: String,
        eKYCGender: String, eKYCPhoto: String

    ) {
        try {
            val dlRepo = HillRepo(
                app,
                dlno,
                dob,
                rtoCodeDLTr,
                applcatgDLserReq,
                dlHolderAltMobMum,
                willtoDonateOrgans,
                mobileNumber,
                declaringcheck,
                hillcertificate,
                hillissueDate,
                hillvalidFrom,
                hillvalidTo,
                hilldrivingschool,
                hillissby,
                agentId,
                agentIpAddress,
                agentPwd,
                agentServiceName,
                eKYCId, eKYCOpted,
                eKYCGender, eKYCPhoto

            )

            hillRepo.addSource(
                dlRepo.dlResponseData,
                hillRepo::setValue
            )

        } catch (e: Exception) {
        }
    }


}