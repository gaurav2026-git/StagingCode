package com.nic.mparivahan.VahanServices.PUCCCertificatesDownload.PUCCertificateRepository

import com.nic.mparivahan.VahanServices.PUCCCertificatesDownload.PUCCertificateServices.PUCCertifiateServices
import okhttp3.RequestBody

class PUCCertificateRepo constructor(private val retrofitService: PUCCertifiateServices)
{
    fun validateDownloadReceipt(requestBody: RequestBody,currentTime:String) = retrofitService.validateDownloadReceipt(requestBody,currentTime)

}