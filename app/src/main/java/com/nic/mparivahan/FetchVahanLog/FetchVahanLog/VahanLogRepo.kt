package com.nic.mparivahan.FetchVahanLog.FetchVahanLog

import okhttp3.RequestBody

class VahanLogRepo constructor(private val mVahanInterface: VahanInterface) {

    fun fetchVahanRepo(requestBody: RequestBody, currentTime: String) =
        mVahanInterface.fetchVahanLogDetails(requestBody, currentTime)

    fun dltVahanTrans(requestBody: RequestBody, currentTime: String) =
        mVahanInterface.dltVahanTransaction(requestBody, currentTime)

}