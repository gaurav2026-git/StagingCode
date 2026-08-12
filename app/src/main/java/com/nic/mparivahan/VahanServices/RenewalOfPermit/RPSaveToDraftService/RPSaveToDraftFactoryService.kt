package com.nic.mparivahan.VahanServices.RenewalOfPermit.RPSaveToDraftService

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.VahanServices.RenewalOfPermit.RPSaveToDraftRepository.RPSaveToDraftRepository
import com.nic.mparivahan.VahanServices.RenewalOfPermit.RPSaveToDraftViewModel.RPSaveToDraftViewModel

class RPSaveToDraftFactoryService constructor(private val repository: RPSaveToDraftRepository): ViewModelProvider.Factory
{
    override fun <T : ViewModel> create(modelClass: Class<T>): T
    {
        return if (modelClass.isAssignableFrom(RPSaveToDraftViewModel::class.java))
        {
            RPSaveToDraftViewModel(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }

    }
}