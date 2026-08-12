package com.nic.mparivahan.Echallan.EchallanNew.Repository

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class EchallanViewFactory constructor(private val repository: EchallanRepository): ViewModelProvider.Factory  {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(EchallanViewModel::class.java))
        {
            EchallanViewModel(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}