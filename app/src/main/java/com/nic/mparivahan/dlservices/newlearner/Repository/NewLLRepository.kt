package com.nic.mparivahan.dlservices.ui.newlearner.Repository

import com.nic.mparivahan.dlservices.ui.newlearner.Service.NewLLServices
import okhttp3.RequestBody

class NewLLRepository constructor(private val retrofitService: NewLLServices) {

    /*fun getLearnerLicenceClass(requestBody: RequestBody) =
        retrofitService.getLearnerLicenceClass(requestBody)

    fun getDrivingSchool(requestBody: RequestBody) = retrofitService.getDrivingSchool(requestBody)

    fun getCountry(requestBody: RequestBody) = retrofitService.getCountry(requestBody)

    fun getEducationQualification(requestBody: RequestBody) = retrofitService.getEducationQual(requestBody)

    fun getBloodGroupData(requestBody: RequestBody) = retrofitService.getBloodGroup(requestBody)

    fun postNewLL(requestBody: RequestBody) = retrofitService.submitNewLL(requestBody)*/

    /*fun checkDownloadLL(applicationNo: String, dob: String) = retrofitService.checkLLDownloadAppNo(applicationNo, dob)*/

    //fun checkDownloadLL(requestBody: RequestBody) = retrofitService.checkLLDownloadAppNo(requestBody)

    //Napix Api

    fun getCountry(requestBody: RequestBody, currentTime: String) =
        retrofitService.getCountry(requestBody, currentTime)

    fun getEducationQualification(requestBody: RequestBody, currentTime: String) =
        retrofitService.getEducationQual(requestBody, currentTime)

    fun getBloodGroupData(requestBody: RequestBody, currentTime: String) =
        retrofitService.getBloodGroup(requestBody, currentTime)

    fun getLearnerLicenceClass(requestBody: RequestBody, currentTime: String) =
        retrofitService.getLearnerLicenceClass(requestBody, currentTime)

    fun getDrivingSchool(requestBody: RequestBody, currentTime: String) =
        retrofitService.getDrivingSchool(requestBody, currentTime)

    fun postNewLL(requestBody: RequestBody, currentTime: String) =
        retrofitService.submitNewLL(requestBody, currentTime)

    fun checkPhotoSign(requestBody: RequestBody, currentTime: String) =
        retrofitService.checkLLUploadPhotoSign(requestBody, currentTime)

    fun validateApplNoForDownloadLL(requestBody: RequestBody, currentTime: String) =
        retrofitService.checkLLDownloadAppNo(requestBody, currentTime)

    fun getCampList(requestBody: RequestBody, currentTime: String) =
        retrofitService.getCampList(requestBody, currentTime)

}