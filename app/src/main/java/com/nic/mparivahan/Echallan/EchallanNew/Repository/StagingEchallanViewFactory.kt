package com.nic.mparivahan.Echallan.EchallanNew.Repository

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class StagingEchallanViewFactory constructor(private val repository: StagingEchallanRepo): ViewModelProvider.Factory  {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(StagingEchallanViewModel::class.java))
        {
            StagingEchallanViewModel(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}