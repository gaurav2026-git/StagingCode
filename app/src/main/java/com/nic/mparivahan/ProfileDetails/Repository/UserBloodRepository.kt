package com.nic.mparivahan.ProfileDetails.Repository

import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.ProfileDetails.ProfileInterface.UserBloodDetails
import okhttp3.RequestBody

class UserBloodRepository constructor(private val retrofitService: UserBloodDetails)
{

    fun getBloodDetails(requestBody: RequestBody,timeStamp:String) = retrofitService.getBloodDetails(NapixCons.getNexGenMaster()+"service/getBloodGroupMast",requestBody,timeStamp)
    fun saveProfileDetails(requestBody: RequestBody,timeStamp:String) = retrofitService.saveProfileDetails(requestBody,timeStamp)
    fun updateCitizenProfile(requestBody: RequestBody,timeStamp:String) = retrofitService.updateCitizenProfile(requestBody,timeStamp)
    fun getCitizenProfile(requestBody: RequestBody,timeStamp:String) = retrofitService.getCitizenProfile(requestBody,timeStamp)
    fun uploadProfileImg(requestBody: RequestBody,timeStamp:String) = retrofitService.uploadProfileImg(requestBody,timeStamp)
    fun fetchProfileImg(requestBody: RequestBody,timeStamp:String) = retrofitService.fetchProfileImg(requestBody,timeStamp)
    fun saveStateRepo(requestBody: RequestBody,timeStamp:String) = retrofitService.updatestateInterface(requestBody,timeStamp)
}