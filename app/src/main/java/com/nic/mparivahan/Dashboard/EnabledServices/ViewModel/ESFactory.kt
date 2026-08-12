package com.nic.mparivahan.Dashboard.EnabledServices.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Dashboard.EnabledServices.Repository.ESRepository

class ESFactory constructor(private val repository: ESRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        return if (modelClass.isAssignableFrom(ESViewModel::class.java)){
            ESViewModel(this.repository) as T
        }else{
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }

}