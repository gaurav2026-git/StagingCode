package com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVServices

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVRepository.AOVSaveToDraftRepository
import com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVViewModel.AOVSaveToDraftViewModel

class AOVSaveToDraftFactoryService constructor(private val repository: AOVSaveToDraftRepository): ViewModelProvider.Factory
{
    override fun <T : ViewModel> create(modelClass: Class<T>): T
    {
        return if (modelClass.isAssignableFrom(AOVSaveToDraftViewModel::class.java))
        {
            AOVSaveToDraftViewModel(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}

