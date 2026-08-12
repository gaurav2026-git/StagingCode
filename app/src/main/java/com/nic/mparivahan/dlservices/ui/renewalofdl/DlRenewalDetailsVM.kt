package com.nic.mparivahan.dlservices.ui.renewalofdl

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MediatorLiveData
import com.nic.mparivahan.dlservices.data.RenewalServicesFiles.RenewalCOAGenRepo
import com.nic.mparivahan.dlservices.data.RenewalServicesFilesCoa.RenewalCOARepo
import com.nic.mparivahan.dlservices.data.model.DlRenewalSaveDto
import com.nic.mparivahan.dlservices.data.model.duplicatedl.GetAckDetForGivenDLNumberResponse
import com.nic.mparivahan.dlservices.data.repo.DlRenewalDetailsSaveRepository
import com.nic.mparivahan.dlservices.ui.renewalofdl.Revalidation.RenewalCoaValidation
import com.nic.mparivahan.dlservices.ui.renewalofdl.Revalidation.RenewalGenY
import com.nic.mparivahan.dlservices.ui.renewalofdl.Revalidation.RenewalGenYRepo
import com.nic.mparivahan.dlservices.ui.renewalofdl.Revalidation.RenewalValidationCoaRepo

class DlRenewalDetailsVM(val app: Application) : AndroidViewModel(app) {

    var dlSubmitResponse: MediatorLiveData<DlRenewalSaveDto> = MediatorLiveData()

    fun submitDlDetails(
            dlNumber: String,
            dob: String,
            rtoCode: String,
            selectedDLSerList: Map<String?, String?>?,
            applcatgDLserReq: String, mobileNumber: String,
            eKYCId: String, eKYCOpted: String,
            eKYCGender: String, eKYCPhoto: String

    ) {
        try {
            val dlRepo = DlRenewalDetailsSaveRepository(
                    app,
                    dlNumber,
                    dob,
                    rtoCode,
                    selectedDLSerList,
                    applcatgDLserReq,
                    mobileNumber,
                    eKYCId, eKYCOpted,
                    eKYCGender, eKYCPhoto

            )
            dlSubmitResponse.addSource(dlRepo.dlResponseData, dlSubmitResponse::setValue)

        } catch (e: Exception) {

        }
    }

    var reValidationDl: MediatorLiveData<GetAckDetForGivenDLNumberResponse> = MediatorLiveData()
    fun reValidationDlFun(reqObj: RenewalValidation) {
        try {
            val dlRepo = RenewalValidationRepo(app, reqObj)
            reValidationDl.addSource(dlRepo.dlResponseData, reValidationDl::setValue)

        } catch (e: Exception) {

        }
    }

    var reValidationDlCoa: MediatorLiveData<GetAckDetForGivenDLNumberResponse> = MediatorLiveData()
    fun reValidationDlCoaFun(reqObj: RenewalCoaValidation) {
        try {
            val dlRepo = RenewalValidationCoaRepo(app, reqObj)
            reValidationDlCoa.addSource(dlRepo.dlResponseData, reValidationDlCoa::setValue)

        } catch (e: Exception) {

        }
    }

    var reValidationY: MediatorLiveData<GetAckDetForGivenDLNumberResponse> = MediatorLiveData()
    fun reValY(reqObj: RenewalGenY) {
        try {
            val dlRepo = RenewalGenYRepo(app, reqObj)
            reValidationY.addSource(dlRepo.dlResponseData, reValidationY::setValue)

        } catch (e: Exception) {

        }
    }


    var renewalCOAGenNew: MediatorLiveData<GetAckDetForGivenDLNumberResponse> = MediatorLiveData()
    fun renewalCOAGenNewFun(dlno: String,
                            dob: String,
                            rtoCodeDLTr: String,
                            dlHolderAltMobMum: String,
                            willtoDonateOrgans: String,
                            perHouseNo: String,
                            perStreet: String,
                            perLocation: String,
                            permVillageOrTown: String,
                            perDistrict: String,
                            perSubDistrict: String,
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
                            mobileNumber: String,
                            agentServiceName: String,
                            agentIpAddress: String,
                            agentPwd: String,
                            agentId: String,
                            applcatgDLserReq: String,
                            eKYCId: String,
                            eKYCGender: String,
                            eKYCOpted: String,
                            eKYCapplicantPhoto: String) {
        try {
            val mRenewalCOAGenRepo = RenewalCOAGenRepo(app, dlno,
                    dob,
                    rtoCodeDLTr,
                    dlHolderAltMobMum,
                    willtoDonateOrgans,
                    perHouseNo,
                    perStreet,
                    perLocation,
                    permVillageOrTown,
                    perDistrict,
                    perSubDistrict,
                    perState,
                    perPinCode,
                    presHouseNo,
                    presStreet,
                    presLocation,
                    presVillageOrTown,
                    presSubDistrict,
                    presDistrict,
                    presState,
                    presPincode,
                    mobileNumber,
                    agentServiceName,
                    agentIpAddress,
                    agentPwd,
                    agentId,
                    applcatgDLserReq,
                    eKYCId,
                    eKYCGender,
                    eKYCOpted,
                    eKYCapplicantPhoto
            )
            renewalCOAGenNew.addSource(mRenewalCOAGenRepo.dlResponseData, renewalCOAGenNew::setValue)

        } catch (e: Exception) {
        }
    }

    var renewalCOANew: MediatorLiveData<GetAckDetForGivenDLNumberResponse> = MediatorLiveData()
    fun renewalCOANewFun(dlno: String,
                         dob: String,
                         rtoCodeDLTr: String,
                         dlHolderAltMobMum: String,
                         willtoDonateOrgans: String,
                         perHouseNo: String,
                         perStreet: String,
                         perLocation: String,
                         permVillageOrTown: String,
                         perDistrict: String,
                         perSubDistrict: String,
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
                         mobileNumber: String,
                         agentServiceName: String,
                         agentIpAddress: String,
                         agentPwd: String,
                         agentId: String,
                         applcatgDLserReq: String,
                         eKYCId: String,
                         eKYCGender: String,
                         eKYCOpted: String,
                         eKYCapplicantPhoto: String
    ) {
        try {
            val mRenewalCOARepo = RenewalCOARepo(app,
                    dlno,
                    dob,
                    rtoCodeDLTr,
                    dlHolderAltMobMum,
                    willtoDonateOrgans,
                    perHouseNo,
                    perStreet,
                    perLocation,
                    permVillageOrTown,
                    perDistrict,
                    perSubDistrict,
                    perState,
                    perPinCode,
                    presHouseNo,
                    presStreet,
                    presLocation,
                    presVillageOrTown,
                    presSubDistrict,
                    presDistrict,
                    presState,
                    presPincode,
                    mobileNumber,
                    agentServiceName,
                    agentIpAddress,
                    agentPwd,
                    agentId,
                    applcatgDLserReq,
                    eKYCId,
                    eKYCGender,
                    eKYCOpted,
                    eKYCapplicantPhoto
            )
            renewalCOANew.addSource(mRenewalCOARepo.dlResponseData, renewalCOANew::setValue)

        } catch (e: Exception) {
        }
    }
}