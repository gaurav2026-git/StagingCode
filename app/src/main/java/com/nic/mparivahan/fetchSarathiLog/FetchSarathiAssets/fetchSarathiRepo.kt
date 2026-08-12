package com.nic.mparivahan.fetchSarathiLog.FetchSarathiAssets

import okhttp3.RequestBody

class fetchSarathiRepo constructor(private val mSarathiInterface: SarathiInterface) {

    fun fetchSarathiRepo(requestBody: RequestBody, currentTime: String) =
        mSarathiInterface.fetchSarathiinterface(requestBody, currentTime)

    fun dltSarTrans(requestBody: RequestBody, currentTime: String) =
        mSarathiInterface.dltSarathiTransaction(requestBody, currentTime)

}