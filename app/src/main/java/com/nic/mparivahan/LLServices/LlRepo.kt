package com.nic.mparivahan.LLServices

import okhttp3.RequestBody

class LlRepo constructor(private val retrofitService: LlInterface) {

/*    fun getLlDetails(requestBody: RequestBody) = retrofitService.getLlData(requestBody)

    fun dupLlRepo(requestBody: RequestBody) = retrofitService.duplicateLlInter(requestBody)

    fun changeNameRepo(requestBody: RequestBody) = retrofitService.changeNameInter(requestBody)
*/

    fun getLlDetails(requestBody: RequestBody, currentTime: String) =
        retrofitService.getLlData(requestBody, currentTime)

    fun submitRequest(requestBody: RequestBody, currentTime: String) =
        retrofitService.submitLlAPI(requestBody, currentTime)


}
