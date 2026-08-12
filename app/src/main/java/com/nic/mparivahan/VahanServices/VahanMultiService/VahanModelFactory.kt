package com.nic.mparivahan.VahanServices.VahanMultiService

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class VahanModelFactory constructor(private val repository: MultiServicRepository): ViewModelProvider.Factory
{
        override fun <T : ViewModel> create(modelClass: Class<T>): T
        {
            return if (modelClass.isAssignableFrom(MultiSelectionViewModel::class.java))
            {
                MultiSelectionViewModel(this.repository) as T
            }
            else
            {
                throw IllegalArgumentException("ViewModel Not Found")
            }
        }
    }
