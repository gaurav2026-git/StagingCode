package com.nic.mparivahan.dlservices.ui.photoandsign

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MediatorLiveData
import com.nic.mparivahan.dlservices.data.model.*
import com.nic.mparivahan.dlservices.data.model.temp.DLRenewalPhotoNSignatureResponse
import com.nic.mparivahan.dlservices.data.repo.DlRenewalStatusRepository
import com.nic.mparivahan.dlservices.data.repo.GetDlRenewPhotoAndSignRepository
import com.nic.mparivahan.dlservices.data.repo.UploadDlRenewPhotoAndSignRepository
import com.nic.mparivahan.dlservices.ui.acknow.DlApplStatusRepository
import com.nic.mparivahan.dlservices.ui.acknow.DlApplStatusResponse
import com.nic.mparivahan.dlservices.utilities.formatdate

class DlPhotoAndSignVM(val app: Application) : AndroidViewModel(app) {

    var getApplStatus: MediatorLiveData<DlApplStatusResponse> = MediatorLiveData()
    fun checkApplStatus(applNo: String, dob: String) {
        try {
            val dlRepo = DlApplStatusRepository(app, applNo, dob)
            getApplStatus.addSource(dlRepo.getData, getApplStatus::setValue)
        } catch (e: Exception) {

        }
    }

    var getDlApplStatus: MediatorLiveData<DlApplStatusDto> = MediatorLiveData()
    fun checkDlStatus(applNo: String, dob: String) {
        try {
            val dlRepo = DlRenewalStatusRepository(
                app, DlStatusRequest(
                    applNo,
                    formatdate(dob, "dd-MM-yyyy", "dd/MM/yyyy")
                )
            )
            getDlApplStatus.addSource(dlRepo.dlResponseData, getDlApplStatus::setValue)

        } catch (e: Exception) {

        }
    }

    var dlApplPhotoSignDetails: MediatorLiveData<DlPhotoStatusDycryResponse> = MediatorLiveData()
    fun getApplPhotoSignDetails(applNo: String) {
        try {
            val dlRepo = GetDlRenewPhotoAndSignRepository(app, applNo)
            dlApplPhotoSignDetails.addSource(
                dlRepo.dlResponseData,
                dlApplPhotoSignDetails::setValue
            )

        } catch (e: Exception) {

        }
    }

    fun getApplPhotoSignDetails(applNo: String, applDob: String, applRtoCd: String) {
        try {
            val dlRepo = GetDlRenewPhotoAndSignRepository(app, applNo, applDob, applRtoCd)
            dlApplPhotoSignDetails.addSource(
                dlRepo.dlResponseData,
                dlApplPhotoSignDetails::setValue
            )

        } catch (e: Exception) {

        }
    }

    var uploadApplPhotoSign: MediatorLiveData<com.nic.mparivahan.dlservices.data.model.temp.PhotoDto> =
        MediatorLiveData()

    fun uploadApplPhotoSign(
        applNo: String,
        applDob: String,
        applStateCd: String,
        applPhoto: String,
        applSign: String,
        status: Int
    ) {
        try {
            val dlRepo = UploadDlRenewPhotoAndSignRepository(
                app,
                applNo,
                applDob,
                applStateCd,
                applPhoto,
                applSign,
                status
            )
            uploadApplPhotoSign.addSource(dlRepo.dlResponseData, uploadApplPhotoSign::setValue)

        } catch (e: Exception) {

        }
    }

}