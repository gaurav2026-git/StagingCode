package com.nic.mparivahan.VahanServices.VahanViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.VahanServices.VahanRespository.ApplicationRepository

class VahanApplViewFactory constructor(private val repository: ApplicationRepository): ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(ApplViewModel::class.java))
        {
            ApplViewModel(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }


}