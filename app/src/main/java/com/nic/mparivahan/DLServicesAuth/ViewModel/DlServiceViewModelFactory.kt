package com.nic.mparivahan.DLServicesAuth.ViewModel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.DLServicesAuth.Repository.DlServicesRepository

class DlServiceViewModelFactory constructor(private val repository: DlServicesRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        return if (modelClass.isAssignableFrom(DlServicesViewModel::class.java))
        {
            DlServicesViewModel(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }

}