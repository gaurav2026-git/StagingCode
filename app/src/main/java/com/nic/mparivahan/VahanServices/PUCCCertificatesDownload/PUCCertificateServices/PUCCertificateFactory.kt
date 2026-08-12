package com.nic.mparivahan.VahanServices.PUCCCertificatesDownload.PUCCertificateServices

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.VahanServices.PUCCCertificatesDownload.PUCCertificateRepository.PUCCertificateRepo
import com.nic.mparivahan.VahanServices.PUCCCertificatesDownload.PUCCertificateViewModel.PUCCertficateViewModel

class PUCCertificateFactory constructor(private val repository: PUCCertificateRepo): ViewModelProvider.Factory
{
    override fun <T : ViewModel> create(modelClass: Class<T>): T
    {
        return if (modelClass.isAssignableFrom(PUCCertficateViewModel::class.java))
        {
            PUCCertficateViewModel(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}


