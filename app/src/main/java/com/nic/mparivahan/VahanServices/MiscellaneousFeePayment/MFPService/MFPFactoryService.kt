package com.nic.mparivahan.VahanServices.MiscellaneousFeePayment.MFPService

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.VahanServices.MiscellaneousFeePayment.MFPRepository.MFPRepository
import com.nic.mparivahan.VahanServices.MiscellaneousFeePayment.MFPViewModel.MFPViewModel

class MFPFactoryService constructor(private val repository: MFPRepository): ViewModelProvider.Factory
{
    override fun <T : ViewModel> create(modelClass: Class<T>): T
    {
        return if (modelClass.isAssignableFrom(MFPViewModel::class.java))
        {
            MFPViewModel(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}
