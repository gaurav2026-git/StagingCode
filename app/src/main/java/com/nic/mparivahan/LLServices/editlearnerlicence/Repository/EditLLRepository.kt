package com.nic.mparivahan.LLServices.editlearnerlicence.Repository

import com.nic.mparivahan.LLServices.editlearnerlicence.Service.EditLearnerServices
import okhttp3.RequestBody

class EditLLRepository constructor(private val retrofitService: EditLearnerServices) {

//    fun getEditLearnerInfo(requestBody: RequestBody) =
//        retrofitService.getEditLearnerInfo(requestBody)
//
//    fun generateOtp(requestBody: RequestBody) =
//        retrofitService.getOtp(requestBody)
//
//    fun validateOtp(requestBody: RequestBody) = retrofitService.verifyOtp(requestBody)
//
//    fun confirmFinalSubmit(requestBody: RequestBody) = retrofitService.finalSubmit(requestBody)


    fun getEditLearnerInfo(requestBody: RequestBody, currentTime: String) =
        retrofitService.getEditLearnerInfo(requestBody, currentTime)
    fun generateOtp(requestBody: RequestBody, currentTime: String) =
        retrofitService.getOtp(requestBody, currentTime)
    fun validateOtp(requestBody: RequestBody, currentTime: String) =
        retrofitService.verifyOtp(requestBody, currentTime)
    fun confirmFinalSubmit(requestBody: RequestBody, currentTime: String) =
        retrofitService.finalSubmit(requestBody, currentTime)

}