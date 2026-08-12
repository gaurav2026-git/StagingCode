package com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVServices

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVRepository.AOVRepository
import com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVViewModel.AOVViewModel

class AOVFactoryService constructor(private val repository: AOVRepository): ViewModelProvider.Factory
{
    override fun <T : ViewModel> create(modelClass: Class<T>): T
    {
        return if (modelClass.isAssignableFrom(AOVViewModel::class.java))
        {
            AOVViewModel(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}

