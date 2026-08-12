package com.nic.mparivahan.PushNoti

import okhttp3.RequestBody

class NotRepo constructor(private val mNotInterface: NotInterface) {
    fun fetcNotRes(requestBody: RequestBody, currentTime: String) =
        mNotInterface.notInterfaceFun(requestBody, currentTime)

    fun notDelRepo(requestBody: RequestBody, currentTime: String) =
        mNotInterface.notDelInterface(requestBody, currentTime)
}