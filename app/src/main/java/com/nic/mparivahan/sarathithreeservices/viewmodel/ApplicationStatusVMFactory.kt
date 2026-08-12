package com.nic.mparivahan.Sarathithreeservices.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Sarathithreeservices.repository.GetApplInfoRepo

@Suppress("UNCHECKED_CAST")
class ApplicationStatusVMFactory constructor(private val repository: GetApplInfoRepo) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        return if (modelClass.isAssignableFrom(ApplicationStatusVM::class.java))
        {
            ApplicationStatusVM(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}