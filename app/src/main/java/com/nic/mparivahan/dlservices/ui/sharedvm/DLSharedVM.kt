package com.nic.mparivahan.dlservices.ui.sharedvm

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MediatorLiveData
import com.nic.mparivahan.Sarathi.ChangePhotoSignature.PhotoSignRepo
import com.nic.mparivahan.dlservices.data.RenewalServicesFiles.DuplicateDlGenRepo
import com.nic.mparivahan.dlservices.data.RenewalServicesFiles.ReplaceDlRepo
import com.nic.mparivahan.dlservices.data.RenewalServicesFilesCoa.DuplicateDlCoaRepo
import com.nic.mparivahan.dlservices.data.RenewalServicesFilesCoa.ReplaceDlCoaRepo
import com.nic.mparivahan.dlservices.data.model.duplicatedl.GetAckDetForGivenDLNumberResponse
import com.nic.mparivahan.dlservices.data.model.duplicatedl.GetReasonsTransWiseResponse
import com.nic.mparivahan.dlservices.data.repo.duplicatedl.GetAckDetForGivenDLNumberRepository
import com.nic.mparivahan.dlservices.data.repo.duplicatedl.GetReasonsTransWiseRepository
import com.nic.mparivahan.dlservices.data.repo.replacement.GetAckDetForReplecmentRepository
import com.nic.mparivahan.dlservices.ui.changeName.ChangeNameRepo

class DLSharedVM(val app: Application) : AndroidViewModel(app) {

    /*var getDLLastEndRTOData : MediatorLiveData<GetLastRtoDuplicateDlResponse> = MediatorLiveData()
    fun getDLLastEndRTODetForGivenDLNumber(dlNumber: String, dob: String) {
        val dlRepo = GetDlEndLastRtoRepository(app, dlNumber, dob)
        getDLLastEndRTOData.addSource(dlRepo.dlResponseData, getDLLastEndRTOData::setValue)
    }*/

    var getReasonsTransWise: MediatorLiveData<GetReasonsTransWiseResponse> = MediatorLiveData()
    fun getReasonsTransWise(transCode: String) {
        try {
            val dlRepo = GetReasonsTransWiseRepository(app, transCode)
            getReasonsTransWise.addSource(dlRepo.dlResponseData, getReasonsTransWise::setValue)

        } catch (e: Exception) {
        }
    }

    var getAckDetForGivenDLNumber: MediatorLiveData<GetAckDetForGivenDLNumberResponse> =
        MediatorLiveData()

    fun getAckDetForGivenDLNumber(
        dlno: String?, dob: String?,
        rtoCodeDLTr: String?, dupDlReasonCode: String?, dupDlReasonName: String?,
        willtoDonateOrgans: String?, dlHolderAltMobMum: String?, mobileNumber: String,
        eKYCId: String, eKYCOpted: String,
        eKYCGender: String, eKYCPhoto: String

    ) {
        try {
            val dlRepo = GetAckDetForGivenDLNumberRepository(
                app,
                dlno,
                dob,
                rtoCodeDLTr,
                dupDlReasonCode,
                dupDlReasonName,
                willtoDonateOrgans,
                dlHolderAltMobMum,
                mobileNumber,
                eKYCId, eKYCOpted,
                eKYCGender, eKYCPhoto

            )
            getAckDetForGivenDLNumber.addSource(
                dlRepo.dlResponseData,
                getAckDetForGivenDLNumber::setValue
            )

        } catch (e: Exception) {
        }
    }

    var getAckDetForReplacement: MediatorLiveData<GetAckDetForGivenDLNumberResponse> =
        MediatorLiveData()

    fun getAckDetForReplacement(
        dlno: String?, dob: String?,
        rtoCodeDLTr: String?, dupDlReasonCode: String?, dupDlReasonName: String?,
        willtoDonateOrgans: String?, dlHolderAltMobMum: String?, mobileNumber: String,
        eKYCId: String, eKYCOpted: String,
        eKYCGender: String, eKYCPhoto: String

    ) {
        try {
            val dlRepo = GetAckDetForReplecmentRepository(
                app,
                dlno,
                dob,
                rtoCodeDLTr,
                dupDlReasonCode,
                dupDlReasonName,
                willtoDonateOrgans, dlHolderAltMobMum, mobileNumber,
                eKYCId, eKYCOpted,
                eKYCGender, eKYCPhoto

            )
            getAckDetForReplacement.addSource(
                dlRepo.dlResponseData,
                getAckDetForReplacement::setValue
            )

        } catch (e: Exception) {
        }
    }

    var changeNameVal: MediatorLiveData<GetAckDetForGivenDLNumberResponse> =
        MediatorLiveData()

    fun changeNameRepo(
        applcatgDLserReq: String?,
        dlHolderAltMobMum: String?,
        dlno: String?,
        dob: String?,
        rtoCodeDLTr: String?,
        willtoDonateOrgans: String?,
        relationType: String?,
        conDlReasonCode: Int,
        conDlReasonName: String?,
        dlHolderNaturalName: String?,
        conEffdate: String,
        applFirstName: String?,
        applLastName: String?,
        relFirstName: String,
        relLastName: String,
        mobileNumber: String,
        agentId: String,
        agentPwd: String,
        agentIpAddress: String,
        agentServiceName: String,
        eKYCId: String,
        eKYCOpted: String,
        eKYCGender: String,
        eKYCPhoto: String
    ) {
        try {
            val dlRepo = ChangeNameRepo(
                app,
                applcatgDLserReq, dlHolderAltMobMum,
                dlno, dob, rtoCodeDLTr,
                willtoDonateOrgans, relationType, conDlReasonCode,
                conDlReasonName, dlHolderNaturalName, conEffdate,
                applFirstName, applLastName, relFirstName,
                relLastName, mobileNumber, agentId, agentPwd, agentIpAddress,
                agentServiceName, eKYCId, eKYCOpted,
                eKYCGender, eKYCPhoto
            )
            changeNameVal.addSource(
                dlRepo.dlResponseData,
                changeNameVal::setValue
            )

        } catch (e: Exception) {
        }
    }

    var dupChangeAddGenesis: MediatorLiveData<GetAckDetForGivenDLNumberResponse> =
        MediatorLiveData()

    fun DupChangeAddGenesis(
        dlNo: String,
        dob: String,
        lastEndorseRTOCode: String,
        dlHolderAltMobMum: String,
        willingToRelocate: String,
        dupDlReasonCode: String,
        dupDlReasonName: String,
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
        eKYCId: String,
        eKYCOpted: String,
        eKYCGender: String,
        eKYCapplicantPhoto: String,
        applcatgDLserReq: String
    ) {
        try {
            val mDuplicateDlGenRepo = DuplicateDlGenRepo(
                app,
                dlNo,
                dob,
                lastEndorseRTOCode,
                dlHolderAltMobMum,
                willingToRelocate,
                dupDlReasonCode,
                dupDlReasonName,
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
                eKYCId,
                eKYCOpted,
                eKYCGender,
                eKYCapplicantPhoto,
                applcatgDLserReq
            )
            dupChangeAddGenesis.addSource(
                mDuplicateDlGenRepo.dlResponseData,
                dupChangeAddGenesis::setValue
            )

        } catch (e: Exception) {
        }
    }

    var dupCoa: MediatorLiveData<GetAckDetForGivenDLNumberResponse> = MediatorLiveData()
    fun dupCoaFun(
        dlNo: String,
        dob: String,
        lastEndorseRTOCode: String,
        dlHolderAltMobMum: String,
        willingToRelocate: String,
        dupDlReasonCode: String,
        dupDlReasonName: String,
        applcatgDLserReq: String,
        changeOfAddReq: String,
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
        eKYCId: String,
        eKYCOpted: String,
        eKYCGender: String,
        eKYCapplicantPhoto: String
    ) {
        try {
            val mDuplicateDlCoaRepo = DuplicateDlCoaRepo(
                app,
                dlNo,
                dob,
                lastEndorseRTOCode,
                dlHolderAltMobMum,
                willingToRelocate,
                dupDlReasonCode,
                dupDlReasonName,
                applcatgDLserReq,
                changeOfAddReq,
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
                eKYCId,
                eKYCOpted,
                eKYCGender,
                eKYCapplicantPhoto
            )
            dupCoa.addSource(mDuplicateDlCoaRepo.dlResponseData, dupCoa::setValue)

        } catch (e: Exception) {
        }
    }

    var repChangeAddGen: MediatorLiveData<GetAckDetForGivenDLNumberResponse> = MediatorLiveData()
    fun repChangeAddGenFun(
        dlNo: String,
        dob: String,
        lastEndorseRTOCode: String,
        alterMob: String,
        willingToRelocate: String,
        dupDlReasonCode: String,
        changeOfAddReq: String,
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
        applcatgDLserReq: String,
        agentServiceName: String,
        agentIpAddress: String,
        agentPwd: String,
        agentId: String,
        eKYCId: String,
        eKYCOpted: String,
        eKYCGender: String,
        eKYCapplicantPhoto: String
    ) {
        try {
            val mReplaceDlRepo = ReplaceDlRepo(
                app,
                dlNo,
                dob,
                lastEndorseRTOCode,
                alterMob,
                willingToRelocate,
                dupDlReasonCode,
                changeOfAddReq,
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
                applcatgDLserReq,
                agentServiceName,
                agentIpAddress,
                agentPwd,
                agentId,
                eKYCId,
                eKYCOpted,
                eKYCGender,
                eKYCapplicantPhoto
            )
            repChangeAddGen.addSource(mReplaceDlRepo.dlResponseData, repChangeAddGen::setValue)

        } catch (e: Exception) {
        }
    }

    var repCoa: MediatorLiveData<GetAckDetForGivenDLNumberResponse> = MediatorLiveData()
    fun repCoaFun(
        dlNo: String,
        dob: String,
        lastEndorseRTOCode: String,
        alterMob: String,
        willingToRelocate: String,
        dupDlReasonCode: String,
        dupDlReasonName: String,
        applcatgDLserReq: String,
        changeOfAddReq: String,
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
        eKYCId: String,
        eKYCOpted: String,
        eKYCGender: String,
        eKYCapplicantPhoto: String
    ) {
        try {
            val mReplaceDlCoaRepo = ReplaceDlCoaRepo(
                app,
                dlNo,
                dob,
                lastEndorseRTOCode,
                alterMob,
                willingToRelocate,
                dupDlReasonCode,
                dupDlReasonName,
                applcatgDLserReq,
                changeOfAddReq,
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
                eKYCId,
                eKYCOpted,
                eKYCGender,
                eKYCapplicantPhoto
            )
            repCoa.addSource(mReplaceDlCoaRepo.dlResponseData, repCoa::setValue)

        } catch (e: Exception) {
        }
    }

    var photoSign: MediatorLiveData<GetAckDetForGivenDLNumberResponse> =  MediatorLiveData()
    fun photoSignFn(
        dlno: String?, dob: String?,
        rtoCodeDLTr: String?, dupDlReasonCode: String?, dupDlReasonName: String?
    ) {
        try {
            val mPhotoSignRepo = PhotoSignRepo(
                app,
                dlno, dob,
                rtoCodeDLTr,
                dupDlReasonCode, dupDlReasonName
            )
            photoSign.addSource(
                mPhotoSignRepo.dlResponseData,
                photoSign::setValue
            )

        } catch (e: Exception) {
        }
    }

}