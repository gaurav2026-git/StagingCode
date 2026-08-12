package com.nic.mparivahan.VahanServices.FancyServices.FancyFeesRepository

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.VahanServices.FancyServices.FancyFeesViewModel.FancyFeesViewModel


class FancyFeesFactory constructor(private val repository: FancyFeesRepository): ViewModelProvider.Factory
{
    override fun <T : ViewModel> create(modelClass: Class<T>): T
    {
        return if (modelClass.isAssignableFrom(FancyFeesViewModel::class.java))
        {
            FancyFeesViewModel(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}


