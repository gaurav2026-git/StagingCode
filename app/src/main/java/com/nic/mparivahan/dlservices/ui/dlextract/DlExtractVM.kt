package com.nic.mparivahan.dlservices.ui.dlextract

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MediatorLiveData
import com.nic.mparivahan.dlservices.data.model.duplicatedl.GetAckDetEx
import com.nic.mparivahan.dlservices.data.model.duplicatedl.GetReasonsTransWiseResponse
import com.nic.mparivahan.dlservices.ui.dlextract.NonSarathi.GetAckNumberGen

class DlExtractVM(val app: Application) : AndroidViewModel(app) {

    var getReasonsTransWise: MediatorLiveData<GetReasonsTransWiseResponse> = MediatorLiveData()

    fun getReasonsTransWise() {
        try {
            val dlRepo = DlExtractReasons(app)
            getReasonsTransWise.addSource(dlRepo.dlResponseData, getReasonsTransWise::setValue)
        } catch (e: Exception) {
        }
    }

    var mGetAckDetResponse: MediatorLiveData<GetAckDetEx> =
        MediatorLiveData()

    fun getExtractDl(
        dlno: String?, dob: String?,
        rtoCodeDLTr: String?, dupDlReasonCode: String?, dupDlReasonName: String?,
        willtoDonateOrgans: String?, dlHolderAltMobMum: String?, mobileNumber : String,
        eKYCId: String,
        eKYCOpted: String,
        eKYCGender: String,
        eKYCPhoto: String

    ) {
        try {
            val dlRepo = GetAckNumber(
                app,
                dlno,
                dob,
                rtoCodeDLTr,
                dupDlReasonCode,
                dupDlReasonName,
                willtoDonateOrgans,
                dlHolderAltMobMum,
                mobileNumber,
                eKYCId,
                eKYCOpted,
                eKYCGender,
                eKYCPhoto
            )

            mGetAckDetResponse.addSource(dlRepo.dlResponseData,  mGetAckDetResponse::setValue)

        } catch (e: Exception) {
        }
    }

    fun getExtractDlGen(
        dlno: String?, dob: String?,
        rtoCodeDLTr: String?, dupDlReasonCode: String?, dupDlReasonName: String?,
        willtoDonateOrgans: String?, dlHolderAltMobMum: String?,
        presHouseNo : String, presStreet : String, presLocation : String, presVillageOrTown : String, presSubDistrict : String,
        presDistrict : String,  presState : String, presPincode : String, perHouseNo : String, perStreet : String,
        perLocation : String, permVillageOrTown : String, perSubDistrict : String,
        perDistrict : String, perState : String, perPinCode : String, mobileNumber : String,
        eKYCId: String,
        eKYCOpted: String,
        eKYCGender: String,
        eKYCPhoto: String


    ) {
        try {
            val dlRepo = GetAckNumberGen(
                app,
                dlno,
                dob,
                rtoCodeDLTr,
                dupDlReasonCode,
                dupDlReasonName,
                willtoDonateOrgans,
                dlHolderAltMobMum,
                presHouseNo, presStreet, presLocation, presVillageOrTown, presSubDistrict, presDistrict,
                presState, presPincode, perHouseNo, perStreet, perLocation, permVillageOrTown, perSubDistrict,
                perDistrict, perState, perPinCode, mobileNumber,
                eKYCId,
                eKYCOpted,
                eKYCGender,
                eKYCPhoto

            )

            mGetAckDetResponse.addSource(dlRepo.dlResponseData,  mGetAckDetResponse::setValue)

        } catch (e: Exception) {
        }
    }
}