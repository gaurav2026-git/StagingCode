package com.nic.mparivahan.Echallan.Repository

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Echallan.Echallan.Repository.StagingEchallanRepo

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