package com.nic.mparivahan.VahanServices.RenewalOfNpAuthorizationPermit.RenewalOfNPAPermitService

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.VahanServices.RenewalOfNpAuthorizationPermit.RenewalOfNPAPermitViewModel.RenewalOfPermitSaveToDraftViewModel
import com.nic.mparivahan.VahanServices.RenewalOfNpAuthorizationPermit.RenewalOfNPAPermitRepository.RenewalOfNPARepositorySaveToDraftRepository

class RenewalOfNPARepositorySaveToDraftFactoryService constructor(private val repository: RenewalOfNPARepositorySaveToDraftRepository): ViewModelProvider.Factory
{
    override fun <T : ViewModel> create(modelClass: Class<T>): T
    {
        return if (modelClass.isAssignableFrom(RenewalOfPermitSaveToDraftViewModel::class.java))
        {
            RenewalOfPermitSaveToDraftViewModel(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}

