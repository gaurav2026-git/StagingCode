package com.nic.mparivahan.dlservices.ui.idp

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MediatorLiveData
import com.nic.mparivahan.dlservices.data.model.duplicatedl.GetAckDetForGivenDLNumberResponse
import com.nic.mparivahan.dlservices.data.model.idp.*
import com.nic.mparivahan.dlservices.data.model.savelog.SaveLogReq
import com.nic.mparivahan.dlservices.data.model.savelog.SaveLogResponse
import com.nic.mparivahan.dlservices.data.repo.SaveLogRepository
import com.nic.mparivahan.dlservices.data.repo.idp.*

class DLIdpVM(val app: Application) : AndroidViewModel(app) {

    var getNationsToApplyFor: MediatorLiveData<GetNationsToApplyForResponse> = MediatorLiveData()
    fun getNationsToApplyFor() {
        try {
            val dlRepo = GetNationsToApplyForRepository(app)
            getNationsToApplyFor.addSource(dlRepo.dlResponseData, getNationsToApplyFor::setValue)

        } catch (e: Exception) {

        }
    }

    var getNatVisaIssbleForNatCodeRepository: MediatorLiveData<GetNatVisaIssbleForNatCodeResponse> =
        MediatorLiveData()

    fun getNatVisaIssbleForNatCode(natCd: String) {
        try {
            val dlRepo = GetNatVisaIssbleForNatCodeRepository(app, natCd)
            getNatVisaIssbleForNatCodeRepository.addSource(
                dlRepo.dlResponseData,
                getNatVisaIssbleForNatCodeRepository::setValue
            )

        } catch (e: Exception) {
        }
    }

    var getIdpCovGrades: MediatorLiveData<GetIdpCovGradesResponse> = MediatorLiveData()
    fun getIdpCovGrades() {
        try {
            val dlRepo = GetIdpCovGradesRepository(app)
            getIdpCovGrades.addSource(dlRepo.dlResponseData, getIdpCovGrades::setValue)

        } catch (e: Exception) {

        }
    }

    var getAckDetForGivenDLNumber: MediatorLiveData<GetAckDetForGivenDLNumberResponse> =
        MediatorLiveData()

    fun getAckDetForGivenDLNumber(reqObj: IdpSubmitRequest) {
        try {
            val dlRepo = GetAckDetForIdpRepository(app, reqObj)
            getAckDetForGivenDLNumber.addSource(
                dlRepo.dlResponseData,
                getAckDetForGivenDLNumber::setValue
            )

        } catch (e: Exception) {

        }
    }


    fun getAckDetForGivenDLNumberGen(reqObj: IdpGenSubmit) {
        try {
            val dlRepo = GetAckDetForIdpGenRepository(app, reqObj)
            getAckDetForGivenDLNumber.addSource(
                dlRepo.dlResponseData,    getAckDetForGivenDLNumber::setValue
            )

        } catch (e: Exception) {

        }
    }

    var getAckDetForGivenDLNumberStaging : MediatorLiveData<GetAckDetForGivenDLNumberResponse> =  MediatorLiveData()

    fun getAckDetForGivenDLNumberStaging(reqObj: IdpSubmitRequestStaging) {
        try {
            val dlRepo = GetAckDetForIdpRepositoryStaging(app, reqObj)
            getAckDetForGivenDLNumberStaging.addSource(dlRepo.dlResponseDataStaging, getAckDetForGivenDLNumberStaging::setValue)

        } catch (e: Exception) {

        }
    }

    fun getAckDetForGivenDLNumberGenStaging(reqObj: IdpGenSubmitStaging) {
        try {
            val dlRepo = GetAckDetForIdpGenRepositoryStaging(app, reqObj)
            getAckDetForGivenDLNumberStaging.addSource(dlRepo.dlResponseDataStaging, getAckDetForGivenDLNumberStaging::setValue)

        } catch (e: Exception) {

        }
    }

    var logResponse: MediatorLiveData<SaveLogResponse> = MediatorLiveData()
    fun saveLogDetails(data: SaveLogReq) {
        try {
            val logRepo = SaveLogRepository(app, data)
            logResponse.addSource(logRepo.responseData, logResponse::setValue)
        } catch (e: Exception) {

        }
    }
}