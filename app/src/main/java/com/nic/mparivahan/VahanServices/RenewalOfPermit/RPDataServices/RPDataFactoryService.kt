package com.nic.mparivahan.VahanServices.RenewalOfPermit.RPDataServices

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.VahanServices.RenewalOfPermit.RPDataRepository.RPDataRepository
import com.nic.mparivahan.VahanServices.RenewalOfPermit.RPDataViewModel.RPDataViewModel

class RPDataFactoryService constructor(private val repository: RPDataRepository): ViewModelProvider.Factory
{
    override fun <T : ViewModel> create(modelClass: Class<T>): T
    {
        return if (modelClass.isAssignableFrom(RPDataViewModel::class.java))
        {
            RPDataViewModel(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}

