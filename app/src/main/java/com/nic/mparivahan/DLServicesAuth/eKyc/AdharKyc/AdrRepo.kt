package com.nic.mparivahan.DLServicesAuth.eKyc.AdharKyc

import okhttp3.RequestBody

class AdrRepo(private val retrofitService: AdrInterface) {

    fun doAdhrRepo(requestBody: RequestBody) = retrofitService.doSarAadhaarRequest(requestBody)

    // new api changes
    fun tokenGenerationRepo(requestBody: RequestBody) = retrofitService.tokenGeneration(requestBody)

    // new api changes
    fun newRepo(header: Map<String, String>, requestBody: RequestBody) =
        retrofitService.newSarAadhaarRequest(header, requestBody)

    // new api changes
    fun newRepoStaging(header: Map<String, String>, requestBody: RequestBody) =
        retrofitService.newSarAadhaarRequestStaging(header, requestBody)

    // new api changes
    fun aadhaarResponseRepo(
        header: Map<String, String>,
        requestBody: RequestBody
    ) = retrofitService.aadhaarResponse(header, requestBody)

    // new api changes
    fun aadhaarResponseStaging(
        header: Map<String, String>,
        requestBody: RequestBody
    ) = retrofitService.aadhaarResponseStaging(header, requestBody)

}