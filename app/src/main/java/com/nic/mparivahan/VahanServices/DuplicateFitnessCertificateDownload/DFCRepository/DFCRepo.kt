package com.nic.mparivahan.VahanServices.DuplicateFitnessCertificateDownload.DFCRepository

import com.nic.mparivahan.VahanServices.DuplicateFitnessCertificateDownload.DFCService.DFCServices
import okhttp3.RequestBody

class DFCRepo constructor(private val retrofitService: DFCServices)
{
    fun validateDownloadReceipt(applNo:String) = retrofitService.validateDownloadReceipt(applNo)

}