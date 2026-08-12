package com.nic.mparivahan.VahanServices.DuplicateFitnessCertificateDownload.DFCService

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.VahanServices.DuplicateFitnessCertificateDownload.DFCRepository.DFCRepo
import com.nic.mparivahan.VahanServices.DuplicateFitnessCertificateDownload.DFCViewModel.DFCViewModel

class DFCFactory constructor(private val repository: DFCRepo): ViewModelProvider.Factory
{
    override fun <T : ViewModel> create(modelClass: Class<T>): T
    {
        return if (modelClass.isAssignableFrom(DFCViewModel::class.java))
        {
            DFCViewModel(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}


