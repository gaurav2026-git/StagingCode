package com.nic.mparivahan.FetchVahanLog.Staging

import com.nic.mparivahan.FetchVahanLog.FetchVahanLog.VahanInterface
import okhttp3.RequestBody

class VahanLogRepoStaging constructor(private val mVahanInterface: VahanInterfaceStaging) {

    fun dltVahanTranStg(requestBody: RequestBody) =
        mVahanInterface.dltVahanTransactionStag(requestBody)

    fun dltSarthiTranStg(requestBody: RequestBody) =
        mVahanInterface.dltSarthiTransactionStag(requestBody)

    fun dltClnTranStg(requestBody: RequestBody) =
        mVahanInterface.dltChallanTransactionStag(requestBody)

}