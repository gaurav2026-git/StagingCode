package com.nic.mparivahan.RC.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.RC.Repository.PermitRepository
import com.nic.mparivahan.RC.Repository.RcImpoundRepository

class PermitViewModelFactory (private val repository: PermitRepository) : ViewModelProvider.Factory
{

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(PermitViewModel::class.java))
        {
            PermitViewModel(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}