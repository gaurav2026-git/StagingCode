package com.nic.mparivahan.Sos.SViewModle

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.RC.Repository.RcRepository
import com.nic.mparivahan.Sos.SRepository.SosRepository

class SosViewModelFactory (private val repository: SosRepository): ViewModelProvider.Factory
{
    override fun <T : ViewModel> create(modelClass: Class<T>): T
    {
        return if (modelClass.isAssignableFrom(SosViewModel::class.java))
        {
            SosViewModel(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}