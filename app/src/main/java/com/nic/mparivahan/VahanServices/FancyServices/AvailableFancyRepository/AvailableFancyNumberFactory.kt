package com.nic.mparivahan.VahanServices.FancyServices.AvailableFancyRepository

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.VahanServices.FancyServices.AvailableFancyViewModel.AvailableFancyViewModel

class AvailableFancyNumberFactory constructor(private val repository: AvailableFancyRepository): ViewModelProvider.Factory  {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(AvailableFancyViewModel::class.java))
        {
            AvailableFancyViewModel(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}