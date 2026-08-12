package com.nic.mparivahan.VahanServices.FancyServices.AllotmentLetterServices

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.VahanServices.FancyServices.AllotmentLetterViewModel.AllotmentLetterViewModel

class AllotmentLetterModelFactory (private val repository: AllotmentLetterRepository): ViewModelProvider.Factory
{
    override fun <T : ViewModel> create(modelClass: Class<T>): T
    {
        return if (modelClass.isAssignableFrom(AllotmentLetterViewModel::class.java))
        {
            AllotmentLetterViewModel(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}


