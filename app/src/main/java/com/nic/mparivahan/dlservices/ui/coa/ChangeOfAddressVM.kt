package com.nic.mparivahan.dlservices.ui.coa

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MediatorLiveData
import com.nic.mparivahan.dlservices.data.model.*
import com.nic.mparivahan.dlservices.data.repo.*

class ChangeOfAddressVM(val app: Application) : AndroidViewModel(app) {

    var dlStateResponse: MediatorLiveData<StateResponse> = MediatorLiveData()
    fun getState() {
        try {
            val dlStateRepo = DlStateRepository(app)
            dlStateResponse.addSource(dlStateRepo.dlResponseData, dlStateResponse::setValue)
        } catch (e: Exception) {
        }
    }

    var dlDistResponse: MediatorLiveData<DistResponse> = MediatorLiveData()
    fun getDistrict(stateCd: String) {
        try {
            val dlDistRepo = DlDistrictsRepository(app, stateCd)
            dlDistResponse.addSource(dlDistRepo.dlResponseData, dlDistResponse::setValue)
        } catch (e: Exception) {
        }
    }

    var dlTalukaResponse: MediatorLiveData<TalukaResponse> = MediatorLiveData()
    fun getTaluka(stateCd: String, distCd: String) {
        try {
            val dlDistRepo = DlTalukaRepository(app, stateCd, distCd)
            dlTalukaResponse.addSource(dlDistRepo.dlResponseData, dlTalukaResponse::setValue)
        } catch (e: Exception) {
        }
    }

    var dlVillageOrTownResponse: MediatorLiveData<VillageOrTownResponse> = MediatorLiveData()
    fun getVillageOrTown(
        stateCd: String,
        distCd: String,
        subDistCd: String,
        villageOrTown: String
    ) {
        try {
            val dlDistRepo =
                DlVillageOrTownRepository(app, stateCd, distCd, subDistCd, villageOrTown)
            dlVillageOrTownResponse.addSource(
                dlDistRepo.dlResponseData,
                dlVillageOrTownResponse::setValue
            )
        } catch (e: Exception) {
        }
    }

    var dlSubmitResponse: MediatorLiveData<DlRenewalSaveDto> = MediatorLiveData()

    fun submitDlDetails(
        dlno: String,
        dob: String,
        rtoCodeDLTr: String,
        applcatgDLserReq: String,
        changeOfAddReq: String,
        perHouseNo: String,
        perStreet: String,
        perLocation: String,
        permVillageOrTown: String,
        perSubDistrict: String,
        perDistrict: String,
        perState: String,
        perPinCode: String,
        presHouseNo: String,
        presStreet: String,
        presLocation: String,
        presVillageOrTown: String,
        presSubDistrict: String,
        presDistrict: String,
        presState: String,
        presPincode: String,
        agentId: String,
        agentIpAddress: String,
        agentPwd: String,
        agentServiceName: String,
        mobileNumber: String,
        eKYCId: String,
        eKYCOpted: String,
        eKYCGender: String,
        eKYCPhoto: String

    ) {
        try {
            val dlRepo = DlCOASaveRepository(app, dlno, dob, rtoCodeDLTr, applcatgDLserReq, changeOfAddReq,
                perHouseNo, perStreet, perLocation, permVillageOrTown, perSubDistrict, perDistrict,  perState,
                perPinCode, presHouseNo, presStreet, presLocation, presVillageOrTown,  presSubDistrict, presDistrict,
                presState, presPincode, agentId, agentIpAddress, agentPwd, agentServiceName, mobileNumber,
                eKYCId,
                eKYCOpted,
                eKYCGender,
                eKYCPhoto
            )
            dlSubmitResponse.addSource(dlRepo.dlResponseData, dlSubmitResponse::setValue)
        } catch (e: Exception) {
        }
    }

}