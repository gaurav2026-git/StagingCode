package com.nic.mparivahan.RC.Repository

import com.nic.mparivahan.APIController
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.NexGenCons.NapixCons.Companion.validCtzUserSignUp
import com.nic.mparivahan.RC.RcInterface.RcService
import okhttp3.RequestBody

class RcRepository constructor(private val retrofitService: RcService) {

    fun getRcValues(requestBody: RequestBody, currentTime: String) = retrofitService.getRcValues(
        NapixCons.getNexgenNrapi() + APIController.getInstance().GetSearchDocDetails(),
        requestBody,
        currentTime
    )

    fun validateRc(requestBody: RequestBody, currentTime: String) = retrofitService.validateRc(
        NapixCons.getNexgenNrapi() + APIController.getInstance().ValidateRC(),
        requestBody,
        currentTime
    )

    fun UpdateVirtualRC(requestBody: RequestBody, currentTime: String) =
        retrofitService.UpdateVirtualRC(
            NapixCons.getNexgenNrapi() + APIController.getInstance().VirtualRC(),
            requestBody,
            currentTime
        )


//    fun createVirtualDoc(requestBody: RequestBody, currentTime: String) = retrofitService.createVirtualDoc(NapixCons.getNexGenVirtual()+"service/createVirtualDocs",requestBody, currentTime)

    fun getUserDetails(requestBody: RequestBody, currentTime: String) =
        retrofitService.getUserDetails(validCtzUserSignUp(), requestBody, currentTime)

    fun sharedDoc(requestBody: RequestBody, currentTime: String) = retrofitService.sharedDoc(
        NapixCons.getNexGenVirtual() + "service/createSharedDoc",
        requestBody,
        currentTime
    )

    fun getSharedDoc(requestBody: RequestBody, currentTime: String) = retrofitService.getSharedDoc(
        NapixCons.getNexGenVirtual() + "service/getSharedDocList",
        requestBody,
        currentTime
    )

    fun deletSharedDoc(requestBody: RequestBody, currentTime: String) =
        retrofitService.deletSharedDoc(
            NapixCons.getNexGenVirtual() + "service/deleteSharedDoc",
            requestBody,
            currentTime
        )

    fun getVirtualDocDetails(requestBody: RequestBody, currentTime: String) =
        retrofitService.getVirtualDocDetails(
            NapixCons.getNexGenVirtual() + "service/getVirtualDocs",
            requestBody,
            currentTime
        )

    fun deletMyDoc(requestBody: RequestBody, currentTime: String) = retrofitService.deletMyDoc(
        NapixCons.getNexGenVirtual() + "service/deactivateVirtualDocs",
        requestBody,
        currentTime
    )

    fun updateVirtualDoc(requestBody: RequestBody, currentTime: String) =
        retrofitService.updateVirtualDoc(
            NapixCons.getNexGenVirtual() + "service/updateVirtualDocs",
            requestBody,
            currentTime
        )

}