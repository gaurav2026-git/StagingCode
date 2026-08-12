package com.nic.mparivahan.Notifications

import okhttp3.RequestBody

class LocationRepository constructor(private val retrofitService: LocationNotiication){
    fun getNotificationLocation(requestBody: RequestBody,timeStamp:String) = retrofitService.getNotificationLocation(requestBody,timeStamp)
}