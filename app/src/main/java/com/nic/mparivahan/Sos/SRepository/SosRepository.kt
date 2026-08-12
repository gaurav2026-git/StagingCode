package com.nic.mparivahan.Sos.SRepository

import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Sos.NetworkServices.SOSService
import okhttp3.RequestBody

class SosRepository constructor(private val sosService: SOSService) {
    fun getRelationMaster(requestBody: RequestBody, currentTime: String) =
        sosService.getRelationMaster(NapixCons.getNexGenMaster()+"service/getRelationMast",requestBody, currentTime)

    fun getContactList(requestBody: RequestBody, currentTime: String) =
        sosService.getContactList(requestBody, currentTime)

    fun saveEmgContact(requestBody: RequestBody, currentTime: String) =
        sosService.saveEmgContact(requestBody, currentTime)

    fun updatesos(requestBody: RequestBody, currentTime: String) =
        sosService.updatesos(requestBody, currentTime)

    fun deletContact(requestBody: RequestBody, currentTime: String) =
        sosService.deletContact(requestBody, currentTime)


}