package com.nic.mparivahan.Tax

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Tax.ViewModel.PaytaxViewModel

class MyViewModelFactory constructor(private val repository: PayTaxRepoitory):
    ViewModelProvider.Factory
{
    override fun <T : ViewModel> create(modelClass: Class<T>): T
    {
        return if (modelClass.isAssignableFrom(PaytaxViewModel::class.java))
        {
            PaytaxViewModel(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}