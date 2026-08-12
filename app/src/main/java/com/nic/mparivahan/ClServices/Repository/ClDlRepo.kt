package com.nic.mparivahan.ClServices.Repository

import com.nic.mparivahan.ClServices.ClInterface.ClInter
import com.nic.mparivahan.DLServicesAuth.Forms.FormsInterface
import okhttp3.RequestBody

class ClDlRepo constructor(private val retrofitService: ClInter) {

/*
    fun getClRepo(requestBody: RequestBody, cl : String, db : String) =
        retrofitService.getCLData(cl, db)

    fun submitClService(requestBody: RequestBody) = retrofitService.submitService(requestBody)

    fun getHillRepo(requestBody: RequestBody) = retrofitService.getHZHill(requestBody)

    fun appCancelRepo(requestBody: RequestBody) = retrofitService.applCancel(requestBody)

    fun getDlDetailsForCancelAppl(requestBody: RequestBody) = retrofitService.getDLDetailsForCancelAppl(requestBody)

    fun newClRepo(requestBody: RequestBody) = retrofitService.newClInterface(requestBody)

    fun verifyImageRepo(requestBody: RequestBody) = retrofitService.verifyImage(requestBody)

*/

    fun verifyImageRepo(requestBody: RequestBody, currentTime: String) =
        retrofitService.verifyImage(requestBody, currentTime)

    fun getDlDetailsForCancelAppl(requestBody: RequestBody, currentTime: String) =
        retrofitService.getDLDetailsForCancelAppl(requestBody, currentTime)

    fun getHillRepo(requestBody: RequestBody, currentTime: String) =
        retrofitService.getHZHill(requestBody, currentTime)

    fun submitClService(requestBody: RequestBody, currentTime: String) =
        retrofitService.submitService(requestBody, currentTime)

    fun newClRepo(requestBody: RequestBody, currentTime: String) =
        retrofitService.newClInterface(requestBody, currentTime)

    fun appCancelRepo(requestBody: RequestBody, currentTime: String) =
        retrofitService.applCancel(requestBody, currentTime)

    fun getCLData(requestBody: RequestBody, currentTime: String) =
        retrofitService.getCLData(requestBody, currentTime)

}
