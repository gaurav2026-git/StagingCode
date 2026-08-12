package com.nic.mparivahan.Welcome.Repository

import com.nic.mparivahan.Language.LanguageService
import okhttp3.RequestBody
import org.json.JSONObject

class LanguageRepository constructor(private val retrofitService: LanguageService)
{
/*    fun getLanguageDetails(jsonObject: JSONObject) = retrofitService.getLanguageDetails(jsonObject)*/

    fun getLanguageDetails(requestBody: RequestBody, currentTime: String) =
        retrofitService.getLanguageDetails(requestBody, currentTime)

    fun getLanguageValRepo(requestBody: RequestBody, currentTime: String) =
        retrofitService.getLanguageValRepo(requestBody, currentTime)

}
