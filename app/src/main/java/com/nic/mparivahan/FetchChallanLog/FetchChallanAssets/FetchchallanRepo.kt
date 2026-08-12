package com.nic.mparivahan.FetchChallanLog.FetchChallanAssets

import okhttp3.RequestBody

class FetchchallanRepo constructor(private val mFetchChallaInterface: FetchChallaInterface) {

    fun fetchChallanRepo(requestBody: RequestBody, currentTime: String) =
        mFetchChallaInterface.fetchChallanInter(requestBody, currentTime)

    fun dltClnTrans(requestBody: RequestBody, currentTime: String) =
        mFetchChallaInterface.dltChallanTransaction(requestBody, currentTime)
}