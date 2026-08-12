package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOSaveToDraftRepository

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.VahanServices.DuplicateFitness.FitnessReprositry.VahanDupFitnessRespository
import com.nic.mparivahan.VahanServices.DuplicateFitness.FitnessViewModle.VahanFitessViewModle
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOSaveToDraftViewModel.TOSaveToDraftViewModel

class FactoryTOService constructor(private val repository: TOSaveToDraftRepository): ViewModelProvider.Factory
{
    override fun <T : ViewModel> create(modelClass: Class<T>): T
    {
        return if (modelClass.isAssignableFrom(TOSaveToDraftViewModel::class.java))
        {
            TOSaveToDraftViewModel(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}


